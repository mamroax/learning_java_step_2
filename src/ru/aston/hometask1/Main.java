package ru.aston.hometask1;

public class Main {
    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("Игорь", 29);
        map.put("Павел", 27);
        map.put("Олег", 39);
        map.put("Сергей", 35);
        map.put("Николай", 31);

        System.out.println("Игорь -> " + map.get("Игорь"));
        System.out.println("Павел -> " + map.get("Павел"));
        System.out.println("Олег -> " + map.get("Олег"));
        System.out.println("Сергей -> " + map.get("Сергей"));
        System.out.println("Николай -> " + map.get("Николай"));


        map.put("Павел", 28);
        System.out.println("Значение по ключу: Павел обновлено -> " + map.get("Павел")); // 22

        map.remove("Игорь");
        System.out.println("После удаления Игоря -> " + map.get("Игорь"));

        System.out.println("Размер = " + map.size());
    }
}
