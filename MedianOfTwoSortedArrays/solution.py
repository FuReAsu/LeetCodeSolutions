def findMedianSortedArrays(nums1: list[int], nums2: list[int]) -> float:
    merged_list = nums1 + nums2
    merged_list.sort()

    if len(merged_list) % 2 == 0:
        index1: int = int(len(merged_list)/2)
        index2: int = index1 - 1
        median: float = (merged_list[index1] + merged_list[index2])/2.0
        return median
    
    index: int = int(len(merged_list)/2)
    median: float = merged_list[index]
    return median

nums1 :list[int]= [1,3,5,7,9]
nums2 :list[int]= [2,4,6,8,10]

median: float = findMedianSortedArrays(nums1,nums2)

print(median)
