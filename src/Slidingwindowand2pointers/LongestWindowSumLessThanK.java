package Slidingwindowand2pointers;

import java.rmi.MarshalException;

public class LongestWindowSumLessThanK {
    public static void mostOptiomalSol(int []arr,int n,int k){

            int maxwindow=0,l=0,r=0,sum=0;
            for(;r<n;r++){
                sum+=arr[r];
                if(sum<=k){
                    maxwindow= Math.max(maxwindow,r-l+1);
                }
                else {

                    while (r-l+1>maxwindow){
                        sum-=arr[l];
                        l++;
                    }
                }
            }
            System.out.println("Maximum subarray of sum less than "+k+" is  : "+maxwindow);


    }

    public static void optimalSol(int []arr,int n,int k){
        int maxwindow=0,l=0,r=0,sum=0;
        for(;r<n;r++){
            sum+=arr[r];
            if(sum<=k){
                maxwindow= Math.max(maxwindow,r-l+1);
            }
            else {
                while (sum>k){
                    sum-=arr[l];
                    l++;
                }
            }
        }
        System.out.println("Maximum subarray of sum less than "+k+" is  : "+maxwindow);

    }

    public static void bruteForce(int []arr,int n,int k){
        int maxwindow=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for (int j=i;j<arr.length;j++){
                sum+=arr[j];
                if(sum<=k){
                    maxwindow=Math.max(maxwindow,j-i+1);
                }
                else
                    break;
            }
        }
        System.out.println("Maximum subarray of sum less than "+k+" is  : "+maxwindow);
    }
}