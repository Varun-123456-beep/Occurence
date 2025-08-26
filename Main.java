class Solution {
    public int leftMost(int[] nums, int target){
        int l = 0;
        int r = nums.length-1;

        while(l<=r){
            int mid = l + (r-l)/2;
            if(nums[mid]<target){
                l = mid + 1;
            }
            else{
                r = mid - 1;
            }
        }

        if(l>=nums.length){
            return -1;
        }

        if(nums[l]!=target){
            return -1;
        }

        return l;
    }

        public int rightMost(int[] nums, int target){
        int l = 0;
        int r = nums.length-1;

        while(l<=r){
            int mid = l + (r-l)/2;
            if(nums[mid]<=target){
                l = mid + 1;
            }
            else{
                r = mid - 1;
            }
        }
        if(r<0) return -1;

        if(nums[r]!=target){
            return -1;
        }

        return r;
    }

    public int[] searchRange(int[] nums, int target) {
        int first = leftMost(nums,target);
        int last = rightMost(nums,target);
        int arr[] = {first,last};
        return arr;
    }
}

