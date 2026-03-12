package org.example;

import java.util.*;
import java.nio.file.*;
import java.io.IOException;
import java.util.stream.Collectors;
import com.fasterxml.jackson.databind.ObjectMapper;
public class Animeaction {

    private static class Animenation {
        private String name;
        private int lovepoint;
        public Animenation() {}
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getLovepoint() { return lovepoint; }
        public void setLovepoint(int lovepoint) { this.lovepoint = lovepoint; }

         public  Animenation(String a, int b)
         {
             this.setName(a);
             this.setLovepoint(b);
         }
        @Override
        public String toString() {
            return "名称: " + name + ", 好感度: " + lovepoint;
        }
    }

    private static final Path PATH = Paths.get("anime_data.txt");

    List<Animenation> list = new ArrayList<>();

    private void loadFile() {
        if (!Files.exists(PATH)) return;
        try {
            ObjectMapper mapper = new ObjectMapper();
            // 直接把文件内容读成一个 Animenation 的 List
            Animenation[] loadedArray = mapper.readValue(PATH.toFile(), Animenation[].class);
            list = new ArrayList<>(Arrays.asList(loadedArray));
            System.out.println("已加载 " + list.size() + " 条数据");
        } catch (IOException e) {
            System.out.println("加载失败: " + e.getMessage());
        }
    }
    private void saveFile() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            // 这一行直接把整个 List 变成 JSON 格式写进文件！
            mapper.writerWithDefaultPrettyPrinter().writeValue(PATH.toFile(), list);
            System.out.println(">>> 数据已以 JSON 格式保存");
        } catch (IOException e) {
            System.out.println("保存失败: " + e.getMessage());
        }
    }



    public void start() {
        loadFile();
        Scanner input = new Scanner(System.in);

        System.out.println("你喜欢的动漫有什么？你分别为他们打多少分？");
        System.out.println("请输入指令：new，end，remove");

        label:
        while (true) {
            String commend = input.next();
            switch (commend) {
                case "new":
                    System.out.println("动漫名？你打多少分？");
                    try {
                        String name = input.next();
                        int loveponit = input.nextInt();
                        list.add(new Animenation(name, loveponit));
                    } catch (Exception e) {
                        System.out.println("捕获错误：发生了意外。");
                        input.nextLine();
                    } finally {
                        System.out.println("下一个指令");
                    }
                    break;
                case "remove":
                    try {
                        System.out.println("以下是已有动漫");
                        for (Animenation a : list) {
                            System.out.println(a.getName());
                        }
                        System.out.println("输入想删的");
                        String name = input.next();
                        for (int i = 0; i < list.size(); i++) {
                            if (name.equals(list.get(i).name)) {
                                list.remove(i);
                                break;
                            }
                        }
                        System.out.println("已经删除");
                    } catch (Exception e) {
                        System.out.println("捕获错误：发生了意外。");
                    } finally {
                        System.out.println("下一个指令");
                    }
                    break;
                case "end":
                    saveFile(); // 用户输入 end 时，存档
                    break label;
                default:
                    System.out.println("请重新输入指令");
                    continue label;
            }
            System.out.println("已录入");
        }


        list.sort((Comparator.comparingInt((Animenation a) -> a.lovepoint)).reversed());
        list.forEach(System.out::println);

    }
}
