import java.io.*;
import java.util.*;

class Solution {
    public int[] solution(int n, String[] words) {
        int count = 0;
        boolean flag = true;
        char ch = ' ';
        Map<String, Integer> map = new HashMap<>();
        
        for(String word : words){
            boolean wrong = false; //틀린 사람 판별
            count += 1;
            if(count==1){
                ch = word.charAt(word.length()-1);    
            }else{
                if(ch!=word.charAt(0)) wrong = true; //틀리면 worng = true
            }
            ch = word.charAt(word.length()-1);
            
            map.put(word, map.getOrDefault(word, 0)+1);
            if(map.get(word)==2 || wrong) {
                flag = false;
                break;
            }
        }
        System.out.println(count);
        
        int[] answer = new int[2];
        
        if(flag){//탈락자 X
            answer = new int[]{0,0};
        }else{
            int who = 0;
            if(count%n==0) who = n; //마지막 사람이면 
            else who = count%n;
            
            int num = 0;
            if(count%n > 0) num = count/n+1;
            else num = count/n;
            answer = new int[]{who,num};
        }
        return answer;
    }
}

 // 차례대로 map에 넣고 get 해서 2가 된다면 탈락. count/n +1