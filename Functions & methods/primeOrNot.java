public class primeOrNot {
    public static boolean isTrue(int n){
        
        for (int i = 2 ; i<=n-1;i++) {
            if (n%i==0) {
                return false;
            }

        }
        return true;
    }

    //OPTIMIZE METHOD FOR CHECKING PRIME OR NOT 

    public static boolean isPrime(int n){
        if(n==2){
            return true;
        }
        for (int i = 2 ; i<=Math.sqrt(n); i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    // Print all in a Range 
    
    public static void main(String[] args) {
        //System.out.println(isTrue(2));
        System.out.println(isPrime(2));
        
        
    }
}
