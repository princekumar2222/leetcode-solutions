// 8 ms | 46.5 MB
class Solution {
    public int secondHighest(String s) {
        String update="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                update=update+ch;

            }
        }
        int max=-1;
        int smax=-1;
    
        for(int i=0;i<update.length();i++){
            int arr=update.charAt(i)-'0';
            if(arr>max){
                smax=max;
                max=arr;

            }
            else if(arr<max&& arr>smax ){
                smax=arr;
            }

        }
        return smax;
        
    }
}