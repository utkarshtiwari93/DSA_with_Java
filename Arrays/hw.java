public class hw{
    public static int BinarySearch(int arr[] , int key ){
        int start = 0, end = arr.length-1;
        while (start<=end) {
            int mid = (start+end)/2;
            if (arr[mid]==key) {
                return mid;
            }
            if (arr[mid]<key) {
                start = mid +1;
            }else{
                end = mid -1;
            }
        }
        return -1 ;

    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        int key = 41;

        int result = BinarySearch(arr, key);

        if (result!= -1) {
            System.out.println(result);
        }else{
            System.out.println(key + " Not found ");
        }
    }
} 