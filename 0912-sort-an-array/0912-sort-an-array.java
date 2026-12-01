class Solution {
    public int[] sortArray(int[] nums) {
        int[] array = new int[100001];

        for (int num : nums) {
            array[num + 50000]++; 
        }

        int index = 0;
        for (int i = 0; i < 100001; i++) {
            while (array[i] > 0) {
                nums[index++] = i - 50000;
                array[i]--;
            }
        }

        return nums;
    }
}