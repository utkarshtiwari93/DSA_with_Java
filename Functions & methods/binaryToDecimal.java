//BINARY TO DECIMAL 

public class binaryToDecimal {
    public static void biToDec(int biNum){
        int mynum = biNum;
        int pow = 0;
        int decNum = 0;

        while (biNum>0){
             int lastDigi = biNum%10;
             decNum = decNum +( lastDigi*(int)Math.pow(2, pow));

             pow++;
             biNum = biNum/10;
        }
        System.out.println("decimal of "+ mynum + " = "+ decNum);
    }

     public static void main(String[] args) {
        biToDec(101
        );
    }
}


