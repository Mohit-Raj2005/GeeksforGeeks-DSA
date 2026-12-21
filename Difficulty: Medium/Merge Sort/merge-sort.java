class Solution {
  static void merge(int[] arr, int start, int end, int mid) {
    int leftArrLen = mid - start + 1;
    int rightArrLen = end - mid;
    int[] leftArr = new int[leftArrLen];
    int[] rightArr = new int[rightArrLen];

    int k = start;

    // copying elements to left array
    for (int i = 0; i < leftArrLen; i++) {
      leftArr[i] = arr[k];
      k++;
    }

    k = mid + 1;
    // copying elements to right array
    for (int j = 0; j < rightArrLen; j++) {
      rightArr[j] = arr[k];
      k++;
    }

    // merging logic
    int i = 0;
    int j = 0;
    k = start;

    while (i < leftArrLen && j < rightArrLen) {
      if (leftArr[i] < rightArr[j]) {
        arr[k] = leftArr[i];
        i++;
        k++;
      } 
      else {
        arr[k] = rightArr[j];
        j++;
        k++;
      }
    }
    
    
    // when the right array is consumed and the left array is left 
    while (i < leftArrLen) {
      arr[k] = leftArr[i];
      i++;
      k++;
    }
    
    // when the left array is consumed and the right array is left
    while (j < rightArrLen) {
      arr[k] = rightArr[j];
      j++;
      k++;
    }
  }
  public void mergeSort(int arr[], int l, int r) {
    int start = l;
    int end = r;
    // base case 
    if (start >= end) {
      return;
    }
    int mid = (start + end) / 2;
    mergeSort(arr, start, mid);
    mergeSort(arr, mid + 1, end);
    merge(arr, start, end, mid);
  }
}