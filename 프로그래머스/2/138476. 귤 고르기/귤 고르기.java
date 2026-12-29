import java.util.*;
import java.io.*;

class Solution {
    public int solution(int k, int[] tangerine) {
        int answer = 0;

        Map<Integer, Integer> map = new HashMap<>();
        
        for(int i=0; i<tangerine.length; i++){//갯수 세기
            map.put(tangerine[i], map.getOrDefault(tangerine[i],0)+1);
        }
        
        List<Integer> sizeCounts = new ArrayList<>(map.values());
        sizeCounts.sort(Comparator.reverseOrder());
                
        for(int count : sizeCounts){
            k-=count;
            answer++;
            if(k<=0) break;
        }
        
        return answer;
    }
}


//map?으로 크기별 갯수 저장. 
//크기가 큰것부터 정렬후 k에서 빼기