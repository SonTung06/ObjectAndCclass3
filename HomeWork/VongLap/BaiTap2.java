package HomeWork.VongLap;
import java.util.*;

public class BaiTap2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int N = sc.nextInt();
		int Count=0;
		for(int i = 1;i<=N;i++) {
			int So = sc.nextInt();
			boolean Dem = false;
			for(;So>0;So/=10) {
				if(So%5==0) {
					Dem = true;
				}
			}
			if(Dem){
				Count++;
			}
		}
		System.out.println(Count);
	}

}