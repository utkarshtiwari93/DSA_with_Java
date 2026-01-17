public class pattern4 {
    public static void main(String[] args) {
        int n = 4 ;
        char ch = 'A';

        //OUTER LOOP
        for(int i = 1 ; i<=4 ; i++){

            //INNER LOOP 

            for(int j = 1 ; j <=i ; j
            ++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
