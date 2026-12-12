class Solution {
    public int evalRPN(String[] tokens) {
        int n = tokens.length;
        Stack<Integer> st = new Stack<>();
        int a = 0;
        int b = 0;

        for (int i = 0; i < n; i++) {
            String ch = tokens[i];

            if (ch.equals("+") || ch.equals("*") ||
                ch.equals("/") || ch.equals("-")) {

                b = st.pop();
                a = st.pop();

                switch (ch) {
                    case "+":
                        st.push(a + b);
                        break;
                    case "-":
                        st.push(a - b);
                        break;
                    case "*":
                        st.push(a * b);
                        break;
                    case "/":
                        st.push(a / b);
                        break;
                }
            } else {
                int k = Integer.parseInt(ch);
                st.push(k);
            }
        }
        return st.pop();
    }
}