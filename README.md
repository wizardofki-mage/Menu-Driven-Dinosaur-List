# Menu-Driven-Dinosaur-List
A Java program demonstrating basic class construction and an app program that utilizes that class, a menu-driven program, and creating and manipulating an array of objects.

## Table of contents
* [General Info](#General-info)
* [Author](#Author)
* [Programming Approaches](#Programming-approaches)
* [Techologies](#Technologies)
* [Setup](#Setup)
* [Usage](#Usage)
* [Minimum hardware requirements](#Minimum-hardware-requirements)
* [Screenshots](#Screenshots)
* [Project status](#Project-status)
* [Room for improvement](#Room-for-improvement)
* [Notes](#Notes)
* [Release date](#Release-date)
* [Sources](#Sources)
* [Contact](#Contact)

## General info
Dinosaur.java contains the Dinosaur class that is used by TestDinosaur.java to create an array of 10 dinosaurs to change or display their name, age, and species. It is my solution to Chapter 8 Exercise 1 in the book Learn Java with Projects by Dr. Sean Kennedy and Maaike van Putten. These programs also incorporate a little bit of Exercise 3, the first part of the chapter project, and my own thing.

## Author
- Jason Ash, Computer Science Major

## Programming approaches
- The Dinosaur class is a, as the textbook describes them, "boiler-plate" class with private name, age, and species attributes, three overloaded constructors, accessor and mutator methods for each attribute, and an overridden toString() method.
- The TestDinosaurs.java is the app that creates an array of 10 dinosaur objects and allows the user to change one or all of the names, ages, and species for the dinosaurs in the array.
- It does basic exception handling by catching if a user enters something other than a number when an int was expected, and while loops and if statements check to make sure the user didn't enter a menu selection or age out of range, and gives the user another chance if they did.
- Much of the program was just creating the logic for the menu-driven program and editing the copy and paste since much of the three operations of rename, change age, and change species are similar in many ways (except change age required additional exception handling in case the user entered something other than a number for the age).
- Methods handle checking that the menu selection was in range, that the user doesn't make a selection for a dinosaur number out-of-bounds of the array, and0 allowing the user to batch rename all of the dinosaurs (by typing in their names one-by-one).
- The changeAllDinoAges() method calls a nested method checkNewAge to make sure the dinosaur age entered was between 0 and 100.
- Finally, the printDinoList displays the list of dinosaurs in a human-readable form to the user.
- The printDinoList also checks if the name is greater than or equal to eight characters, and if it is, then one less tab space is used after names in the display on the console to try to make the columns of the table that it outputs line up neatly.

## Technologies:
I wrote the source code in Notepad in Windows 11, compiled it in the Command Prompt using the javac command, and ran it using the java command.

## Setup
To compile this .java file into Java bytecode, you can use the command line like I did or your favorite IDE of choice.

## Usage
- After running the program, enter an integer between 0 and 24 corresponding to the hour of the day that you want to check to see if it's a feeding time, for which dinosaur type, and which meal of the day.
- If the hour corresponds to a feeding time, enter the number of that particular species in the enclosures.
- The program will output the total amount of food needed to feed all of them during that meal.
- Enter y or Y if you want to enter another time, or any other input to quit.

## Minimum hardware requirements
Although I developed this on a fairly recent Windows 11 PC, this program should run comfortably on any working computer with sufficient processing power, RAM, a monitor manufactured within the past 15-20 years, and an Internet connection to download the .java source file. 

## Screenshots
![A screen capture of the Dino Meal Planner program being ran.](DinoMealPlannerScreenCapture2.png)

## Project status
Since it satisfies and exceeds the requirements of the Chapter 5 Project in this book, I'm releasing my solution on GitHub.

## Room for improvement
- I could learn how to use the time and date libraries in Java so that the user can enter an exact time, and then compare that to how close it is to a feeding hour (perhaps with rounding up and down being used).

## Notes
- Although no Internet searches or AI were used in writing this program, I searched Google afterwards to see if "T. rex" and "Brachiosaurus" can be used for both singular and plural, and that is indeed the case (and more scientifically correct).
- T-Rexes can also be used for the plural, but since that is awkward, I decided not to go in that direction.
- Brachiosaurs, Brachiosauruses, or Brachiosauri can also be used for plural, but they are not as scientifically correct as using Brachiosaurus for both the singular and plural.

## Release date
26 April, 2026

## Sources
This program is my solution to the Chapter 5 Project prompt in the Learn Java with Projects book.

## Contact
Jason Ash - wizardofki@gmail.com
