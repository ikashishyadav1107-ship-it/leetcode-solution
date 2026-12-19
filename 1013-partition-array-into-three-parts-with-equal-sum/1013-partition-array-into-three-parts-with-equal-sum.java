class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
       int totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }
        if (totalSum % 3 != 0) {
            return false;
        }
        int part = totalSum / 3;
        int counter = 0;
        int temp = 0;
        for (int i = 0; i < arr.length; i++) {
            temp += arr[i];
            if(temp==part){
            counter++;
            temp = 0;
            if(counter==3){
            return true;
            }
        }
    }
        return false;
    }
}