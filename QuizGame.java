import java.util.Scanner;

public class quizGame {
    public static void main(String[] args){
        String[] ques ={"What is the main function of a router?",
                        "Which part of the computer is considered the brain?",
                        "What year was facebook launched?",
                        "Who is known as father of the computer?",
                        "What was the first programming launguage?"};
        String[][] options ={{"1.storing files","2.increpting data","3.directing internet traffic","4.managing passwords"},
                            {"1.cpu","2.monitor","3.harddrive","4.ram"},
                            {"1.2000","2.2004","3.2006","4.2008"},
                            {"1.charles babbage","2.steev jobs","3.bill gates","4.alan turing"},
                            {"1.cobel","2.c","3.fortran","4.c++"}};
        int[] answers={3,1,2,1,3};
        int score=0;
        int guess;
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to the java quiz game");
        for (int i=0;i<ques.length;i++){
            System.out.println(ques[i]);
            for (String option:options[i]){
                System.out.println(option);
            }
            System.out.println("Enter your guess:");
            guess=sc.nextInt();
            if(guess==answers[i]){
                System.out.println("CORRECT!");
                score++;
            }
            else {
                System.out.println("WRONG!");
            }
        }
        System.out.println("your final Score is:"+score);
        sc.close();
    }
}