import java.util.*;
public class dcpd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum,m1,m2;
        float avg;
        System.out.println("enter the value ");
        m1=sc.nextInt();
        System.out.println("enter the value ");
        m2=sc.nextInt();
        sum= m1+m2;
        avg=sum/2;

        System.out.println("sum of "+m1+" and "+m2+" is "+sum);
        System.out.println(avg);
        double net,gs=50000;
        float hra =(float)(gs*0.15);
        double da =gs*0.07;
        double pf =gs*0.05;
        
        net = (gs+hra+da)-pf;
        System.out.println(net);
    }
}
//write a programe in java to accept salary of an employ and calculate there net payable amt as given creteria hra @15%, da,%7,pf 5% so net = gs +hra +da)-pf
