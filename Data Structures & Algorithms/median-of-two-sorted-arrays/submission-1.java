class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int i = 0;
        int j = 0;

        int previous=0;
        int current=0;
        int total=m+n;
        int mid=total/2;
        for(int k=0;k<=mid;k++){
        previous=current;
        if(i<m&&(j==n||nums1[i]<=nums2[j])){
        current=nums1[i];
        i++;
        }
        else{
        current=nums2[j];
        j++;
        }
        }
        if(total%2!=0){
        return current;
        } else{
        return (current+previous)/2.0;
        }
    }
}