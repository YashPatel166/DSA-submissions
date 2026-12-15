
class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<String, Set<Character>> squares = new HashMap<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char digit = board[r][c];
                if (digit == '.') {
                    continue;
                }

                String squareKey = (r / 3) + "," + (c / 3);

                // Create sets for these groups the first time we encounter them.
                if (!rows.containsKey(r)) {
                    rows.put(r, new HashSet<>());
                }
                if (!cols.containsKey(c)) {
                    cols.put(c, new HashSet<>());
                }
                if (!squares.containsKey(squareKey)) {
                    squares.put(squareKey, new HashSet<>());
                }

                // A digit must be unique within its row, column, and square.
                if (rows.get(r).contains(digit)
                        || cols.get(c).contains(digit)
                        || squares.get(squareKey).contains(digit)) {
                    return false;
                }

                rows.get(r).add(digit);
                cols.get(c).add(digit);
                squares.get(squareKey).add(digit);
            }
        }

        return true;
    }
}