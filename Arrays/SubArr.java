public class SubArr {
    public static void  Suba(int arr[]){
        int n = arr.length;
        for(int start = 0; start<n ; start++){
            
            for(int end = start ; end < n ; end ++ ){
                int sum = 0;
                for(int k = start ; k<=end ; k++){
                    System.out.print(arr[k] + " ");
                   // int sum = 0 ;
                    sum+= arr[k]; 
                }
                System.out.println(" sum = " + sum);
                
            }

        }

    }
    
    public static void main(String[] args) {
        int arr [] = {1,2,3};
        Suba(arr);
    }
}
