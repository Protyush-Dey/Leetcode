class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] arr = new int[n+m];
        int i=0;
        int j=0;
        int k=0;
        while(i<m && j<n){
            if(nums1[i]>nums2[j]){
                arr[k]=nums2[j];
                j++;
            }
            else{
                arr[k]=nums1[i];
                i++;
            }
            k++;
        }
        while(i<m){
            arr[k]=nums1[i];
            k++;
            i++;
        }
        while(j<n){
            arr[k]=nums2[j];
            k++;
            j++;
        }
        for(int x = 0; x<(n+m); x++){
            nums1[x] = arr[x];
        }
        return;
    }
}
