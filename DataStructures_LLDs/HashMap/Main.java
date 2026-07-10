class Main{
    public static void main(String[] args){
        HashMap<String, Integer> map = new HashMap<>();

        map.put("orange", 1);
        map.put("apple", 3);
        map.put("pineApple", 2);
        map.put("grapes", 100);

        System.out.println(map.size());

        map.remove("apple");

        System.out.println(map.size());

        System.out.println(map.get("orange"));

        System.out.println(map.containsKey("orange"));
    }
}