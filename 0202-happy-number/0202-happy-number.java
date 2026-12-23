class Solution {
    public int sum(int n){
        int s=0;
        int temp=n;
        while(temp>0){
            int rem=temp%10;
            s=s+(rem*rem);
            temp=temp/10;
        }
        return s;
    }
    public boolean isHappy(int n) {
        if(n==1){
            return true;
        }
        HashSet<Integer> set=new HashSet<>();
        while(true){
            int num=sum(n);
            n=num;
            if(n==1){
                return true;
            }else if(set.contains(n)){
                return false;
            }
            set.add(n);
        }
    }
}