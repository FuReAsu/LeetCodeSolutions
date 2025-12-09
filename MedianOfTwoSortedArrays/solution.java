class main {
	  public static void main(String[] Args){

			int[] nums1 = {1,5,8,10,15};
			int[] nums2 = {2,6,7};

			double median = Solution.findMedianSortedArrays(nums1,nums2);
			System.out.println(median);
	  }
}
class Solution {

      public static double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int len = nums1.length + nums2.length;
        int[] merged_array = new int[len];

        int nums1_ptr = 0;
        int nums2_ptr = 0;

        for (int i = 0; i < len; i++) {

          if (nums1_ptr >= nums1.length){
            merged_array[i] = nums2[nums2_ptr];
            nums2_ptr++;
          }

          else if (nums2_ptr >= nums2.length){
            merged_array[i] = nums1[nums1_ptr];
            nums1_ptr++;
          }

          else if ( nums1[nums1_ptr] < nums2[nums2_ptr] ){
            merged_array[i] = nums1[nums1_ptr];
            nums1_ptr++;

          } else {
          merged_array[i] = nums2[nums2_ptr];
          nums2_ptr++; 
          }
      }

      for (int j = 0; j < len; j++) {
        System.out.println(merged_array[j]);
      }

        if (len % 2 == 0) {
            int index1 = (len / 2);
            int index2 = index1 - 1;
            double median = (merged_array[index1] + merged_array[index2]) / 2.0;
            return median;
        }

        int index = (len / 2);
        double median = (merged_array[index]);
        return median;
    }
}
