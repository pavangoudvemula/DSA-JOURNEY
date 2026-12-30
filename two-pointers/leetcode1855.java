// 1855. Maximum Distance Between a Pair of Values
//PATTERN: USING TWO POINTERS (two pointers on two arrays)
/*APPROACH: since the array are in sorted order we check at the i th and jt pointer
 whether they are in valid states or not 
 if yes claculate maxl_length then move the right pointer because we need max_length ,increasing right pointer will helps to find max_distance blw them ,
 if they are not in  valid state we check if i>j then we move the jth pointer 
 if nums1[i] >nums2[j] then move the ith pointer becuase it cant be useful for other array elements because array is in decreasing order discrding ith pointer is safe because it is greater than every remiang elements it creates a invalid state so ,discrding it helps to avoid unnesscary comparisions.
*/
//TIME COMPLEXITY: O(N);
//SPACE COMPLEXITY: O(1);

class Solution {
    public int maxDistance(int[] nums1, int[] nums2) {
        int i=0,j=0;
        int max_length=0;
        while(i<nums1.length && j<nums2.length){
       
       
            if(i>j ){
                j++;
            }

            else if(nums1[i] >nums2[j]){
                i++;
            }
            else{
                max_length=Math.max(j-i,max_length);
                j++;
            }
        }
        return max_length;
        
    }
}