import java.util.Scanner;

public class Phase1 {
    public static String calculate(String name, Integer subject1, Integer subject2, Integer subject3 ) {
        Integer total = subject1 + subject2 + subject3;
        Integer average = total/3;
        String grade;
        if(total >= 250){
            grade = "A";
        } else if (total >= 150 && total < 250){
            grade  = "B";
        } else {
            grade = "C";
        }
        return String.valueOf(name) + " got a total of " + String.valueOf(total) + " marks and secured a grade " + grade + ". The average score across three subjects is " + String.valueOf(average); 

    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter name:");
        String name = scanner.nextLine();

        System.out.println("Enter Subject 1 marks:");

        Integer subject_1 = scanner.nextInt();

        System.out.println("Enter Subject 2 marks:");

        Integer subject_2 = scanner.nextInt();

        System.out.println("Enter Subject 3 marks:");

        Integer subject_3 = scanner.nextInt();


        String result = calculate(name, subject_1, subject_2, subject_3);

        System.out.println(result);

        scanner.close();

    }


}
