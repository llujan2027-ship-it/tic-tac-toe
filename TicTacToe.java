/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tictactoe;

/**
 *
 * @author llujan2027
 */
import java.util.Random;
import java.util.Scanner;
public class TicTacToe {

    public static void main(String[] args) {
        //Variable that lets the game run
        Boolean gameRun = true;
        
        //Variables telling the program which space is in which box
        String A1 = " ", A2 = " ", A3 = " ",
               B1 = " ", B2 = " ", B3 = " ",
               C1 = " ", C2 = " ", C3 = " ";
        
        Scanner scan = new Scanner(System.in);
        
        System.out.println("""
                           Welcome to Tic Tac Toe!
                           
                           Please make your first move by typing out
                           the row and column like this:
                           'A3'
                           """);
        
        //How I will call the method every single time
        printBoard(A1, A2, A3, B1, B2, B3, C1, C2, C3);
        
        //Loop that makes the game run
        while(gameRun == true){
            
            //_______________________PLAYER'S TURN__________________________
            //Start of turn
            System.out.println("\nYour move.\n");
            
            //Stores the letter and number for the player's move
            String playerMove;
            
            //Double check that the input is valid w/ switch statements
            Boolean playerMoveAgain = false;
            do{
                //Scan for user input and set letter to uppercase
                String move = scan.nextLine();
                move = move.toUpperCase();
                playerMove = move.toUpperCase();
                
                //Lets the player go again in case of an error
                playerMoveAgain = false;
                
                //Checks the length of move
                if(move.length() == 2){
                    
                    //separate row and column
                    char row = (move.charAt(0));
                    //System.out.println(row);
                    char column = (move.charAt(1));
                    
                    //print out row and column
                    switch(row){
                        case 'A' -> System.out.print("Row A, ");
                        case 'B' -> System.out.print("Row B, ");
                        case 'C' -> System.out.print("Row C, ");
                        default -> {
                            System.out.println("Invalid row. Please try again.\n");
                            playerMoveAgain = true;
                        }
                    }
                    switch(column){
                        case '1' -> System.out.println("column 1.\n");
                        case '2' -> System.out.println("column 2.\n");
                        case '3' -> System.out.println("column 3.\n");
                        default -> {
                            System.out.println("Invalid column. Please try again.\n");
                            playerMoveAgain = true;
                        }
                    }
                }else{
                    //If an input isn't the right length, player goes again.
                    System.out.println("Invalid input. Please try again.");
                    playerMoveAgain = true;
                }
            
            //Set corresponding variable to "X" w/ similar switch
            switch(playerMove){
                case "A1" -> {
                    //Check that the space is not already filled w/ switch
                    if(" ".equals(A1)){
                        A1 = "X";
                    }else{
                        System.out.println("Space already filled. Please try again.");
                        //If the space is taken, player goes again
                        playerMoveAgain = true;
                    }
                }
                case "A2" -> {
                    //etc.
                    if(" ".equals(A2)){
                        A2 = "X";
                    }else{
                        System.out.println("Space already filled. Please try again.");
                        playerMoveAgain = true;
                    }
                }
                case "A3" -> {
                    if(" ".equals(A3)){
                        A3 = "X";
                    }else{
                        System.out.println("Space already filled. Please try again.");
                        playerMoveAgain = true;
                    }
                }
                case "B1" -> {
                    if(" ".equals(B1)){
                        B1 = "X";
                    }else{
                        System.out.println("Space already filled. Please try again.");
                        playerMoveAgain = true;
                    }
                }
                case "B2" -> {
                    if(" ".equals(B2)){
                        B2 = "X";
                    }else{
                        System.out.println("Space already filled. Please try again.");
                        playerMoveAgain = true;
                    }
                }
                case "B3" -> {
                    if(" ".equals(B3)){
                        B3 = "X";
                    }else{
                        System.out.println("Space already filled. Please try again.");
                        playerMoveAgain = true;
                    }
                }
                case "C1" -> {
                    if(" ".equals(C1)){
                        C1 = "X";
                    }else{
                        System.out.println("Space already filled. Please try again.");
                        playerMoveAgain = true;
                    }
                }
                case "C2" -> {
                    if(" ".equals(C2)){
                        C2 = "X";
                    }else{
                        System.out.println("Space already filled. Please try again.");
                        playerMoveAgain = true;
                    }
                }
                case "C3" -> {
                    if(" ".equals(C3)){
                        C3 = "X";
                    }else{
                        System.out.println("Space already filled. Please try again.");
                        playerMoveAgain = true;
                    }
                }
            }
            
            }while(playerMoveAgain == true);
            
            //end of turn
            printBoard(A1, A2, A3, B1, B2, B3, C1, C2, C3);
            //______________________________________________________________
            
            //Check if player has won
            gameRun = winCheck(A1, A2, A3, B1, B2, B3, C1, C2, C3);
            //System.out.println(gameRun);
            
            //Will stop the program if the game finishes on the player's turn
            if(gameRun == true){
                //______________________COMPUTER'S TURN_________________________
                //Start of turn
                System.out.println("\nComputer's move.\n");
                String computerMove;
                
                //Lets the computer move again in case of an error
                Boolean computerMoveAgain = false;
                //Lets the computer show the space filled
                //Only false if space is already filled
                Boolean displayComputerMove = true;
                
                do{
                    //Computer picks a square
                    computerMoveAgain = false;
                    displayComputerMove = true;
                    //Randomly generate a square
                    Random generator = new Random();
                    //Generate & set a letter
                    int myInteger = generator.nextInt(3);
                    String letters = "ABC";
                    char myLetter = letters.charAt(myInteger);
                    //Generate & set a number
                    myInteger = (generator.nextInt(3)+1);
                    String myNumber = Integer.toString(myInteger);
                    
                    //Set computerMove to selected letter and number
                    computerMove = (myLetter + myNumber);
                    
                    //Separate row and column
                    char row = (myLetter);
                    char column = (computerMove.charAt(1));
                    

                    //Set corresponding variiable to "O" if the space is not filled
                    switch(computerMove){
                        case "A1" -> {
                            //Check if square is already taken w/ almost same switch as playerMove
                            if(" ".equals(A1)){
                                A1 = "O";
                            }else{
                                //If the move is invalid, go again and don't print results
                                computerMoveAgain = true;
                                displayComputerMove = false;
                            }
                        }
                        case "A2" -> {
                            //etc.
                            if(" ".equals(A2)){
                                A2 = "O";
                            }else{
                                computerMoveAgain = true;
                                displayComputerMove = false;
                            }
                        }
                        case "A3" -> {
                            if(" ".equals(A3)){
                                A3 = "O";
                            }else{
                                computerMoveAgain = true;
                                displayComputerMove = false;
                            }
                        }
                        case "B1" -> {
                            if(" ".equals(B1)){
                                B1 = "O";
                            }else{
                                computerMoveAgain = true;
                                displayComputerMove = false;
                            }
                        }
                        case "B2" -> {
                            if(" ".equals(B2)){
                                B2 = "O";
                            }else{
                                computerMoveAgain = true;
                                displayComputerMove = false;
                            }
                        }
                        case "B3" -> {
                            if(" ".equals(B3)){
                                B3 = "O";
                            }else{
                                computerMoveAgain = true;
                                displayComputerMove = false;
                            }
                        }
                        case "C1" -> {
                            if(" ".equals(C1)){
                                C1 = "O";
                            }else{
                                computerMoveAgain = true;
                                displayComputerMove = false;
                            }
                        }
                        case "C2" -> {
                            if(" ".equals(C2)){
                                C2 = "O";
                            }else{
                                computerMoveAgain = true;
                                displayComputerMove = false;
                            }
                        }
                        case "C3" -> {
                            if(" ".equals(C3)){
                                C3 = "O";
                            }else{
                                computerMoveAgain = true;
                                displayComputerMove = false;
                            }
                        }
                    }
                    
                    //Print out row and column if the move is valid
                    if(displayComputerMove == true){
                        System.out.println(computerMove);
                        switch(row){
                            case 'A' -> System.out.print("Row A, ");
                            case 'B' -> System.out.print("Row B, ");
                            case 'C' -> System.out.print("Row C, ");
                            default -> computerMoveAgain = true;
                        }
                        switch(column){
                            case '1' -> System.out.println("column 1.\n");
                            case '2' -> System.out.println("column 2.\n");
                            case '3' -> System.out.println("column 3.\n");
                            default -> computerMoveAgain = true;
                        }
                    }
                    
                }while(computerMoveAgain==true);
                
                //end of turn
                printBoard(A1, A2, A3, B1, B2, B3, C1, C2, C3);
                //______________________________________________________________

                //Check if computer has won
                gameRun = winCheck(A1, A2, A3, B1, B2, B3, C1, C2, C3);
                //System.out.println(gameRun);
            }
        }
        
    }
    
