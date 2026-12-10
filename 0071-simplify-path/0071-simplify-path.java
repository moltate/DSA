class Solution {
    public String simplifyPath(String path) {
       Stack<String>a=new Stack<>();
        String[]s=path.split("/");
        for(int i=0;i<s.length;i++){
            if(s[i].equals("") || s[i].equals(".")){
                continue;
            }
            else if(s[i].equals("..")){
                if(!(a.isEmpty())){
                    a.pop();
                }
            }
            else{
                a.push(s[i]);
            }
        }
        String ans="";
        for(String str:a){
            ans+="/" +str;
        }
        if(ans.equals("")){
            return "/";
        }
        return ans;
    }
}