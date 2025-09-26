public class MaxPoints {

    public static int maxScore(int[] cardPoints, int k) {
        int maxSum = 0;
        int rightSum = 0;
        int leftSum = 0;

        for (int i = 0; i <= k-1; i++) {
            leftSum = leftSum+ cardPoints[i];
        }

        maxSum = leftSum;
        int rightIndex = cardPoints.length -1;

        for (int i = k-1; i>=0; i--) {
            leftSum = leftSum - cardPoints[i];
            rightSum = rightSum + cardPoints[rightIndex];
            rightIndex-=1;
            maxSum = Math.max(maxSum, leftSum + rightSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int cardPoints[] = {1,2,3,4,5,6,1};
        System.out.println(maxScore(cardPoints, 3));
    }
}