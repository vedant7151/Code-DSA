public class MaxArea {

    public int areaOfMaxDiagonal(int[][] dimensions) {
        if (dimensions.length == 0) {
            return 0;
        }
        int area = 0;
        int idx = 0;

        for (int i = 0; i < dimensions.length; i++) {
            int currentArea = (int) Math.sqrt((dimensions[i][0] * dimensions[i][0]) + (dimensions[i][1] * dimensions[i][1]));
            if (currentArea > area) {
                area = currentArea;
                idx = i;
            }
        }

        return dimensions[idx][0] * dimensions[idx][1];
    }

    public static void main(String[] args) {
        
    }
}
