class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
		int[] newArray = new int[n];
		k=k%n;
		int i=n-1;
		while(i>=0)
		{
			int newIndex=(i+k)%n;
			newArray[newIndex]=nums[i];
			i--;
		}
		for(int j=0;j<n;j++)
		{
            nums[j] = newArray[j];
		}
    }
}