class Solution {
    public int romanToInt(String s) {
        int[] value=new int [256];
        int result=0;
        value['I']=1;
        value['V']=5;
        value['X']=10;
        value['L']=50;
        value['C']=100;
        value['M']=1000;
        value['D']=500;
        for(int i=0;i<s.length();i++){
            int current=value[s.charAt(i)];
            if(i+1 < s.length()){
                int next=value[s.charAt(i+1)];
                if(current<next){
                    result -=current;
                }
                else{
                    result+=current;
                }}
            else{
                result+=current;
            }
            


        }
        return result;

        
    }
}