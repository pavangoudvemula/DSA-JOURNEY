// 80. Remove Duplicates from Sorted Array II
// Pattern: using two pointers (same direction two pointers)
/*
Approach: 
   we use same direction two pointers we move the right pointer till it is diifernt from left pointer
   we check the group size by using right-left is its size is >=2 then we increment count with 2 and using pos pointer.
   it will point the valid positions we set two elemnts at pos,pos+1 if size is 1 then we update only one element keep in its valid position
   we iterate till we reach end of lopp after end of loop we need to check the size of group because we need handle remaing elements which are not handled





*/
//TIME-COMPLEXITY: O(N)
//SPACE COMPLEXITY: O(1)




class Solution {
    public int removeDuplicates(int[] nums) {
        int left=0;
        int right=0;
        int count=0;
        int pos=0;
        while(right<nums.length){
            if(nums[left]==nums[right]){
                right++;
            }
            else{
                if(right-left >=2){
                    count+=2;
                    nums[pos]=nums[left];
                    pos++;
                    nums[pos]=nums[left];
                    pos++;

                }
                else{
                    count+=1;
                    nums[pos]=nums[left];
                    pos++;
                }
                left=right;
            }



        }
        if(right-left>=2){
            count+=2;
            nums[pos]=nums[left];
                    pos++;
                    nums[pos]=nums[left];
                    pos++;
        }
        else{
            count+=1;
             nums[pos]=nums[left];
                    pos++;
        }
        return count;
        
    }
}