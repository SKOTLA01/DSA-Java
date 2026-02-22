package Slidingwindowand2pointers;

public class MaxSumSubArrayK {
    public static  void maxSumSubArrayK(int []arr,int n ,int k ){
        int maxsum=0;
        int sum=0;
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        for(int i =k;i<n;i++){
            sum+=arr[i];
            sum-=arr[i-k];
            maxsum=Math.max(maxsum,sum);
        }
        System.out.println("Max sum is "+maxsum);
    }
}

