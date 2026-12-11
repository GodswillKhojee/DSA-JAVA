// Last updated: 12/12/2026, 03:37:13
class Solution {
    public String kthLargestNumber(String[] nums, int k) {
        PriorityQueue<String> pq = new PriorityQueue<>((a,b) -> {
            if(a.length() != b.length()) return b.length() - a.length();
            return b.compareTo(a);
        });
        for(String ele:nums)pq.add(ele);
        for(int i = 0; i < k-1;i++) System.out.print(pq.poll()+" ");
        return pq.poll();
    }
}