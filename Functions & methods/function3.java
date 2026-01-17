//FIND THE FACTORIAL ! OF A NO. N ? 

public class function3{

   public static int Facto(int n){
    int fac = 1 ; 
    for(int i = 1 ; i<=n ; i++){
        fac = fac*i;
    }
    return fac;
   }
   public static void main(String[] args) {
    int n = 5 ;
    System.out.println(Facto(n));

   }
}