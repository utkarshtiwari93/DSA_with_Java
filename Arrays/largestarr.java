// FIND THE LARGEST NUMBERS FROM AN ARRAY 

import java.util.*;
public class largestarr {
    public static int getLarge(int nums[]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i = 0 ; i<nums.length;i++){
            if (largest<nums[i]) {
                largest = nums[i];
            }
            //FOR FINDING SMALLEST VALUE IN AN ARRAY \
            if(smallest>nums[i]){
                smallest = nums[i];
            }
        }
        System.out.println("The smallest value in this arrsy is : "+ smallest); 
        //HERE WE DID NOT RETURN THE VALUE OF SMALLEST BECAUSE WE CAN NOT RETURN TWO VALUES FROM A FUNCTION SO WE PRINTED IT 
        return largest;
    }
    public static void main(String[] args) {
        int nums [] = {22,66,77,11,33,88,99};
        System.out.println(getLarge(nums));
    }
}
