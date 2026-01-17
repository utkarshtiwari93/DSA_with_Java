public class Combine{
    public static void printPermu(String str , int idx , String x){
        while (str.length()==0) {
            System.out.println(x);
            return ;
        }
        for(int i = 0 ; i<str.length() ; i++){
            char currChar = str.charAt(i);
            String newStr = str.substring(0,i)+str.substring(i+1) ; 
            printPermu(newStr, idx+1, x+currChar);
        }
    }
public static void main(String[] args) {

    String str = "ABC";
    printPermu(str ,  0 , "");
    
  }
}  