class Solution {
    public int minimumBuckets(String hamsters) {
        int count = 0;
        char[] arr = hamsters.toCharArray();
        int n = arr.length;

        for(int i = 0; i < n; i++){
            int left = i - 1;
            int right = i + 1;

            if(arr[i] == 'H'){
                if(left >= 0 && arr[left] == 'B'){
                    continue;
                }else if(right < n && arr[right] == '.'){
                    arr[right] = 'B';
                    count++;
                }else if(left >= 0 && arr[left] == '.'){
                    arr[left] = 'B';
                    count++;
                }else{
                    return -1;
                }
            }
        }
        return count;
    }
}