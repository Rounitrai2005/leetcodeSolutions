class NumArray {
    public int n;
    public int[] tree;
    public NumArray(int[] nums) {
        n=nums.length;
        tree=new int[4*n];
        build(0,0,n-1,nums);
    }
    private void build(int idx,int low,int high,int[] nums){
        if(low==high){
            tree[idx]=nums[low];
            return;
        }
        int mid=low+(high-low)/2;
        build(2*idx+1,low,mid,nums);
        build(2*idx+2,mid+1,high,nums);
        tree[idx]=tree[2*idx+1]+tree[2*idx+2];
    }
    public void update(int index, int val) {
        update(0, 0, n - 1, index, val);
    }
    private void update(int idx,int low,int high,int i, int val) {
        if(low==high){
            tree[idx]=val;
            return;
        }
        int mid=low+(high-low)/2;
        if(i<=mid){
            update(2*idx+1,low,mid,i,val);
        }
        else{
            update(2*idx+2,mid+1,high,i,val);
        }
        tree[idx]=tree[2*idx+1]+tree[2*idx+2];
    }
    private int query(int idx, int low, int high,int left, int right) {
        if (high < left || low > right) {
        return 0;
        }
        if (left <= low && high <= right) {
        return tree[idx];
    }
        int mid = low + (high - low) / 2;
        int l = query(2 * idx + 1, low, mid, left, right);
        int r = query(2 * idx + 2, mid + 1, high, left, right);
        return l + r;
    }
    
    public int sumRange(int left, int right) {
        return query(0, 0, n - 1, left, right);
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */