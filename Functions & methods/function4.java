//BINOMIAL COEFFICIENT 

public class function4 {
    public static int fac(int n){
        int fact = 1 ;
        for(int i = 1; i<=n ; i++){
            fact = fact*i;
        }
        return fact ;
        
    }
    public static int calcBio(int n , int r ){
        return fac(n)/(fac(r)*fac(n-r));
    }
    public static void main(String[] args) {
        int n = 5;
        int r = 3;
        System.out.println("The final value is - " + calcBio(n, r));
    }
}
