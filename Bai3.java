import java.util.Scanner;
import java.util.Stack;

public class Bai3 {
    public static <Interger> void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> string = new Stack<>();

        String string1 = "";
        System.out.println("Nhap vao chuoi: ");
        string1 = sc.nextLine();
        boolean flag = true;
        if(string1.isEmpty()) {
            System.out.println("Chuoi rong");
        } else {
            for (int i = 0; i < string1.length(); i++) {
                string.push(string1.charAt(i));
            }
            for (int i = 0; i < string1.length(); i++) {
                if (string.pop().equals(string1.charAt(i))) {
                    continue;
                } else {
                    flag = false;
                }
            }
            if (flag) {
                System.out.println("Chuoi doi xung");
            } else {
                System.out.println("Chuoi khong doi xuong");
            }
        }
    }
}