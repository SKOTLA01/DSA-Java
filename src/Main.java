import Slidingwindowand2pointers.LongestWindowSumLessThanK;
import Slidingwindowand2pointers.MaxConsecutiveOnes;
import Slidingwindowand2pointers.MaxSumSubArrayK;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int [] arr=new int[]{10,20,33,12,22,11,40,21,55,90,22};
        int maxsum=60;
        System.out.println("Brute force method");
        LongestWindowSumLessThanK.bruteForce(arr,arr.length,maxsum);

        System.out.println("Optimal method");
        LongestWindowSumLessThanK.optimalSol(arr,arr.length,maxsum);

        System.out.println("Most optiomal ");

        LongestWindowSumLessThanK.mostOptiomalSol(arr,arr.length,maxsum);

        System.out.println("Max sum of window 3 ");
        MaxSumSubArrayK.maxSumSubArrayK(arr,arr.length,3);

        System.out.println("Maxim consecutive onese");
        int []arr2=new int[]{0,0,0,0,0,0,0,0,0,1,0};
        MaxConsecutiveOnes.maxConsecutiveOnes(a1qqwqwqq q[rr2,4);
    }
}