public class practice {
    public static int findSum(int n ){
       if(n==0){
        return ;
       }
       int FnMn = findSum(n-1);
       int nPm = n + FnMn;
     
     
       return nPm;

    }
    public static void main(String[] args) {
        int n = 5;
      
        System.out.print(findSum(n));
    }
}
