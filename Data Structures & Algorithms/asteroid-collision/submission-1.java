class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int x : asteroids) {
            if (stack.size() == 0) {
                stack.push(x);
            }
            else if (stack.peek() > 0 && x < 0) {
                boolean insert = true;
                while (stack.size() > 0 && stack.peek() > 0) {
                    int y = stack.peek();
                    if (y < Math.abs(x)) {
                        stack.pop();
                        continue;
                    }
                    else if (y == Math.abs(x)) {
                        insert = false;
                        stack.pop();
                        break;
                    }
                    else {
                        insert = false;
                        break;
                    }
                }

                if (insert) stack.push(x);
            }
            else {
                stack.push(x);
            }
        }

        List<Integer> list = new ArrayList<>();
        while (stack.size() > 0) {
            list.add(stack.pop());
        }

        int[] ans = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(list.size() - 1 - i);
        }

        return ans;
    }
}