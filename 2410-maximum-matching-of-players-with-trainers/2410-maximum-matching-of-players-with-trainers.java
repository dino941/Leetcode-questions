class Solution {
    public int matchPlayersAndTrainers(int[] pl, int[] tr) {
        Arrays.sort(pl);
        Arrays.sort(tr);
        int i=0,j=0;
        while(i<pl.length && j<tr.length){
            if(pl[i]<=tr[j]){
                i++;
            }
            j++;
        }
        return i;

    }
}