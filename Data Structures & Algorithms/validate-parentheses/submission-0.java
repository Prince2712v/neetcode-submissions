class Solution {
    static boolean chak(char a , char b){
        if(a =='(' && b == ')') return true;
       if(a =='[' && b == ']') return true;   
       if(a =='{' && b == '}') return true;

     return false ;
    }
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        
        int n = s.length();
        if(n ==0) return false;
        if(n%2 != 0) return false ;
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(ch =='(' || ch =='[' || ch =='{') st.push(ch);
            else if(st.isEmpty()) return false;
            else{
                char top = st.peek();
                 if( chak(top , ch)) st.pop();

                 else return false ;

            } 
        }
       return (st.size() == 0); 
    }
}