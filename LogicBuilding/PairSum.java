package Arrays.LogicBuilding;

public class PairSum {
    public static void PairSum(int arr[],int target){
        int pairCount=0;
        for (int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    pairCount++;
                }
            }
        }
        return pairCount;
    }
    public static void main(String args[]){
        int arr[]={1,2,3,4,5,6,7,8,9};
        int target=9;
        System.out.println("This is the count of pair:");
    }
}
