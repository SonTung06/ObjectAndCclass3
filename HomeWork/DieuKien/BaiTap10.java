package HomeWork.DieuKien;
import java.util.*;


public class BaiTap10 {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		double D = sc.nextDouble();   
	    double X = sc.nextDouble();   
	    double P = sc.nextDouble();  
	    double R = 5 + Math.random()*10;
	    double Extra = X * R / 100;	    
	    double RealFuel = (D / 100) * (X + Extra);        
	    RealFuel = Math.round(RealFuel * 100) / 100;     
	    double Cost = Math.round(RealFuel * P);
	    double Fuel = 1.1 * RealFuel;     
	    String enough;
	    if (Fuel >= RealFuel) {
	        enough = "Du";
	        } else {
	            enough = "Thieu";
	        }
	        System.out.printf("%.0f %.0f %.0f %.2f %.2f %.2f %.2f %.0f %s",
	                D, X, P, R / 100,Fuel, Extra, RealFuel, Cost, enough);
	}

}
