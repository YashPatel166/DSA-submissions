
class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer, Set<Character>> row = new HashMap<>();
        HashMap<Integer, Set<Character>> cols = new HashMap<>();
        HashMap<String, Set<Character>> sqrs = new HashMap<>();

        for(int r = 0; r < 9;r++){
            for(int c = 0; c < 9;c++){
                char digit = board[r][c];
                if(digit == '.'){
                    continue;
                }

                String square = (r/3) + "," + (c/3);

                if(!row.containsKey(r)){
                    row.put(r, new HashSet<>());
                }

                if(!cols.containsKey(c)){
                    cols.put(c, new HashSet<>());
                }

                if(!sqrs.containsKey(square)){
                    sqrs.put(square, new HashSet<>());
                }

                if(row.get(r).contains(digit) || cols.get(c).contains(digit) ||
                    sqrs.get(square).contains(digit)){
                        return false;
                }

                row.get(r).add(digit);
                cols.get(c).add(digit);
                sqrs.get(square).add(digit);

            }

        }
                    return true;
    }
}