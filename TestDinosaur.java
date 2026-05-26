// Programmer: Jason Ash
// Discription: Learn Java With Projects, Chapter 8: A mixture of Exercises 1, 3, and the first part of the chapter project
// Filename: TestDinosaur.java
// Creation date: 21 May, 2026

import java.util.Scanner;
import java.util.InputMismatchException;

public class TestDinosaur
{
	static Scanner sc = new Scanner(System.in);
	

	public static void main(String[] args) 
	{
		int mainMenuSelection = 5;
		int renameDinoSelection = 0;
		int dinoNumSelection = 0;
		int changeAgeSelection = 0;
		int dinoNewAge = 0;
		int changeSpeciesSelection;
		boolean validMainMenuSelection = true;
		boolean validRenameDinoSelection = true;
		boolean validDinoNumSelection = true;
		boolean validChangeAgeSelection = true;
		boolean validChangeSpeciesSelection = true;
		boolean validAgeChangeNum = true;
		String rename = new String();
		String changeSpecies = new String();
		Dinosaur[] mesozoicEden = new Dinosaur[10];

		mesozoicEden[0] = new Dinosaur("David", 15, "Tyrannosaurus rex");
		System.out.println("Welcome to the Mesozoic Eden Dinosaur Database");
		System.out.println("Dinosaurs in Mesozoic Eden so far:");
		System.out.println(mesozoicEden[0]);
		mesozoicEden[1] = new Dinosaur("Brian", 20);
		System.out.println("Dinosaur #2 Name: " + mesozoicEden[1].getName() + ", Age: " + mesozoicEden[1].getAge() + ", Species: " + mesozoicEden[1].getSpecies());


		for(int index = 2; index < mesozoicEden.length; index++)
		{
			mesozoicEden[index] = new Dinosaur();
		}


		/* To test that objects can be instantiated this way within the mesozoicEden array of Dinosaurs
		for(int index = 2; index < mesozoicEden.length; index++)
		{
			mesozoicEden[index] = new Dinosaur();
			System.out.println(mesozoicEden[index]);
		} */
		
		do
		{
			do
			{
				System.out.println("Please make a selection from the following menu:");
				System.out.println("1. Rename a dinosaur");
				System.out.println("2. Edit a dinosaur\'s age");
				System.out.println("3. Change a dinosaur\'s species classification");
				System.out.println("4. Print out the list of Dinsaurs at Mesozoic Eden");
				System.out.println("5. Quit");
				System.out.println("--> ");
				try
				{
					mainMenuSelection = sc.nextInt();
					validMainMenuSelection = checkMainMenuInput(mainMenuSelection);
				}
				catch (InputMismatchException e)
 				{
    					sc.nextLine(); // Discard the invalid input from the buffer
					System.out.println("Invalid input. Please enter a number.");
					validMainMenuSelection = false;
				} // end try-catch block for obtaining the main menu selection

			} while(!validMainMenuSelection);
			
			switch(mainMenuSelection)
			{
				case 1:
					System.out.print("Would you like to rename 1. One Dinosaur, 2. All Dinosaurs, or 3) Never mind --> ");
					do
					{
						try
						{
							renameDinoSelection = sc.nextInt();
							if(renameDinoSelection == 1)
							{
								validRenameDinoSelection = true;
								do
								{
									System.out.print("Which dinosaur would you like to rename? Please enter 1 to 10 to select a dinosaur. --> ");
									try
									{
										dinoNumSelection = sc.nextInt();
										validDinoNumSelection = checkInputVsDinoArrayBounds(dinoNumSelection, mesozoicEden);
										sc.nextLine(); // to clear input buffer
										if(validDinoNumSelection)
										{
											System.out.print("Please enter a new name for dinosaur #" + dinoNumSelection + " --> ");
											rename = sc.nextLine();
											mesozoicEden[dinoNumSelection - 1].setName(rename);
											System.out.println("Dinosaur #" + dinoNumSelection + "\'s new name now is " + mesozoicEden[dinoNumSelection - 1].getName() + ".");
										}
									}
									catch (InputMismatchException e)
 									{
    										sc.nextLine(); // Discard the invalid input from the buffer
										System.out.println("Invalid input. Please enter a number.");
										validDinoNumSelection = false;
									} // end try-catch block for obtaining the selection of which dinosaur to rename
								} while(!validDinoNumSelection);
							} // end if renameDinoSelection = 1
							else if(renameDinoSelection == 2)
							{
								validRenameDinoSelection = true;
								sc.nextLine(); // to clear input buffer
								reNameAllDinos(mesozoicEden);
							}
							else if(renameDinoSelection == 3)
							{
								validRenameDinoSelection = true;
								System.out.println("Renaming operation cancelled.");
							}
							else
							{
								validRenameDinoSelection = false;
								System.out.println("Invalid selection, please try again. Enter number 1, 2, or 3");
							}
						} // end try for obtaining the rename dino selection
						catch (InputMismatchException e)
 						{
    							sc.nextLine(); // Discard the invalid input from the buffer
							System.out.println("Invalid input. Please enter a number.");
							validRenameDinoSelection = false;
						} // end try-catch block for obtaining the rename dino selection
					} while(!validRenameDinoSelection);
					break;

				case 2:
					System.out.print("Would you like to change the age of 1. One Dinosaur, 2. All Dinosaurs, or 3) Never mind --> ");
					do
					{
						try
						{
							changeAgeSelection = sc.nextInt();
							if(changeAgeSelection == 1)
							{
								validChangeAgeSelection = true;
								do
								{
									System.out.print("Which dinosaur would you like to change the age of? Please enter 1 to 10 to select a dinosaur. --> ");
									try
									{
										dinoNumSelection = sc.nextInt();
										validDinoNumSelection = checkInputVsDinoArrayBounds(dinoNumSelection, mesozoicEden);
										/* sc.nextLine(); // to clear input buffer */
										if(validDinoNumSelection)
										{
											do
											{
												System.out.print("Please enter a new age for dinosaur #" + dinoNumSelection + " --> ");
												try
												{
													dinoNewAge = sc.nextInt();
													validAgeChangeNum = checkNewAge(dinoNewAge);
													if(validAgeChangeNum)
													{
														mesozoicEden[dinoNumSelection - 1].setAge(dinoNewAge);
													System.out.println("Dinosaur #" + dinoNumSelection + "\'s new age now is " + mesozoicEden[dinoNumSelection - 1].getAge() + ".");
													}
												}
												catch (InputMismatchException e)
 												{
    													sc.nextLine(); // Discard the invalid input from the buffer
													System.out.println("Invalid input. Please enter a number.");
													validAgeChangeNum = false;
												}
											}while(!validAgeChangeNum);
										}
									}
									catch (InputMismatchException e)
 									{
    										sc.nextLine(); // Discard the invalid input from the buffer
										System.out.println("Invalid input. Please enter a number.");
										validDinoNumSelection = false;
									} // end try-catch block for obtaining the selection of which dinosaur to change the age of
								} while(!validDinoNumSelection);
							} // end if renameDinoSelection = 1
							else if(changeAgeSelection == 2)
							{
								validChangeAgeSelection = true;
								changeAllDinoAges(mesozoicEden);
							}
							else if(changeAgeSelection == 3)
							{
								validChangeAgeSelection = true;
								System.out.println("Changing dinosaur age operation cancelled.");
							}
							else
							{
								validChangeAgeSelection = false;
								System.out.println("Invalid selection, please try again. Enter number 1, 2, or 3");
							}
						} // end try for obtaining the rename dino selection
						catch (InputMismatchException e)
 						{
							validChangeAgeSelection = false;
    							sc.nextLine(); // Discard the invalid input from the buffer
							System.out.println("Invalid input. Please enter a number.");
						} // end try-catch block for obtaining the rename dino selection
					} while(!validChangeAgeSelection);
					break;
				case 3:
					System.out.print("Would you like to correct the species designation for 1. One Dinosaur, 2. All Dinosaurs, or 3) Never mind --> ");
					do
					{
						try
						{
							changeSpeciesSelection = sc.nextInt();
							if(changeSpeciesSelection == 1)
							{
								validChangeSpeciesSelection = true;
								do
								{
									System.out.print("Which dinosaur would you like to change the species for? Please enter 1 to 10 to select a dinosaur. --> ");
									try
									{
										dinoNumSelection = sc.nextInt();
										validDinoNumSelection = checkInputVsDinoArrayBounds(dinoNumSelection, mesozoicEden);
										sc.nextLine(); // to clear input buffer
										if(validDinoNumSelection)
										{
											System.out.print("Please enter a new species for dinosaur #" + dinoNumSelection + " --> ");
											changeSpecies = sc.nextLine();
											mesozoicEden[dinoNumSelection - 1].setSpecies(changeSpecies);
											System.out.println("Dinosaur #" + dinoNumSelection + "\'s new species now is " + mesozoicEden[dinoNumSelection - 1].getSpecies() + ".");
										}
									}
									catch (InputMismatchException e)
 									{
    										sc.nextLine(); // Discard the invalid input from the buffer
										System.out.println("Invalid input. Please enter a number.");
										validDinoNumSelection = false;
									} // end try-catch block for obtaining the selection of which dinosaur to rename
								} while(!validDinoNumSelection);
							} // end if renameDinoSelection = 1
							else if(changeSpeciesSelection == 2)
							{
								validChangeSpeciesSelection = true;
								sc.nextLine(); // to clear input buffer
								recategorizeAllDinoSpecies(mesozoicEden);
							}
							else if(changeSpeciesSelection == 3)
							{
								validChangeSpeciesSelection = true;
								System.out.println("Species change operation cancelled.");
							}
							else
							{
								validChangeSpeciesSelection = false;
								System.out.println("Invalid selection, please try again. Enter number 1, 2, or 3");
							}
						} // end try for obtaining the rename dino selection
						catch (InputMismatchException e)
 						{
    							sc.nextLine(); // Discard the invalid input from the buffer
							System.out.println("Invalid input. Please enter a number.");
							validChangeSpeciesSelection = false;
						} // end try-catch block for obtaining the rename dino selection
					} while(!validChangeSpeciesSelection);
					break;
				case 4:
					printDinoList(mesozoicEden);
					break;
				case 5:
					break;
				default:
					System.out.println("A serious error has occured in the switch statement handling the menu selection.");
					break;
			} // end switch for main menu selection
		} while(mainMenuSelection != 5);
	} // end main

