class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        Stack<Integer> st = new Stack<>();
        int a[] = new int[n];
        Arrays.fill(a, 0);

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                st.push(i);
            }
            else if (ch == ')') {
                if (!st.isEmpty()) {
                    st.pop();
                }
                else {
                    a[i] = 1;
                }
            }
        }
        while (!st.isEmpty()) {
            a[st.pop()] = 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (a[i] == 0) {
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}