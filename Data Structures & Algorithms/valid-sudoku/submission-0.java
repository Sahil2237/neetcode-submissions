class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        for(int i =0;i<board.length;i++)
        {
            Set<Character> set = new HashSet<>();
            for(int j=0;j<board[i].length;j++)
            {
                char ch = board[i][j];
                if(ch=='.')
                {
                    continue;
                }
                if(set.contains(ch))
                {
                    return false;
                }
                set.add(ch);

            }
        }

        for(int i =0;i<board.length;i++)
        {
            Set<Character> set = new HashSet<>();
            for(int j=0;j<board[i].length;j++)
            {
                char ch = board[j][i];
                if(ch=='.')
                {
                    continue;
                }
                if(set.contains(ch))
                {
                    return false;
                }
                set.add(ch);

            }
        }
        for(int square=0;square<board.length;square++)
        {
            Set<Character> seen = new HashSet<>();
        
        for(int i=0;i<board.length/3;i++)
        {
            for(int j=0;j<board.length/3;j++)
            {
                
                int row = (square/3) * 3+ i;
                int column = (square%3)*3+j;
                if(board[row][column] == '.')
                {
                    continue;
                }
                if(seen.contains(board[row][column]))
                {
                    return false;
                }
                seen.add(board[row][column]);

            }
        }

        }

        return true;
        
    }
}
