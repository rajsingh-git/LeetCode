class Solution {
    public int earliestTime(int[][] tasks) {
        int finalSum = tasks[0][0] + tasks[0][1];

        for(int i=1;i<tasks.length;i++) {
            int sum = tasks[i][0];
            sum += tasks[i][1];
            finalSum = Math.min(finalSum, sum);
        }
        return finalSum;
    }
}