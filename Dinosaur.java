// Programmer: Jason Ash
// Discription: Learn Java With Projects, Chapter 8: A mixture of Exercises 1, 3, and the first part of the chapter project
// Filename: Dinosaur.java
// Creation date: 21 May, 2026

public class Dinosaur
{
	private String	name,
			species;
	private		int age;
	private static int dinoNum = 0;
	
	
	public Dinosaur(String dinoName, int yrsOld, String taxonomicGroup)
	{
		this.name = dinoName;
		this.age = yrsOld;
		this.species = taxonomicGroup;
	}

	public Dinosaur(String dinoName, int yrsOld)
	{
		this.name = dinoName;
		this.age = yrsOld;
		this.species = "Not Assigned";
	}

	public Dinosaur(String dinoName)
	{
		this.name = dinoName;
		this.age = -1;
		this.species = "Not Assigned";
	}
	
	public Dinosaur()
	{
		this.name = String.valueOf(dinoNum);
		Dinosaur.dinoNum++;
		this.age = -1;
		this.species = "Not Assigned";
	}

	public String getName()
	{
		return this.name;
	}

	public int getAge()
	{
		return this.age;
	}

	public String getSpecies()
	{
		return this.species;
	}

	public void setName(String aName)
	{
		this.name = aName;
	}

	public void setAge(int dinoAge)
	{
		this.age = dinoAge;
	}

	public void setSpecies(String dinoSpecies)
	{
		this.species = dinoSpecies;
	}

	@Override
	public String toString()
	{
		return "Name: " + this.name + ", age: " + this.age + " years old, Species: " + this.species + ".";
	}
}