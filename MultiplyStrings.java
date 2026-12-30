class Solution {
    public String multiply(String num1, String num2) {
        if(num1.equals("0") || num2.equals("0")){
            return "0";
        }
        int m = num1.length();
        int n = num2.length();
        int[] res = new int[m+n];
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){

                int digit1 = num1.charAt(i)-'0';
                int digit2 = num2.charAt(j)-'0';

                int mul = digit1 * digit2;
                int sum = mul + res[i+j+1]; //existing value 

                int digit = sum % 10;
                int carry = sum / 10;
                //Store digit and carry
                res[i + j + 1] = digit;
                res[i+j] += carry;
            }
        }
        int index = 0;
        while(index < res.length && res[index] == 0){
            index++;
        }

        StringBuilder sb = new StringBuilder();
        while(index < res.length){
            sb.append(res[index]);
            index++;
        }
        return sb.toString();
    }
}