class Solution {
    public int distMoney(int money, int children) {
        
        if (money < children) {
            return -1;
        }

        int remaining = money - children;
        int count = 0;

        for (int i = 0; i < children; i++) {
            if (remaining >= 7) {
                remaining -= 7;
                count++;
            } else {
                break;
            }
        }

        if (remaining == 0) {
            return count;
        }

        if (count == children) {
            return count - 1;
        }

        if (remaining == 3 && children - count == 1) {
            return count - 1;
        }

        return count;
    }
}