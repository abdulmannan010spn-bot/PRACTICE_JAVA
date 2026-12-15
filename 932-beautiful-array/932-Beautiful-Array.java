class Solution {
    public int[] beautifulArray(int n) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);

        while(list.size()<n){
            ArrayList<Integer> temp = new ArrayList<>();

            for(int i = 0; i < list.size(); i++){
                int x = list.get(i);

                if(2*x-1<=n){
                    temp.add(2*x-1);
                }
            }

            for(int i = 0; i < list.size(); i++){
                int x = list.get(i);

                if(2*x<=n){
                    temp.add(2*x);
                }
            }

            list = temp;

        }

        int[] ans = new int[n];

        for(int i = 0; i < n; i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}