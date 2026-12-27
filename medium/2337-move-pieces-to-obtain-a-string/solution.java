class Solution {
    public boolean canChange(String start, String target) {
        //L은 왼쪽으로만 이동 가능
        //R은 오른쪽으로만 이동가능
        //즉 R 오른쪽에 L이있거나 L 왼쪽에 R이 있으면 안됨
        //target R 보다 R이 더 오른쪽에 있거나 target L이 L이 더 왼쪽에있으면 false

        int n = start.length();
    
        int sIndex = 0;
        int tIndex = 0;

        while (sIndex < n || tIndex < n) {
            while (sIndex < n && start.charAt(sIndex) == '_') {
                sIndex++;
            }
            while (tIndex < n && target.charAt(tIndex) == '_') {
                tIndex++;
            }
            if ((tIndex == n && sIndex < n) || (sIndex == n && tIndex < n)) return false;
            if (tIndex == n && sIndex == n) break;
            char sCurrent = start.charAt(sIndex);
            char tCurrent = target.charAt(tIndex);
            if (sCurrent != tCurrent) return false;
            if (sCurrent == 'L' && tIndex > sIndex) return false;
            if (sCurrent == 'R' && sIndex > tIndex) return false;
            sIndex++;
            tIndex++;
        } 
        return true;
    }
}