	public static boolean checkMainMenuInput(int mainMenuChoice)
	{
		if(mainMenuChoice > 0 && mainMenuChoice < 6)
		{
			return true;
		}
		else
		{
			System.out.println("Invalid selection. You must select a number between 1 and 5");
			return false;
		}
	} // end checkMainMenuInput

	public static boolean checkInputVsDinoArrayBounds(int dinoNumChoice, Dinosaur[] dinosInMesozoicEden)
	{
		if(dinoNumChoice > 0 && dinoNumChoice <= dinosInMesozoicEden.length)
		{
			return true;
		}
		else
		{
			System.out.println("You must enter an integer between 1 and 10.");
			return false;
		} 
	} // end checkInputVsDinoArrayBounds

	public static void reNameAllDinos(Dinosaur[] dinosInMesozoicEden)
	{
		String difName = new String();
		for(int index = 0; index < dinosInMesozoicEden.length; index++)
		{
			System.out.print("Please enter the new name for dinosaur #" + (index + 1) + " --> ");
			difName = sc.nextLine();
			dinosInMesozoicEden[index].setName(difName);
		}
		System.out.println("Renaming all dinosaurs operation complete.");
	} // end reNameAllDinos

	public static void recategorizeAllDinoSpecies(Dinosaur[] dinosInMesozoicEden)
	{
		String difSpecies = new String();
		for(int index = 0; index < dinosInMesozoicEden.length; index++)
		{
			System.out.print("Please enter the new species designation for dinosaur #" + (index + 1) + " --> ");
			difSpecies = sc.nextLine();
			dinosInMesozoicEden[index].setSpecies(difSpecies);
		}
		System.out.println("Recategorizing the species for all dinosaurs operation complete.");
	} // end recategorizeAllDinoSpecies

