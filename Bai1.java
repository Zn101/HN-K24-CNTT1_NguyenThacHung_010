import java.util.*;

public class Bai1 {
    public static <Interger> void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int studentCount = 0;
        double studentGrade = 0.0;
        double maxGrade = 0;
        double gradeAverage = 0;
        double gradeCount = 0.0;
        int studentPass = 0;
        int studentNoPass = 0;

        List<Double> gradeList =  new LinkedList<>();
        System.out.println("Nhap so sinh vien can nhap diem: ");
        studentCount = Integer.parseInt(sc.nextLine());
        if (studentCount <= 0) {
            System.out.println("So luong sinh vien khong hop le");
        } else {
            for (int i = 0; i < studentCount; i++) {
                System.out.println("Nhap diem sinh vien thu " + (i + 1));
                studentGrade = Double.parseDouble(sc.nextLine());
                if (studentGrade <= 0.0) {
                    System.out.println("Diem khong hop le");
                } else {
                    gradeList.add(studentGrade);
                }
            }
        }

        for (Double grade : gradeList) {
            if (grade > maxGrade) {
                maxGrade = grade;
            }
        }
        System.out.println("Diem cao nhat trong danh sach la: " + maxGrade);

        for (int i = 0; i < gradeList.size(); i++) {
            for (int j = 0; j < (gradeList.size() - 1); j++) {
                double grade1 = gradeList.get(i);
                double grade2 = gradeList.get(j);
                if (grade1 < grade2) {
                    double temp = grade1;
                    gradeList.set(i, grade2);
                    gradeList.set(j, temp);
                }
            }
        }
        System.out.println("Danh sach diem tang dan: " + gradeList);

        for (Double grade : gradeList) {
            gradeAverage += grade;
            gradeCount++;
        }
        System.out.println("Diem trung binh: " + gradeAverage/gradeCount);

        for (Double grade: gradeList) {
            if (grade >= 5.0) {
                studentPass++;
            } else {
                studentNoPass++;
            }
        }
        System.out.println("Thong ke: Dau: " + studentPass + ", Rot: " + studentNoPass);
    }
}