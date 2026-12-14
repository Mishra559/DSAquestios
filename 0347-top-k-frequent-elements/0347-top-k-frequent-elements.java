class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        int[] result = new int[k];

        Map<Integer, Integer> map = new HashMap<>();

        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        List<Integer> frequencies = map.values()
                .stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort(Map.Entry.comparingByValue(
                Comparator.reverseOrder()));
        int j = 0;

        for (Map.Entry<Integer, Integer> entry : list) {
            int num = entry.getKey();

            result[j++] = num;

            if (j == k) {
                break;
            }

        }

        return result;

    }
}