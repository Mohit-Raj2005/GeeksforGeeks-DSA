class Solution {
    static void solve(String s,String outputString, ArrayList<String> answer){
        // base case if the remaining input string is empty 
        // means the output string is ready so add it to the answer
       if(s.isEmpty()){
           answer.add(outputString);
           return;
       }
       
       // extracting character one by one and placing it at the first position 
       // then calling recursively with the remainingString as input string and previous outputString + precious character as outputString
       for(int i = 0; i < s.length(); i++){
           char currentChar = s.charAt(i);
           String remainingString = s.substring(0,i) + s.substring(i+1);
           solve(remainingString, outputString + currentChar, answer);
       }
        
        
    }
    public ArrayList<String> permutation(String s) {
        ArrayList<String> answer = new ArrayList<>();
        solve(s, "", answer);
        Collections.sort(answer);
        return answer;
    }
}