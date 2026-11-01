
class Solution {
    public boolean isValidSudoku(char[][] board) {

        HashSet<Character> row = new HashSet<>();
        HashSet<Character> box1 = new HashSet<>();
        HashSet<Character> box2 = new HashSet<>();
        HashSet<Character> box3 = new HashSet<>();

        ArrayList<HashSet<Character>> col = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            col.add(new HashSet<>());
        }

        int boxCount = 0;

        for (int i = 0; i < 9; i++) {

            for (int j = 0; j < 9; j++) {

                char value = board[i][j];

                if (value == '.') {
                    continue;
                }

                // Row validation
                if (row.contains(value)) {
                    return false;
                }

                row.add(value);

                // Column validation
                if (col.get(j).contains(value)) {
                    return false;
                }

                col.get(j).add(value);

                // Box validation
                if (j < 3) {

                    if (box1.contains(value)) {
                        return false;
                    }

                    box1.add(value);

                } else if (j < 6) {

                    if (box2.contains(value)) {
                        return false;
                    }

                    box2.add(value);

                } else {

                    if (box3.contains(value)) {
                        return false;
                    }

                    box3.add(value);
                }
            }

            // Reset row after each row
            row.clear();

            // Reset boxes after every three rows
            if ((i + 1) % 3 == 0) {
                box1.clear();
                box2.clear();
                box3.clear();

                boxCount += 3;
            }
        }

        return true;
    }
}