    //Method to print out the board
    public static void printBoard(String A1, String A2, String A3,
                                  String B1, String B2, String B3,
                                  String C1, String C2, String C3){
        
        //The blueprint for the TTT board itself that will be used ALL the time
        System.out.println("  1   2   3 ");
        System.out.println("A "+A1+" | "+A2+" | "+A3+" ");
        System.out.println(" ---+---+---");
        System.out.println("B "+B1+" | "+B2+" | "+B3+" ");
        System.out.println(" ---+---+---");
        System.out.println("C "+C1+" | "+C2+" | "+C3+" ");
    }
    
    //Checks to see if a player has won
    public static Boolean winCheck(String A1, String A2, String A3,
                            String B1, String B2, String B3,
                            String C1, String C2, String C3){
        //Default to true
        Boolean myBoolean = true;
        
        /*Use a for loop and switch case to check every one of the eight
        tic tac toe scenarios and save the first space. If one scenario is a
        win, then check the space. If it's an "X", Player wins. If it's an "O",
        Computer wins.*/
        for(int i = 1; i <= 8; i++){
            switch(i){
                case 1 -> {
                    if((!" ".equals(A1))&&(!" ".equals(A2))&&(!" ".equals(A3))){
                        if(A1.equals(A2)&&(A1.equals(A3))&&(A2.equals(A3))){
                            switch(A1){
                                case "X" -> {
                                    System.out.println("Congrats! You win!");
                                    myBoolean = false;
                                }
                                case "O" -> {
                                    System.out.println("You lose! Better luck next time!");
                                    myBoolean = false;
                                }
                            }
                        }
                    }
                }
                case 2 -> {
                    if((!" ".equals(B1))&&(!" ".equals(B2))&&(!" ".equals(B3))){
                        if(B1.equals(B2)&&(B1.equals(B3))&&(B2.equals(B3))){
                            switch(B1){
                                case "X" -> {
                                    System.out.println("Congrats! You win!");
                                    myBoolean = false;
                                }
                                case "O" -> {
                                    System.out.println("You lose! Better luck next time!");
                                    myBoolean = false;
                                }
                            }
                        }
                    }
                }
                case 3 -> {
                    if((!" ".equals(C1))&&(!" ".equals(C2))&&(!" ".equals(C3))){
                        if(C1.equals(C2)&&(C1.equals(C3))&&(C2.equals(C3))){
                            switch(C1){
                                case "X" -> {
                                    System.out.println("Congrats! You win!");
                                    myBoolean = false;
                                }
                                case "O" -> {
                                    System.out.println("You lose! Better luck next time!");
                                    myBoolean = false;
                                }
                            }
                        }
                    }
                }
                case 4 -> {
                    if((!" ".equals(A1))&&(!" ".equals(B1))&&(!" ".equals(C1))){
                        if(A1.equals(B1)&&(A1.equals(C1))&&(B1.equals(C1))){
                            switch(A1){
                                case "X" -> {
                                    System.out.println("Congrats! You win!");
                                    myBoolean = false;
                                }
                                case "O" -> {
                                    System.out.println("You lose! Better luck next time!");
                                    myBoolean = false;
                                }
                            }
                        }
                    }
                }
                case 5 -> {
                    if((!" ".equals(A2))&&(!" ".equals(B2))&&(!" ".equals(C2))){
                        if(A2.equals(B2)&&(A2.equals(C2))&&(B2.equals(C2))){
                            switch(A2){
                                case "X" -> {
                                    System.out.println("Congrats! You win!");
                                    myBoolean = false;
                                }
                                case "O" -> {
                                    System.out.println("You lose! Better luck next time!");
                                    myBoolean = false;
                                }
                            }
                        }
                    }
                }
                case 6 -> {
                    if((!" ".equals(A3))&&(!" ".equals(B3))&&(!" ".equals(C3))){
                        if(A3.equals(B3)&&(A3.equals(C3))&&(B3.equals(C3))){
                            switch(A3){
                                case "X" -> {
                                    System.out.println("Congrats! You win!");
                                    myBoolean = false;
                                }
                                case "O" -> {
                                    System.out.println("You lose! Better luck next time!");
                                    myBoolean = false;
                                }
                            }
                        }
                    }
                }
                case 7 -> {
                    if((!" ".equals(A1))&&(!" ".equals(B2))&&(!" ".equals(C3))){
                        if(A1.equals(B2)&&(A1.equals(C3))&&(B2.equals(C3))){
                            switch(A1){
                                case "X" -> {
                                    System.out.println("Congrats! You win!");
                                    myBoolean = false;
                                }
                                case "O" -> {
                                    System.out.println("You lose! Better luck next time!");
                                    myBoolean = false;
                                }
                            }
                        }
                    }
                }
                case 8 -> {
                    if((!" ".equals(A3))&&(!" ".equals(B2))&&(!" ".equals(C1))){
                        if(A3.equals(B2)&&(A3.equals(C1))&&(B2.equals(C1))){
                            switch(A3){
                                case "X" -> {
                                    System.out.println("Congrats! You win!");
                                    myBoolean = false;
                                }
                                case "O" -> {
                                    System.out.println("You lose! Better luck next time!");
                                    myBoolean = false;
                                }
                            }
                        }
                    }
                }
            }
        }
        
        //If no win conditions have been met, checks to see if the board has been filled.
        //If no space is empty and nobody has won, tie game and end game.
        if(myBoolean == true){
            if((!" ".equals(A1))&&(!" ".equals(B1))&&(!" ".equals(C1))){
                if((!" ".equals(A2))&&(!" ".equals(B2))&&(!" ".equals(C2))){
                    if((!" ".equals(A3))&&(!" ".equals(B3))&&(!" ".equals(C3))){
                        System.out.println("Tie game!");
                        myBoolean = false;
                    }
                }
            }
        }
        return myBoolean;
    }
}