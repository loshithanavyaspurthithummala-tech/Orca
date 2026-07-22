import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int M=sc.nextInt();
        if(M>=90)
        System.out.println("A");
        else if(M>=80)
      System.out.println("B");
      else if(M>=70)
      System.out.println("C");
else if(M>=60)
      System.out.println("D");
      else if(M>=50)
      System.out.println("E");
      else
      System.out.println("F");



sc.close();
    }
}