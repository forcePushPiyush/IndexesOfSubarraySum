
class Ioss {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        int n=arr.length;
        int sum=0,curr=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            while(sum>target){
                sum-=arr[curr];
                curr++;
            }
            if(sum==target){
                ArrayList <Integer> result= new ArrayList <>();
                result.add(curr+1);
                result.add(i+1);
                return result;
            }
        }
        ArrayList<Integer> noResult= new ArrayList <>();
        noResult.add(-1);
        return noResult;
    }
}
