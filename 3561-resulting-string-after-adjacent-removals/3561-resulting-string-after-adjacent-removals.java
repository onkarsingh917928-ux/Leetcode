class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for(char ch : s.toCharArray()) {
            if(st.length() > 0) {
                char prev = st.charAt(st.length() - 1);

                if(Math.abs(prev - ch) == 1  || Math.abs(prev - ch)== 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }           
            }
            st.append(ch);
        }

        return st.toString();
    }
    
}