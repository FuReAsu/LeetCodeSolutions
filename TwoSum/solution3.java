import java.util.HashMap;

class main {
	public static void main(String[] args){
		int[] nums = {2,5,9,3,6,10,15};
		int target = 15; 
		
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
		int[] result = new int[2];

		for ( int i = 0; i < nums.length; i++ ){
			hashmap.put(nums[i],i);
		}

		for ( int i = 0; i < nums.length; i++ ){
			Integer second_num = target - nums[i];
			Integer j = hashmap.get(second_num);
			if ( j != null){
				if ( i == j ){
					continue;
				}
				else if (i < j){
					result[0] = i;
					result[1] = j;
					break;
				}
				else {
					result[0] = j;
					result[1] = i;
					break;
				}
			}
			else {
				continue;
			}
		}
		return result;
	}
}

