/*
 * Class: CMSC203
 * Instructor: Gary Thai
 * Description: (Give a brief description for each Class)
 * Due: 09/18/2025
 * Platform/compiler: IntelliJ IDEA
 * I pledge that I have completed the programming assignment
* independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
*Print your Name here: David Sandoval
*/

import java.util.Scanner;
import java.util.Random;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.File;

public class ESPGame {
    public static void main (String [] args) throws IOException {
          final int Total_rounds = 3;
          final String Output_file =  "EspGameResults.txt";
          Scanner scanner = new Scanner(System.in);
          Random random = new Random();

          System.out.println("CMSC203 Assignment1: Test your ESP skills!");
          System.out.println("Welcome to ESP - extrasensory perception!");

          boolean retry = true; // start of my code

          while (retry) { // the while loop that asks user about the menu, game, and retry
              System.out.println("Would you please choose one of the 4 options from the menu:\n");
              System.out.println("1. Read and display on the screen first 16 names of colors from a file colors.txt, so the player can select one of them names of colors.");
              System.out.println("2. Read and display on the screen first 10 names of colors from a file colors.txt, so the player can select one of them names of colors.");
              System.out.println("3. read and display on the screen first 5 names of colors from a file colors.txt, so the player can select one of them names of colors");
              System.out.println("4. Exit form a program\n");
              System.out.print("Enter the option: ");

              int option = scanner.nextInt();
              scanner.nextLine();

              if(option == 4) {
                  break; // option 4 is an immediate termination of code
              }
              System.out.print("Enter the filename: ");
              String string = scanner.nextLine();
              File file = new File(string);
              Scanner scanner1 = new Scanner (file);

              int colors = 0;
              if (option ==1) colors = 16; // defines what needs to be displayed when user choses options
              else if (option ==2) colors = 10;
              else if (option ==3) colors = 5;
              else {
                  System.out.println("Invalid option. Try again.");
                  continue;
              }

              System.out.println(" There are " + colors + " colors from a file: "); //pulls the color from colors.txt
              int count = 0;
              String color1 = "", color2 = "", color3= "", color4="", color5="";
              String color6 = "", color7 = "", color8 = "", color9 = "", color10= "";
              String color11 = "", color12 ="", color13="", color14="", color15="", color16="";

              while (scanner1.hasNextLine() && count < colors) {
                  String color = scanner1.nextLine().trim();
                  count++;
                  System.out.println(count + " " + color);

                  switch (count) { // produces all the random number to be genorated
                      case 1: color1 = color; break;
                      case 2: color2 = color; break;
                      case 3: color3 = color; break;
                      case 4: color4 = color; break;
                      case 5: color5 = color; break;
                      case 6: color6 = color; break;
                      case 7: color7 = color; break;
                      case 8: color8 = color; break;
                      case 9: color9 = color; break;
                      case 10: color10 = color; break;
                      case 11: color11 = color; break;
                      case 12: color12 = color; break;
                      case 13: color13 = color; break;
                      case 14: color14 = color; break;
                      case 15: color15 = color; break;
                      case 16: color16 = color; break;
                  }
              }
              scanner1.close();

            int correct = 0;
            for (int round =1; round <= Total_rounds; round++){ //being of round 1,2,3
                System.out.println("\nRound " + round);
                System.out.println("I am thinking of a color.");
                System.out.println("Is it one of list of colors above?");
                System.out.print("Enter your guess: ");
                String guess = scanner.nextLine().trim();

                int randomNumber = random.nextInt(colors) + 1; // random color genorator
                String colorSelected = switch (randomNumber) {
                    case 1 -> color1;
                    case 2 -> color2;
                    case 3 -> color3;
                    case 4 -> color4;
                    case 5 -> color5;
                    case 6 -> color6;
                    case 7 -> color7;
                    case 8 -> color8;
                    case 9 -> color9;
                    case 10 -> color10;
                    case 11 -> color11;
                    case 12 -> color12;
                    case 13 -> color13;
                    case 14 -> color14;
                    case 15 -> color15;
                    case 16 -> color16;
                    default -> "";
                };

                System.out.println("I was thinking of " + colorSelected + ".");

                    if (guess.equalsIgnoreCase(colorSelected)) { // this is when user guesses correct it ignores failed messgae
                        correct++;

                }
            }
              System.out.println("\nGame Over");
              System.out.println("You guessed " + correct + " out of " + Total_rounds + " colors correctly. ");

              System.out.print("\nEnter your name: ");
              String name = scanner.nextLine();
              System.out.print("Describe yourself: ");
              String describe = scanner.nextLine();
              System.out.print("Due Date (MM/DD/YY): ");
              String date = scanner.nextLine();


              System.out.println("\nUsername: " + name); //displaying the users name, description, and due date
              System.out.println("User Description: " + describe);
              System.out.println("Due Date: " + date);

              PrintWriter output = new PrintWriter(new FileWriter(Output_file, true));
              output.println("Game over");
              output.println("You guessed " + correct + " out of " + Total_rounds + " colors correctly." );
              output.println("Due Date: " + date);
              output.println("Username: " + name);
              output.println("");

              output.close();

              System.out.println("\nWould you like to continue a Game? Type Yes/No ");
              String again = scanner.nextLine().trim();
              if (!again.equalsIgnoreCase("Yes")) {
                  retry = false;
              }
          }

          scanner.close();






    }

}
