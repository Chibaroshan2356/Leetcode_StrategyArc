class Solution {
    public String removeDuplicates(String s){
        Scanner sc = new Scanner(System.in);
        Stack<Character> st = new Stack<>();
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!st.isEmpty() && st.peek()==ch){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        StringBuilder a = new StringBuilder();
        while(!st.isEmpty()){
            a.append(st.pop());
        }
        return a.reverse().toString();
    }
}