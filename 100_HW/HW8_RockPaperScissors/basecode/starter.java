/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import java.util.Scanner;
class starter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Would you like to play the computer? (yes/no/done)");
        String userChoice;
        String playChoice;
        String robotChoice;
        String player1;
        String player2;
        int times;
        int p1Win = 0;
        int p2Win = 0;
        int ties = 0;;
        int result;
        userChoice = sc.nextLine();
        
            while (userChoice.equals("yes")) {
                System.out.println("--------------------------------------------------------------");
                System.out.println("Please enter rock/paper/scissors:");
                playChoice = sc.nextLine(); 
                robotChoice = getObject();
                if (compare(playChoice, robotChoice) == 1) {
                    System.out.println("You won!");
                }
                else if (compare(playChoice, robotChoice) == 2) {
                    System.out.println("You lost!");
                }
                else if (compare(playChoice, robotChoice) == 0) {
                    System.out.println("You tied!");
                }
                System.out.println("Would you like to play the computer? (yes/no/done)");
                userChoice = sc.nextLine();
            }
            
            while (userChoice.equals("no")) {
                System.out.println("How many times would you like the computer to play itself?"); 
                times = sc.nextInt();
                sc.nextLine();
                while (times != 0) {
                    player1 = getObject();
                    player2 = getObject();
                    result = compare(player1, player2);
                        if (result == 1) {
                            p1Win++;
                        }
                        else if (result == 2) {
                            p2Win++;
                        }
                        else if (result == 0) {
                            ties++;
                        }
                    times--;
                }
                System.out.println("Player 1 wins: "+p1Win);
                System.out.println("Player 2 wins: "+p2Win);
                System.out.println("Ties: "+ties);
                System.out.println("Would you like to play the computer? (yes/no/done)");
                userChoice = sc.nextLine();
            }
            
            while (userChoice.equals("done")) {
                System.out.println("Sorry to see you go! Come again soon!");
                break;
            }
            
            while ((!userChoice.equals("yes")) && (!userChoice.equals("no")) && (!userChoice.equals("done"))) {
                System.out.println("--------------------------------------------------------------");
                System.out.println("You typed an invalid input!");
                System.out.println("Would you  like to play the computer? (yes/no/done)");
                userChoice = sc.nextLine();
            }
    }
    
    public static String getObject() {
        int num = (int)(Math.random()*3+1);
        if (num == 1) {
            return "rock";
        }
        else if (num == 2) {
            return "paper";
        }
        else if (num == 3) {
            return "scissors";
        }
        else {
            return "no";
        }
    }
    
    public static int compare(String p1, String p2) {
        int result;
        if (p1.equals(p2)) {
            result = 0;
        }
        else if ((p1.equals("rock") && p2.equals("scissors")) || (p1.equals("paper") && p2.equals("rock")) || (p1.equals("scissors") && p2.equals("paper"))) {
            result = 1;
        }
        else {
            result = 2;
        }
        return result;
    }
    
}    