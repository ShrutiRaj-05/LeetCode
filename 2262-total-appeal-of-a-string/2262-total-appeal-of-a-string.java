class Solution {
    public long appealSum(String s) {
        int[] last =new int[26];
        Arrays.fill(last,-1);
        long endingSum = 0;
        long answer = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int index = ch -'a';
            endingSum += i - last[index];
            answer += endingSum;
            last[index] = i;

        }
        return answer;
    }
}