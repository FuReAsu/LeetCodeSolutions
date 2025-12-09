import java.util.HashMap;

class main {
	public static void main(String[] args){
		int[] nums = {2,5,6,7,9,11,13,20};
		int target = 24; 
		
		Solution sol = new Solution();
		int[] result = sol.twoSum(nums,target);
		
		for ( int i = 0; i < result.length; i++ ){
			System.out.print(result[i] + ",");
		}
		System.out.println();
	}
}

class Solution {
	public int[] twoSum(int[] nums, int target) {

		HashMap<Integer, Integer> hashmap = new HashMap<>();

		for ( int i = 0; i < nums.length; i++ ){
			int second_num = target - nums[i];
			if (hashmap.containsKey(second_num)){
				return new int[] {hashmap.get(second_num), i};
			}
			hashmap.put(nums[i],i);
		}
		return new int[] {0,0};
	}
}

