import java.util.*;
class Solution {
    public int calPoints(String[] o) {
        Stack<Integer> s = new Stack<>();
        for(String op : o){
            if(op.equals("C")){
                s.pop();
            }
            else if(op.equals("D")){
                s.push(s.peek()*2);
            }
            else if(op.equals("+")){
                int a = s.pop();
                int b = s.peek();
                s.push(a);
                s.push(a+b);
            }
            else {
                s.push(Integer.parseInt(op));
            }
        }
        int sum =0;
        while(!s.isEmpty()){
            sum+=s.pop();
        }
        return sum;
    }
}