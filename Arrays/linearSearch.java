public class linearSearch {
    public static int lS(int nums[] , int key ){
        for(int i = 0; i<nums.length;i++){
            if (nums[i]==key) {
                return i;
            }
        }
        return -1;
    }
    public static void main (String args[]){
        int nums []= {1,3,7,6,9};
        int key = 10;

        int index = lS(nums, key);
        if (index==-1) {
            System.out.println("Not found");
        }else{
            System.out.println(lS(nums, key));
        }


    }
}
