class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] bulbStatus = new int[100];
        Arrays.fill(bulbStatus, 0);
        for (Integer bulb : bulbs) {
            bulbStatus[bulb - 1] = 1 - bulbStatus[bulb - 1];
        }
        List<Integer> answer = new ArrayList<Integer>();
        for (int i = 0; i < 100; i++) {
            if (bulbStatus[i] == 1)
                answer.add(i + 1);
        }
        return answer;
    }
}