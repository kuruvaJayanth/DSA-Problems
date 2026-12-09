class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int origColor = image[sr][sc];
        if (origColor == color) {
            return image;
        }
        dfs(image, sr, sc, origColor, color);
        return image;
    }

    private void dfs(int[][] image, int r, int c, int origColor, int newColor) {
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length) {
            return;
        }
        if (image[r][c] != origColor) {
            return;
        }

        image[r][c] = newColor;

        dfs(image, r - 1, c, origColor, newColor); // Up
        dfs(image, r + 1, c, origColor, newColor); // Down
        dfs(image, r, c - 1, origColor, newColor); // Left
        dfs(image, r, c + 1, origColor, newColor); // Right
    }
}