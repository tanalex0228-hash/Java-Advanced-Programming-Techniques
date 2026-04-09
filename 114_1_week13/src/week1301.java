import java.util.*;
public class week1301 {

	public static void main(String[] args) {
		for(int i=1;i<10;i++) {
			System.out.println(ranInt(1,100));
		
		}
		
	}
	public static int ranInt(int low , int up ) {
		return((int)(Math.random()*(up-low+1)+low));
	}
}
