class Solution {
    public String reverseVowels(String s) {
        char c[]=s.toCharArray();
        int start=0;
        int end=s.length()-1;
        while(start<end) {
          while(!isVowel(c[start]) && start<end) {
            start++;
        }
        while(!isVowel(c[end]) && start<end) {
            end--;
        }
        char temp = c[start];
        c[start]=c[end];
        c[end]=temp;
        start++;
        end--;
    }
 return new String(c);
}
    
    public boolean isVowel(char c) {
        if(c=='a' || c=='i' || c=='e' || c=='o' || c=='u' || c=='A' || c=='E' || c=='I' || c=='O' || c=='U') {
            return true;
        }
            return false;
    }
}