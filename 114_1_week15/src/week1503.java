import java.util.*;
import java.util.stream.Collectors;

public class week1503 {

    
    enum Suit {
        S, H, D, C
    }

    static class Card {
        final int rank;   
        final Suit suit;

        Card(int rank, Suit suit) {
            this.rank = rank;
            this.suit = suit;
        }

        static Card parse(String token) {
            token = token.trim().toUpperCase();
            if (token.length() != 2) throw new IllegalArgumentException("Bad card: " + token);

            char r = token.charAt(0);
            char s = token.charAt(1);

            int rank;
            if (r >= '2' && r <= '9') rank = r - '0';
            else if (r == 'T') rank = 10;
            else if (r == 'J') rank = 11;
            else if (r == 'Q') rank = 12;
            else if (r == 'K') rank = 13;
            else if (r == 'A') rank = 14;
            else throw new IllegalArgumentException("Bad rank: " + r);

            Suit suit = Suit.valueOf(String.valueOf(s));
            return new Card(rank, suit);
        }

        @Override public String toString() {
            return rankToChar(rank) + suit.name();
        }

        static String rankToChar(int r) {
            if (r >= 2 && r <= 9) return String.valueOf(r);
            return switch (r) {
                case 10 -> "T";
                case 11 -> "J";
                case 12 -> "Q";
                case 13 -> "K";
                case 14 -> "A";
                default -> "?";
            };
        }
    }

    enum HandType {
        HIGH_CARD(0, "高牌"),
        ONE_PAIR(1, "一對"),
        TWO_PAIR(2, "兩對"),
        THREE_KIND(3, "三條"),
        STRAIGHT(4, "順子"),
        FLUSH(5, "同花"),
        FULL_HOUSE(6, "葫蘆(Full House)"),
        FOUR_KIND(7, "鐵支"),
        STRAIGHT_FLUSH(8, "同花順"),
        ROYAL_FLUSH(9, "同花大順(皇家同花順)");

        final int strength;
        final String zh;

        HandType(int strength, String zh) {
            this.strength = strength;
            this.zh = zh;
        }
    }

    static class HandValue implements Comparable<HandValue> {
        final HandType type;
        final List<Integer> tie; // 用來比大小的向量：越前面越重要

        HandValue(HandType type, List<Integer> tie) {
            this.type = type;
            this.tie = tie;
        }

        @Override
        public int compareTo(HandValue o) {
            if (this.type.strength != o.type.strength) {
                return Integer.compare(this.type.strength, o.type.strength);
            }
            // 同牌型比 tie vector
            int n = Math.min(this.tie.size(), o.tie.size());
            for (int i = 0; i < n; i++) {
                int c = Integer.compare(this.tie.get(i), o.tie.get(i));
                if (c != 0) return c;
            }
            return Integer.compare(this.tie.size(), o.tie.size());
        }

        @Override public String toString() {
            return type.zh + " tie=" + tie;
        }
    }

