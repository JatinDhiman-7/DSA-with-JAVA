public class Largest{
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5,6,7,8};
        int first=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>first){
                secondlargest=first;
                first=arr[i];
            }else if(arr[i]>secondlargest && arr[i] != first){
                secondlargest=arr[i];
            }
        }
        System.err.println("Second largest: " + secondlargest);
    }
}