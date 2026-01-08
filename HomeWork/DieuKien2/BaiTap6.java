package HomeWork.DieuKien2;
import java.util.*;

public class BaiTap6 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double kWh = sc.nextDouble();
        double tien = 0;
        if (kWh <= 50) {
            tien = kWh * 1806;
        } 
        else if (kWh <= 100 && kWh>50) {
            tien = kWh*1866 ;
        } 
        else if (kWh>100 && kWh <= 200) {
            tien = kWh*2176;
        } 
        else if (kWh>200 &&kWh <= 300) {
            tien = kWh*2729;
        } 
        else if (kWh>300 && kWh <= 400) {
            tien = kWh*3050;
        } 
        else {
            tien = kWh*3151;
        }

        System.out.println(Math.round(tien));

  }
}
