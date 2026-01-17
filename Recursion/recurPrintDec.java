public class recurPrintDec {
    public static void printDec(int n){
        int i = 0;
        if(i==n){
            return;
        }
         printDec(n-1);
        System.out.print(n + " ");
       
    }
    public static void main(String[] args) {
        int n = 10;
        printDec(n);
    }
}
