class Solution {
    public int lengthOfLongestSubstring(String s) {
int i=0;
int max=0;

for(int j=0;j<s.length();j++){
while(s.substring(i,j).indexOf(s.charAt(j))!=-1){
    i++;
}
max=Math.max(max,j-i+1);

}    
return max;
}
}