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
                list.push(arr); // This car forms a new fleet.
            }
            // Otherwise, it catches the fleet ahead and joins it.
        }

        return list.size();
    }
}