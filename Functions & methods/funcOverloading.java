public class funcOverloading {
    public static int sum (int a ){
        return 10+a;
    }
    public static int sum(int a , int b){
        return a+b;
    }
    public static int sum(int a , int b , int c){
        return a+b+c;
    }

    //USING DIFFRENT DATA TYPES 
    public static int sum1(int a , int b ){
        return a+b;

    }
    public static float sum1(float a , float b ){
        return a+b;
    }

    public static void main(String[] args) {
    //    System.out.println(sum(5)); 
    //    System.out.println( sum(5, 20));
    //     System.out.println(sum(20, 30, 50));
    System.out.println(sum1(5 , 5));
    System.out.println(sum1(14.1f,25.2f));
    }
}
