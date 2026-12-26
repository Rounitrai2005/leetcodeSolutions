class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < bulbs.size(); i++) {
            if (!set.contains(bulbs.get(i))) {
                set.add(bulbs.get(i));
            } else {
                set.remove(bulbs.get(i));
            }
        }
        List<Integer> list = new ArrayList<>(set);
        Collections.sort(list);
        return list;
    }
}