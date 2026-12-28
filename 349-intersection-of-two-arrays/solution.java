// 4 ms | 44.1 MB
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[]ans=new int[nums1.length];
        int k=0;
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    boolean found=false;
                    for(int x=0;x<k;x++){
                        if(ans[x]==nums1[i]){
                            found=true;
                            break;
                        }
                    }
                    if(!found){
                        ans[k]=nums1[i];
                        k++;
                    }
                    break;
                }
            }
        }
        return java.util.Arrays.copyOf(ans,k);
    }
}