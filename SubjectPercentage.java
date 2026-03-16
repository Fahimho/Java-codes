import java.util.Scanner;

public class SubjectPercentage {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter the mark you get in Physics : ");
        int physics = s.nextInt();

        System.out.print("Enter the mark you get in Chemistry : ");
        int chemistry = s.nextInt();

        System.out.print("Enter the mark you get in Math : ");
        int math = s.nextInt();

        System.out.print("Enter the mark you get in Biology : ");
        int biology = s.nextInt();

        System.out.print("Enter the mark you get in ICT : ");
        int ict = s.nextInt();

        if (physics < 0 || physics > 100 ||
            chemistry < 0 || chemistry > 100 ||
            math < 0 || math > 100 ||
            biology < 0 || biology > 100 ||
            ict < 0 || ict > 100) {

            System.out.println("Invalid Input Marks. Marks must be between (0 to 100)");

        } else {

            float sum = physics + chemistry + math + biology + ict;
            float percentage = sum / 5;

            System.out.println("Your Marks in Percentage is : " + percentage + "%");
        }
    }
}
