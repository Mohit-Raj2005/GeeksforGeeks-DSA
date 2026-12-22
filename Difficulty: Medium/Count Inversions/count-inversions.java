class Solution {
    static int merge(int[] arr, int start, int end, int mid){
        int leftArrLen = mid - start + 1;
        int rightArrLen = end - mid;
        int[] leftArr = new int[leftArrLen];
        int[] rightArr = new int[rightArrLen];
        int k = start;
        
        for(int i=0; i<leftArrLen; i++){
            leftArr[i] = arr[k];
            k++;
        }
        
        k = mid + 1;
        for(int j = 0; j < rightArrLen; j++){
            rightArr[j] = arr[k];
            k++;
        }
        
        int i = 0;
        int j = 0;
        k = start;
        int inversionCount = 0;
        while(i < leftArrLen && j < rightArrLen){
            if(leftArr[i] <= rightArr[j]){
                arr[k] = leftArr[i];
                i++;
                k++;
            }
            else{
                arr[k] = rightArr[j];
                j++;
                k++;
                inversionCount = inversionCount + (leftArrLen - i); 
            } 
        }
        while(i < leftArrLen){
            arr[k] = leftArr[i];
            i++;
            k++;
        }
        while(j < rightArrLen){
            arr[k] = rightArr[j];
            j++;
            k++;
        }
        return inversionCount;
    }
    static int mergeSort(int[] arr, int start, int end){
        int mid = (start + end) /2;
        if(start > end){
            return 0;
        }
        if(start == end){
            return 0;
        }
        int leftInversion = mergeSort(arr, start, mid);
        int rightInversion = mergeSort(arr, mid+1, end);
        int intermediateInversion = merge(arr, start, end, mid);
        int TotalInversionCount = leftInversion + rightInversion + intermediateInversion;
        return TotalInversionCount;
    }
    public int inversionCount(int arr[]) {
        // this is the optimised solution using merge sort algorithm
        int start = 0;
        int end = arr.length - 1;
        int answer = mergeSort(arr, start, end);
        return answer;
        
        
        // brute force solution , checking pairs one by one and it will give tle 
        // int count = 0;
        // for(int i = 0; i < arr.length; i++){
        //     for(int j = i + 1; j < arr.length; j++){
        //         if(i < j && arr[i] > arr[j]){
        //             count++;
        //         }
        //         else{
        //             continue;
        //         }
        //     }
        // }
        // return count;
        
    }
}