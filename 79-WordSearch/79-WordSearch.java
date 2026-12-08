// Last updated: 08/12/2026, 22:51:32
class Solution {
    int[][] dis = {{1,0},{-1,0},{0,1},{0,-1}};
    boolean find(char[][] board,int i, int j , int idx ,String word)
    {
        if(idx == word.length()) return true;
        if(i<0||j<0||i>=board.length||j>=board[0].length||board[i][j] == '$') return false;

        if(board[i][j] != word.charAt(idx)) return false;
        char temp = board[i][j];
        board[i][j] = '$';
        for(int [] d : dis)
        {
            int ni = i + d[0];
            int nj = j + d[1];
            if(find(board,ni,nj,idx+1,word)) return true;
        }
        board[i][j] = temp;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        for(int i = 0;i < m;i++)
        {
            for(int j = 0; j < n;j++)
            {
                if(board[i][j] == word.charAt(0)
                    && find(board,i,j,0,word)) return true;
            }
        }
        return false;

    }
}