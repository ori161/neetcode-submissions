class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        if(position.length == 0){
            return 0;
        }
        if(position.length == 1){
            return 1;
        }
        Stack<Double>tStack = new Stack<>();
        Map<Integer,Integer>posToSpeed = new HashMap<>();
        for(int i = 0; i < position.length; i++){
            posToSpeed.put(position[i], speed[i]);
        }
        quickSort(position, 0, position.length - 1);
        for(int i = 0; i < position.length - 1; i++){
            double timeFirst =(double)(target - position[i])/posToSpeed.get(position[i]);
            double timeSecond =(double)(target - position[i + 1])/posToSpeed.get(position[i + 1]);
            if(timeFirst >= timeSecond){
                if(tStack.isEmpty() || timeFirst > tStack.peek()){
                    tStack.push(timeFirst);
                }
            }
            else{
                if(tStack.isEmpty() || timeFirst > tStack.peek()){
                    tStack.push(timeFirst);
                    tStack.push(timeSecond);
                }
                else if(timeSecond > tStack.peek()){
                    tStack.push(timeSecond);
                }
            }
        }
        return tStack.size();
    }

    public void quickSort(int[]arr, int low, int high){
        if(low < high){
            int pivot = partition(arr, low, high);
            quickSort(arr, low, pivot - 1);
            quickSort(arr, pivot + 1, high);
        }
    }
    public int partition(int[]arr, int low, int high){
        int pivot = arr[low];
        int left = low;
        int right = high;
        while(left < right){
            while(left < right && arr[left] >= pivot){
                left++;
            }
            while(arr[right] < pivot){
                right--;
            }
            if(left < right){
                int temp = arr[right];
                arr[right] = arr[left];
                arr[left] = temp;            
            }
        }
        arr[low] = arr[right];
        arr[right] = pivot;
        return right;
    }
}

