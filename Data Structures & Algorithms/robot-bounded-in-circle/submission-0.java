class Solution {
    public boolean isRobotBounded(String instructions) {
        int x = 0, y = 0;
        int dirX = 0;
        int dirY = 1;

        for(char c: instructions.toCharArray()){
            if(c=='G'){
                x += dirX;
                y += dirY;
            }

            else if(c=='L'){
                int temp = dirX;
                dirX = -dirY;
                dirY = temp;
            }

            else{
                int temp = dirY;
                dirY = -dirX;
                dirX = temp;                
            }
        }

        return (x==0 && y == 0) || (dirX!=0 || dirY!=1);
    }
}