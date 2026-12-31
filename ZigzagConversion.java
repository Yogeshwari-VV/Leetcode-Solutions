class Solution {
    public String convert(String s, int numRows) {
        if(numRows == 1){
            return s;
        }
        // Create storage for each row
        StringBuilder[] rows = new StringBuilder[numRows];
        for(int i=0;i<numRows;i++){
            rows[i] = new StringBuilder();
        }
        // Initialize movement
        int currentRow = 0;
        int direction = 1;
        // Simulate zigzag movement
        for(int i=0;i<s.length();i++){
            // Place character in current row
            rows[currentRow].append(s.charAt(i));
            // Change direction at boundaries
            if(currentRow == 0){
                direction = 1;
            }else if(currentRow == numRows-1){
                direction = -1;
            }
            currentRow += direction;
        }
        // Combine all rows
        StringBuilder res = new StringBuilder();
        for(int i=0;i<numRows;i++){
            res.append(rows[i]);
        }
        return res.toString();
    }
}