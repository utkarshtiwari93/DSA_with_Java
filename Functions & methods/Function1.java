import java.util.*;
public class Function1 {

    public static void PrintHelloWorls(){
        System.out.println("HELLO WORLD");
    }

    public static int CalcSum(int first , int sec){
        int sum = first + sec;
        return sum;
    }


    public static void main(String[] args) {
        System.out.print("Enter the first value - ");
        Scanner sc = new Scanner(System.in);
        int first = sc.nextInt();

        System.out.print("Enter the second value - ");
        int sec = sc.nextInt();
        
       
        int sum =  CalcSum(first, sec);
       System.out.println(sum);

     
        
    }
}
