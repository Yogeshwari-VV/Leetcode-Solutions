class Solution {
    public String interpret(String command) {
        StringBuilder res = new StringBuilder();
        for(int i=0;i<command.length();i++){
            //check for ()
            if(command.charAt(i) == '(' && command.charAt(i+1) == ')'){
                res.append("o");
                i += 1;
            //check for (al)
            }else if(command.charAt(i) == '(' &&
                    command.charAt(i+1) == 'a' &&
                    command.charAt(i+2) == 'l' &&
                    command.charAt(i+3) == ')'){
                res.append("al");
                i += 3;     
            }else{
                res.append(command.charAt(i));
            }
        }
        return new String(res); // res.toString()
    }
}