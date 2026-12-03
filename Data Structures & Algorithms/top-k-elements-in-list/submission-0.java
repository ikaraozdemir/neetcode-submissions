class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> numberFreqs = new HashMap<>();
        int[] output = new int[k];

        for (int i : nums) {
            numberFreqs.put(i, numberFreqs.getOrDefault(i, 0) + 1);
        }

        for (int i = 0; i < k; i++) {
            int maxFreq = Collections.max(numberFreqs.values());

            Integer targetKey = numberFreqs.entrySet()
                                    .stream()
                                    .filter(entry -> entry.getValue().equals(maxFreq))
                                    .map(Map.Entry::getKey)
                                    .findFirst()
                                    .orElse(null);

            output[i] = targetKey;

            numberFreqs.remove(targetKey);
        }

        return output;
    }
}
