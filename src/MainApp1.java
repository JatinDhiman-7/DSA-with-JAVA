

public class MainApp1 {

    public static void main(String[] args) {
        int arr[]={1,2,4,3,5};
        int largest=arr[0];
        for(int i=1;i<arr.length;i++){
            if(largest<arr[i]){
                largest=arr[i];
            }
        }
        System.out.println(largest);
    }
}
