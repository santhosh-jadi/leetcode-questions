class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long a[]=new long[n];
        long b[]=new long[n];

        a[0]=nums[0];
        b[n-1]=nums[n-1];
        for(int i=1;i<n;i++){
            a[i]=a[i-1]+nums[i];
            b[n-i-1]=b[n-i]+nums[n-i-1];

        }
        long min=Integer.MAX_VALUE;
        long ans=0;

        for(int i=0;i<n;i++){
            long da=a[i]/(i+1);
            long db=0;

            if(i!=n-1){
                db=b[i+1]/(n-i-1);
            }

            long r=Math.abs(da-db);

            if(min>r){
                min=r;
                ans=i;
            }
        }

        return (int)ans;
        

    }
}