	public static void changeAllDinoAges(Dinosaur[] dinosInMesozoicEden)
	{
		int difAge;
		boolean validNewAge;
		for(int index = 0; index < dinosInMesozoicEden.length; index++)
		{
			do
			{
				try
				{
					System.out.print("Please enter the corrected age for dinosaur #" + (index + 1) + " --> ");
					difAge = sc.nextInt();
					validNewAge = checkNewAge(difAge);
					if(validNewAge)
					{
						dinosInMesozoicEden[index].setAge(difAge);
					}
				}
				catch (InputMismatchException e)
 				{
    					sc.nextLine(); // Discard the invalid input from the buffer
					System.out.println("Invalid input. Please enter a number.");
					validNewAge = false;
				}
			}while(!validNewAge);
		}
		System.out.println("Correcting the age for all of the dinosaurs in the database operation complete.");
	} // end changeAlDinoAges

	public static boolean checkNewAge(int dinoAge)
	{
		if(dinoAge >= 0 && dinoAge <= 100)
		{
			return true;
		}
		else
		{
			System.out.println("Please enter a valid dinosaur age between 0 and 100 years old.");
			return false;
		}
	}

	// printDinoList displays the database of the 10 Dinosaurs with all of their attributes to the user.
	public static void printDinoList(Dinosaur[] dinosInMesozoicEden)
	{
		String numTabStopsAfterName = new String();
		// Display a header for the table
		System.out.println("Dino #\tName:\t\tAge:\tSpecies:");
		for(int index = 0; index < dinosInMesozoicEden.length; index++)
		{
			if(dinosInMesozoicEden[index].getName().length() >= 8)
			{
				numTabStopsAfterName = "\t";
			}
			else
			{
				numTabStopsAfterName = "\t\t";
			}
			System.out.println((index + 1) + "\t" + dinosInMesozoicEden[index].getName() + numTabStopsAfterName + dinosInMesozoicEden[index].getAge() + "\t" + dinosInMesozoicEden[index].getSpecies());
		}
		System.out.println();	
	} // end printDinoList
} // end TestDinosaur