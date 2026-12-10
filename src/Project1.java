import java.util.Scanner;

public class Project1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner kb = new Scanner(System.in);
		//needs to be true so that at the end if they choose to say anything other than Y the loop stops
		boolean PlayAgain = true;
		
		System.out.println("Welcome To My New SINGLE PLAYER GAME!!!");
		
		//This is technically the final while loop is for extra credit to ask if the user wants to play again
		while(PlayAgain)
		{
		boolean isValid = false; //Must have a isValid statement for input Validation
		
		int Min = 0;
		int maxattempts = 0;
		//This is for game mode choice
		while(!isValid)
		{
			System.out.println("Choose a difficulty: Easy (20 guesses), Medium (10 guesses), Hard (5 guesses) --->");
			//String to read one word
			//as long as they put in one of the 3 it will read
			String difficulty = kb.next();
			//Explained this at the bottom -->
			if(difficulty.equalsIgnoreCase("Easy"))
			{
				maxattempts = 20; 
				isValid = true; 
			}
			else if(difficulty.equalsIgnoreCase("Medium"))
			{
				maxattempts = 10;
				isValid = true; 
			}
			else if(difficulty.equalsIgnoreCase("Hard"))
			{
				maxattempts = 5; 
				isValid = true; 
			}
			else
			{
				System.out.println("ERROR!!! Please type either Easy, Medium, or Hard!");
			}
		}
		
		System.out.println("YOU WILL CHOOSE A RANGE OF NUMBERS--->");
		
		System.out.println("Please Enter in the Minimum Number Range: ");
		
		isValid = false; 
	
		while(!isValid)
		{
			if(!kb.hasNextInt())
			{
				System.out.println("ERROR! Please Insert A NON-NEGATIVE NUMBER");
				kb.nextLine(); //clears the buffer
				continue;
				// ^ Learned from the link attached at the bottom near play again
			}
				Min=kb.nextInt();
				kb.nextLine();
			
				if(Min < 0) // Both first and second have to have this so there is no negative integers
				{
					System.out.println("ERROR! Please Insert A NON-NEGATIVE NUMBER");
				}
				else
				{
					isValid = true; 
				}
		}		//Finishing the first input validation moving to the second
		System.out.println("Please Enter in the Maximum Number Range:");
		
		int Max = 0;
		
		isValid = false; //Resets for the second loop
		
		while(!isValid) // got to have two isValid statements to make sure both numbers are positive
		{
			if(!kb.hasNextInt())
			{
				System.out.println("ERROR! Please Insert A NON-NEGATIVE NUMBER");
				kb.nextLine();
				continue;
			}
	
				Max=kb.nextInt();
				kb.nextLine();
				
				if(Max <= Min) //Max has to be greater than Min so that this game actually works
				{
					System.out.println("ERROR! Enter In A Number That Is GREATER THAN THE MINIMUM");
				}
				else
				{
					isValid = true; //True for both MIN and MAX so that it does indeed print the number 
				}
		}
		//This below will randomly generate a number within the range
		int RightNumber = (int)(Math.random()*(Max-Min+1)+ Min);
		int attempts = 0;
		boolean hasWon = false; //I have two validations for two different loops so that one
								//can be used for the input validation and one for the actual game
		
		
		System.out.println("I Have a Number in Mind between "+ Min + " and " + Max + ". You Have "+maxattempts + " guesses!" );
		
		while(attempts < maxattempts && !hasWon)
		{
			System.out.println("Please Enter your guess: ");
			
			if(!kb.hasNextInt())
			{
				System.out.println("Please insert a integer between " +Min+ " and " +Max);
				kb.nextLine();
				attempts++;
				continue; 
				// ^ Learned from the link attached at the bottom near play again
				
				
			}
			
			int guess = kb.nextInt();
			kb.nextLine();
			//Essentially just saying attempts = attempts +1
			attempts++;
			
			if(guess == RightNumber)
			{
				hasWon = true;
				System.out.println("CONGRATS!!! YOU HAVE WON THE GAME");
			}
				//This below is to see if the guess is the right number or if it is too low or too high
				else if(guess < RightNumber )
				{
					System.out.println("Too Low!! Try Again: ");
				}
				else
				{
					System.out.println("Too High!! Try Again: "); 
				}
		
		}
		if(!hasWon)
		{
		System.out.println("You Lost!! The Right Number was " + RightNumber + ", Try Again If You are Brave Enough!!!");
		} 
		
		//Final to ask if they want to play again
		System.out.println("Would you like to play again Type Y for yes / And N for No ");
		//Found all this below from https://java-programming.mooc.fi/part-3/4-using-strings  --->
		//part 3 strings and a couple more from later ones like 13 and 14
		String response = kb.next(); // going to read one word
		
		//we learned .equals in class a couple of days ago today is Sep 28th
		//learned that input the response variable is needed to make the string work
		//Still a little questionable on the IgnoreCase though
		if(!response.equalsIgnoreCase("Y"))
		{
			//play again would have to be false so that the game doesn't start again
			PlayAgain = false;
		}
			
		}
		System.out.println("THANK YOU SO MUCH FOR PLAYING!!!!!");
	
	}

}
