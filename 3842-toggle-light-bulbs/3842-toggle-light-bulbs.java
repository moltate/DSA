class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList <Integer> list = new ArrayList <>();
        for(int i : bulbs){
            if(list.contains(i)) list.remove(list.indexOf(i));            
            else list.add(i);
        }
        Collections.sort(list);
        return list;
    }
}