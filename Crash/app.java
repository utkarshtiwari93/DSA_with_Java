public class app {
    
     //Buble sort 
    public static void bubbleSort(int nums[]){

        int temp =0;
        for(int i = 0 ;i<nums.length ; i++){
            for(int j =0 ;j<nums.length-1-i;j++){
                if(nums[j]>nums[j+1]){
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1]= temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int nums [] = {2,4,1,6,8,4,7};

    }
}
