import java.util.Scanner;
class StudentGradeCalculator{
    public static void main(String[] args) {
        Scanner student = new Scanner(System.in);
        System.out.print("Enter Student Marks: ");
        int maths = student.nextInt(),english = student.nextInt(),science = student.nextInt(),physics = student.nextInt(),chemistry = student.nextInt();
        int total = maths+english+science+physics+chemistry;
        System.out.println("Total Marks obtained: "+total);
        System.out.println(("Percentage: "+(total*100)/500));
        if(total >= 400){
            System.out.println(" Grade: A ");
        }else if(total >= 350){
            System.out.println("Grade: B ");
        }else if(total >= 250){
            System.out.println("Grade: C ");
        }else{
            System.out.println("Fail");
        }
        student.close();
    }
}

