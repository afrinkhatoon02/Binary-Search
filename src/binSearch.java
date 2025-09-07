public class binSearch {
    public static void main(String[] args) {
        int num[]={10,20,30,40,50,60};
        int key=20;
        int result=binarySearch(num,key);
        if(result==-1){
            System.out.println("Element not present in the array");
        }
        else{
            System.out.println("Element found at index : "+result);
        }
    }
    public static int binarySearch(int num[],int key){
        int start=0,end=num.length-1;
        while(start<=end){
            int mid=(start+end)/2;

            if(num[mid]==key){
                return mid;
            }
            if(num[mid]<key){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return -1;
    }
}
