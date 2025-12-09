#include <stdio.h>
#include <malloc.h>

int* twoSum(int* nums, int numsSize, int target, int* returnSize) {

  int *target_arr;
  target_arr = (int*) malloc(2 * sizeof(int));

  int i = 0;
  int j = 0;

  while (1) {
    if (i >= numsSize) {
        break;
    }
    if (i == j) {
        j++;
        continue;
    }
    if (nums[i] + nums[j] == target) {
        if (i > j) {
            target_arr[0] = j;
            target_arr[1] = i;
        } else {
            target_arr[0] = i;
            target_arr[1] = j;
        }
        break;
    }
    if (j < numsSize - 1) {
        j++;
    } else {
        j = 0;
        i++;
    }
  }

  *returnSize = 2;
  return target_arr;
}

int main(){
  int nums[5] = {2,5,6,8,10};
  int *nums_ptr = nums;
  int numsSize = 5;
  int target = 10;
  int returnSize = 0;
  int *returnSizePtr = &returnSize;

  int *target_arr = twoSum(nums_ptr,numsSize,target,returnSizePtr);
  
  for (int i = 0; i < *returnSizePtr; i++){
    printf("%d,",target_arr[i]);
  }
  printf("\n");

  free(target_arr);
}
