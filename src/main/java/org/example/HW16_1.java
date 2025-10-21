package org.example;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class HW16_1 {
    public static void main(String[] args) {
        List<String> colors = new ArrayList<>(List.of("White", "Tan", "Yellow", "Orange", "Red", "Pink", "Purple", "Blue"));

        System.out.println(colors);
        System.out.println(colors.get(2));

        List<String> colorsWithOutLs = new ArrayList<>();

        for(int i = 0; i < colors.size(); i++){
            String str = colors.get(i);
            if(!str.toLowerCase().contains("l")){
                colorsWithOutLs.add(str);
            }
        }
        System.out.println(colorsWithOutLs);

//        colors.removeIf(color -> color.toLowerCase().contains("l"));
//        System.out.println(colors);


//        Iterator<String> it = colors.iterator();
//        while (it.hasNext()) {
//            if (it.next().toLowerCase().contains("l")) {
//                it.remove();
//            }
//        }
//        System.out.println(colors);


    }
}
