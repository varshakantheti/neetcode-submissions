class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> s = new Stack<>();
        boolean valid = false;
        for(int a : asteroids){
            if(s.isEmpty() || s.peek()<0 || (s.peek()>0 && a>0)){
                s.push(a);
            } else {
                valid = true;
                while(!s.isEmpty() && valid==true && s.peek()>0){
                    if(Math.abs(a)>Math.abs(s.peek())){
                        s.pop();
                    } else if(Math.abs(a)<Math.abs(s.peek())){
                        valid = false;
                    } else if(Math.abs(a)==Math.abs(s.peek())){
                        s.pop();
                        valid = false;
                    }
                }
                if(valid==true){
                    s.push(a);
                }
            }
        }
        int[] ret = new int[s.size()];
        for(int i= s.size()-1; i>=0; i--){
            ret[i] = s.pop();
        }
        return ret;
    }
}
// 