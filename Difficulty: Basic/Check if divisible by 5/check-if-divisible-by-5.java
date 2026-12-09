class Solution {
    public boolean divisibleBy5(String n) {
        // code here
        int unitDigit = (int)(n.charAt(n.length() - 1));
        unitDigit -= 48;
        if(unitDigit % 5 == 0)
            return true;
            
        // System.out.println(unitDigit);
        
        return false;
    }
};