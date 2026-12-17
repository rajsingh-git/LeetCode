class Solution {
    // here we are checking for prime no (function of checking prime)
    // private coz will works only on function calling
    private boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2 || n == 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
    public int diagonalPrime(int[][] nums) {       
        int largest = 0;
        int n = nums.length;
        
        for (int i = 0; i < n; i++) {
            int mainDiag = nums[i][i];
            int antiDiag = nums[i][n - i - 1];
            
            if (isPrime(mainDiag)) {
                largest = Math.max(largest, mainDiag);
            }
            if (isPrime(antiDiag)) {
                largest = Math.max(largest, antiDiag);
            }
        }  
        return largest;
    }
    
}