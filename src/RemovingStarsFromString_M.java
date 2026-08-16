import java.util.ArrayList;
import java.util.Stack;

public class RemovingStarsFromString_M {
    public String removeStars(String s) {
        ArrayList<Character> list = new ArrayList<>();
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) != '*') {
                st.push(s.charAt(i));
            }
            else {
                if(!st.isEmpty()) {
                    st.pop();
                }
            }
        }
        while(!st.isEmpty()) {
            list.add(st.pop());
        }
        String str = "";
        for(int i = list.size() - 1;  i >= 0; --i) {
            str += list.get(i);
        }
        return str;
    }
}
