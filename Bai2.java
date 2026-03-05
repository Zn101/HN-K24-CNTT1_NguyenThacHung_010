import com.sun.jdi.Value;

import java.util.*;

public class Bai2 {
    public static <Interger> void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Character, Integer> keyMap = new HashMap<>();
        int charCount = 1;
        char frequentChar = 0;

        String string = "";
        System.out.println("Nhap vao chuoi: ");
        string = sc.nextLine();

        for (int i = 0; i < string.length(); i++) {
            int count = 1;
            if (keyMap.containsKey(string.toLowerCase().charAt(i))) {
                count++;
                keyMap.replace(string.charAt(i), count);
                if (count > charCount) {
                    charCount = count;
                    frequentChar = string.charAt(i);
                };
            } else {
                keyMap.put(string.toLowerCase().charAt(i), count);
            }
        }
        System.out.println(keyMap);
        System.out.println("Chu xuat hien nhieu nhat: " + frequentChar + " Xuat hien: " + charCount + " Lan");
    }
}