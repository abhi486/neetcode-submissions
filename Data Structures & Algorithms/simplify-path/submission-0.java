class Solution {
    public String simplifyPath(String path) {
        String[] tokens = path.split("/");
        List<String> stack = new ArrayList<>();

        for (String token : tokens) {
            if (token.length() == 0) continue;

            if (token.equals("..")) {
                // parent file
                if (stack.size() > 0) stack.remove(stack.size() - 1);
            }
            else if (token.equals(".")) {
                // Current file
            }
            else {
                stack.add(token);
            }
        }

        if (stack.size() == 0) return "/";

        System.out.println(stack);
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < stack.size(); i++) {
            if (stack.get(i).length() == 0) continue;

            ans.append("/").append(stack.get(i));
        }

        return ans.toString();
    }
}