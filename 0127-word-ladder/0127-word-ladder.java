class Pair{
    String first;
    int second;
    Pair(String f,int s)
    {
        this.first=f;
        this.second = s;
    }
}
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<Pair> q=new LinkedList<Pair>();
        Set<String> hs=new HashSet<>(wordList);
        q.add(new Pair(beginWord,1));
       
        hs.remove(beginWord);
        
        while(!q.isEmpty())
        {
            String word=q.peek().first;
            int steps=q.peek().second;
            q.remove();
            if(word.equals(endWord)==true)
            return steps;

            for(int i=0;i<word.length();i++)
            {
               
                for(char ch='a';ch<='z';ch++)
                {
                   char repCharArr[]=word.toCharArray();
                    repCharArr[i]=ch;
                String repWord=new String(repCharArr);
                if(hs.contains(repWord)==true){
                hs.remove(repWord);
                q.add(new Pair(repWord,steps+1));
                }
            }
        }
    }
    return 0;
}
}