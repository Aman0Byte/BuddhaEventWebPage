//package amanag;
public class imp {
        public static void  removeDub(String str, int index, StringBuilder newString,boolean [] map )
    {
        if (index==str.length()){
            System.out.println(newString);
            return;
        }
        char currentChar = str.charAt(index);
        if (map[currentChar - 'a']==true){
            removeDub(str, index+1, newString, map);
        }
        else {
            map[currentChar-'a']=true;
            newString.append(currentChar);
            removeDub(str, index+1, newString, map);
        }
    }
    public static void main(String[] args) {
        String str = "appnnacollege";
        removeDub(str,0,new StringBuilder(""),new boolean[26]);
    }
}