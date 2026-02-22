package Slidingwindowand2pointers;

public class MaxConsecutiveOnes {
    public static void maxConsecutiveOnes(int [] arr ,int k){
        int l=0,r=0;
        int maxsubones=0;
        int tempcountones=0;
        int k2=k;
        while (r<arr.length){
            if(arr[r]==1){
                tempcountones+=1;
            }
            else if(arr[r]==0){
                if(k2!=0){
                    tempcountones+=1;
                    k2-=1;
                }
                else{
                    maxsubones=Math.max(maxsubones,tempcountones);
                    tempcountones=0;
                    k2=k;
                    r--;
                }
            }
            r++;
        }
        maxsubones=Math.max(maxsubones,tempcountones);
        System.out.println("Maximum consecutive ones = "+maxsubones);
    }
}
