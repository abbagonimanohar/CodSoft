import java.util.Scanner;
public class StudentGradeCalculator {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number of students: ");
        int n=sc.nextInt();
        int[] marks = new int[n];
        int totalmarks = 0;
        for(int i=0;i<n;i++)
        {
            System.out.print("Enter marks of student "+(i+1)+" (out of 100): ");
            marks[i]=sc.nextInt();
            totalmarks += marks[i];
        }
        double avg = (double) totalmarks / n;

        char grade;
        if(avg >=90)
        {
            grade = 'A';
        }
        else if(avg >=80)
        {
            grade = 'B';
        }
        else if(avg >=70)
        {
            grade='C';
        }
        else if(avg >=60)
        {
            grade='D';
        }
        else
        {
            grade='E';
        }
        
        System.out.println("---Student Result---");
        System.out.println("Total Marks:" +totalmarks);
        System.out.println("Average percentage:" +avg);
        System.out.println("Grade :" +grade);

    }
    
}
