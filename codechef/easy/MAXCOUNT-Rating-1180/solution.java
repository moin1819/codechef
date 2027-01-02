import java.util.HashMap;
class Solution{
    public int[] mostFrequent(int N, int[] A){
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxFreq = 0;
        int bestElem = Integer.MAX_VALUE;
        for (int i = 0; i < N; i++){
            int num = A[i];

            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (int num : map.keySet()){
            int count = map.get(num);
            if (count > maxFreq) {
                maxFreq = count;
                bestElem = num;
            }
            else if (count == maxFreq && num < bestElem){
                bestElem = num;
            }
        }
        return new int[]{bestElem, maxFreq};
    }
}