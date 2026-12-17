class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Integer[] order = new Integer[position.length];
        for (int i = 0; i < position.length; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) ->
            Integer.compare(position[b], position[a])
        );

        Stack<Double> list = new Stack<>();

        for (int i : order) {
            double arr = (double) (target - position[i]) / speed[i];

            if (list.isEmpty() || arr > list.peek()) {
                list.push(arr); 
            }
        }

        return list.size();
    }
}