    // ====== Evaluator ======
    static HandValue evaluate(List<Card> cards) {
        if (cards.size() != 5) throw new IllegalArgumentException("Need 5 cards");

        // ranks desc
        List<Integer> ranksDesc = cards.stream()
                .map(c -> c.rank)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        boolean flush = cards.stream().map(c -> c.suit).distinct().count() == 1;

        // count ranks
        Map<Integer, Integer> cnt = new HashMap<>();
        for (Card c : cards) cnt.put(c.rank, cnt.getOrDefault(c.rank, 0) + 1);

        // groups sorted by (count desc, rank desc)
        List<int[]> groups = cnt.entrySet().stream()
                .map(e -> new int[]{e.getKey(), e.getValue()}) // [rank, count]
                .sorted((a, b) -> {
                    if (a[1] != b[1]) return Integer.compare(b[1], a[1]);
                    return Integer.compare(b[0], a[0]);
                })
                .collect(Collectors.toList());

        // straight: 特判 A2345
        List<Integer> uniqueAsc = cnt.keySet().stream().sorted().collect(Collectors.toList());
        boolean straight = false;
        int straightHigh = -1;

        if (uniqueAsc.size() == 5) {
            // normal straight
            boolean consecutive = true;
            for (int i = 1; i < 5; i++) {
                if (uniqueAsc.get(i) != uniqueAsc.get(i - 1) + 1) {
                    consecutive = false; break;
                }
            }
            if (consecutive) {
                straight = true;
                straightHigh = uniqueAsc.get(4);
            } else {
                // A,2,3,4,5
                if (uniqueAsc.equals(Arrays.asList(2, 3, 4, 5, 14))) {
                    straight = true;
                    straightHigh = 5; // 這條順子的最大視為 5
                }
            }
        }

        // Straight flush / Royal flush
        if (straight && flush) {
            if (straightHigh == 14) {
                // 10 J Q K A => straightHigh=14 only when [10..14]
                // 注意：A2345 我們把 straightHigh=5，所以不會誤判
                return new HandValue(HandType.ROYAL_FLUSH, List.of(14));
            }
            return new HandValue(HandType.STRAIGHT_FLUSH, List.of(straightHigh));
        }

        // Four of a kind
        if (groups.get(0)[1] == 4) {
            int fourRank = groups.get(0)[0];
            int kicker = groups.get(1)[0];
            return new HandValue(HandType.FOUR_KIND, List.of(fourRank, kicker));
        }

        // Full house
        if (groups.get(0)[1] == 3 && groups.get(1)[1] == 2) {
            int triple = groups.get(0)[0];
            int pair = groups.get(1)[0];
            return new HandValue(HandType.FULL_HOUSE, List.of(triple, pair));
        }

        // Flush
        if (flush) {
            // 同花就比五張由大到小
            return new HandValue(HandType.FLUSH, ranksDesc);
        }

        // Straight
        if (straight) {
            return new HandValue(HandType.STRAIGHT, List.of(straightHigh));
        }

        // Three of a kind
        if (groups.get(0)[1] == 3) {
            int triple = groups.get(0)[0];
            List<Integer> kickers = groups.stream()
                    .filter(g -> g[1] == 1)
                    .map(g -> g[0])
                    .sorted(Comparator.reverseOrder())
                    .collect(Collectors.toList());
            List<Integer> tie = new ArrayList<>();
            tie.add(triple);
            tie.addAll(kickers);
            return new HandValue(HandType.THREE_KIND, tie);
        }

        // Two pair
        if (groups.get(0)[1] == 2 && groups.get(1)[1] == 2) {
            int highPair = Math.max(groups.get(0)[0], groups.get(1)[0]);
            int lowPair = Math.min(groups.get(0)[0], groups.get(1)[0]);
            int kicker = groups.get(2)[0];
            return new HandValue(HandType.TWO_PAIR, List.of(highPair, lowPair, kicker));
        }

        // One pair
        if (groups.get(0)[1] == 2) {
            int pair = groups.get(0)[0];
            List<Integer> kickers = groups.stream()
                    .filter(g -> g[1] == 1)
                    .map(g -> g[0])
                    .sorted(Comparator.reverseOrder())
                    .collect(Collectors.toList());
            List<Integer> tie = new ArrayList<>();
            tie.add(pair);
            tie.addAll(kickers);
            return new HandValue(HandType.ONE_PAIR, tie);
        }

        // High card
        return new HandValue(HandType.HIGH_CARD, ranksDesc);
    }

    // ====== Demo main ======
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("輸入 5 張牌（例：AS KS QS JS TS）：");

        String line = sc.nextLine().trim();
        if (line.isEmpty()) return;

        String[] parts = line.split("\\s+");
        if (parts.length != 5) {
            System.out.println("請輸入剛好 5 張牌（用空白隔開）");
            return;
        }

        List<Card> cards = new ArrayList<>();
        for (String p : parts) cards.add(Card.parse(p));

        // 檢查重複牌
        Set<String> seen = new HashSet<>();
        for (Card c : cards) {
            if (!seen.add(c.toString())) {
                System.out.println("有重複牌：" + c);
                return;
            }
        }

        HandValue hv = evaluate(cards);
        System.out.println("你的牌：" + cards);
        System.out.println("牌型：" + hv.type.zh);
        System.out.println("比大小向量(用於同牌型比較)：" + hv.tie);
    }
}