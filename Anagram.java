public class Anagram {
    public static void main(String[] args) {
        String s="anagram";
        String t="nagaram";
        System.out.println(isAnagram(s, t));
    }
        public static Boolean isAnagram(String s,String t){
       
        int s1=s.length();
        int s2=t.length();
        if(s1!=s2){
            return false;
        }
        else{
            int count[]=new int[26];
            for(int i=0;i<s1;i++){
                count[s.charAt(i)-'a']++;
            }
            for(int i=0;i<s2;i++){
                count[t.charAt(i)-'a']--;
             }
              for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                return false;
            }
        }
          return true;
        }
    }
    
}
