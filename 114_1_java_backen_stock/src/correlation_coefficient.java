import java.util.*;
import java.util.Collections;
import java.util.Random;

public class correlation_coefficient {

	static ArrayList<Integer> givinglist1 = new ArrayList<>();
	static ArrayList<Integer> givinglist2 = new ArrayList<>();

	public static void listCreat() {
		Random rand = new Random();

		for (int i = 0; i < 41; i++) {
			int x = rand.nextInt(101);
			int y = rand.nextInt(101);
			givinglist1.add(x);
			givinglist2.add(y);

		}

		Collections.sort(givinglist1);
		Collections.sort(givinglist2);

		System.out.println("List1 : " + givinglist1);
		System.out.println("List2 : " + givinglist2);

	}
	
	
	
	
	
	

	public static double[] mean() {
		double sumx = 0, sumy = 0;

		double mean1 = sumx / givinglist1.size();
		double mean2 = sumy / givinglist2.size();

		return new double[] { mean1, mean2 };

	}
	
	
	
	
	
	
	

	public static double[] simpleVariance(double mean1, double mean2) {

		double Sxx = 0, Syy = 0;

		for (int i = 0; i < givinglist1.size(); i++) {
			Sxx += Math.pow(givinglist1.get(i) - mean1, 2);
			Syy += Math.pow(givinglist2.get(i) - mean2, 2);

		}

		double Sx = Math.sqrt(Sxx / (givinglist1.size() - 1));
		double Sy = Math.sqrt(Syy / (givinglist2.size() - 1));

		System.out.println("samplevariance x = " + Sx);
		System.out.println("samplevariance y = " + Sy);

		return new double[] { Sx, Sy, Sxx, Syy };

	}
	
	
	
	
	
	

	public static double[] covariance(double mean1, double mean2) {
		double Sxy = 0;

		for (int i = 0; i < givinglist1.size(); i++) {
			Sxy += (givinglist1.get(i) - mean1) * (givinglist2.get(i) - mean2);

		}

		double Sxyn = Sxy / (givinglist1.size() - 1);

		System.out.println("cov = " + Sxyn);

		return new double[] { Sxy, Sxyn };

	}
	
	
	
	
	
	

	public static double relationcoefficient(double Sxyn, double Sx, double Sy) {
		double r = Sxyn / (Sx * Sy);
		System.out.println("r = " + r);
		return r;
	}
	
	
	
	
	
	

	public static void main(String[] args) {
		listCreat();
		double[] means = mean();
		double mean1 = means[0], mean2 = means[1];

		double[] vars = simpleVariance(mean1, mean2);
		double Sx = vars[0], Sy = vars[1];

		double[] covs = covariance(mean1, mean2);
		double Sxyn = covs[1];

		double r = relationcoefficient(Sxyn, Sx, Sy);

	}

}