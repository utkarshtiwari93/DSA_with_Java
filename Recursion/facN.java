public class facN {
    public static int fac(int n){
     if(n==0){
        return 1;
     }
     return n*fac(n-1);
    }
    public static int sumOfDigits(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumOfDigits(n / 10);
    }

    public static int sumOfN(int n){
        if (n==1) {
            return 1;
        }
        return n + sumOfN(n-1);
    }
    
    
    public static void main(String[] args) {
        int n = 50;
        // System.out.println(fac(n));
        // int num = 12345;
        // System.out.println(sumOfDigits(num)); // Output: 15
        System.out.println(sumOfN(n));
    }
}
