// 948. Bag of Tokens
//PATTERN : USING TWO POINTERS
//APPROACH : sort the tokens in ascending order then use the minimum token to get score and to get power invest score  on maximum token 
// if both are not possible then exit it .
// through this preocesss keep upadint score and max_score

class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        int left=0;
        int right=tokens.length-1;
        Arrays.sort(tokens);
        int max_score=0;
        int score=0;
        while(right>=left){
            if(power>=tokens[left]){
                power-=tokens[left];
                score++;
                max_score=Math.max(max_score,score);
                left++;
            }
            else if(score>=1 ){
                power+=(tokens[right]);
                right--;
                score--;
            }
            else{
                break;
            }

        }
        return max_score;



        
    }
}