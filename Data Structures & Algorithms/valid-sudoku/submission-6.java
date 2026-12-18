class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer, Set<Character>> rows = new HashMap<>();
        HashMap<Integer, Set<Character>> cols = new HashMap<>();
        HashMap<String, Set<Character>> sq = new HashMap<>();

        for(int r = 0; r < 9; r++){
            for(int c = 0; c < 9;c++){
                char digit = board[r][c];
                if(digit == '.'){
                    continue;
                }

                String square = (r/3) + "," + (c/3);

                if(!rows.containsKey(r)){
                    rows.put(r, new HashSet<>());
                }

                if(!cols.containsKey(c)){
                    cols.put(c, new HashSet<>());
                }

                if(!sq.containsKey(square)){
                    sq.put(square, new HashSet<>());
                }

                if(rows.get(r).contains(digit) || cols.get(c).contains(digit) ||
                    sq.get(square).contains(digit)){
                        return false;
                }

                rows.get(r).add(digit);
                cols.get(c).add(digit);
                sq.get(square).add(digit);
            }
        }
        return true;
    }
}
