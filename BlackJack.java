package lab_CPEN358;
import java.util.Random;
import java.util.Scanner;

public class BlackJack 
{
	//atributos
	private int[] die = {2,3,4,5,6,7,8,9,10,10,10,10,11}; //Weighted Array
	private int dieValue = 0;
	private int dieValue2 = 0;
	private int dieSum = 0;
	private int newDie = 0;
	private int totalPoints;
	
	//Object
	Random roll = new Random();
	
	//constructors
	public BlackJack()
	{
		this.die = die;
		this.dieValue = dieValue;
		this.dieValue2 = dieValue2;
		this.dieSum = dieSum;
		this.newDie = newDie;
		this.totalPoints = totalPoints;
	}
	
	//setter
	public void setTotalPoints()
	{
		this.totalPoints = this.dieSum;
	}
	
	//getter
	public int getTotalPoints()
	{
		return this.totalPoints;
	}
	
	//metodos
	public int firstCard()
	{
		return this.dieValue = roll.nextInt(this.die.length);
	}
	
	public int secondCard()
	{
		return this.dieValue2 = roll.nextInt(this.die.length);
	}
	
	public int newCard()
	{
		return this.newDie = roll.nextInt(this.die.length);
	}
	
	public int cardSum()
	{
		return this.dieSum = die[this.dieValue] + die[this.dieValue2]; 
	}
	
	public String toString() //Demostrar cartas
	{
		return "Su cartas son las siguientes: "
				+ this.die[firstCard()] + " y " + this.die[secondCard()] 
				+ "\nTiene un total de: "
				+ cardSum() + " puntos\n" ;
	}
	
	public String toString2() //Preguntarle al usuario si quiere mas cartas
	{
		return  "Desea una nueva carta o desea quedarse con sus cartas?" 
				+ "\n(Ingrese hit para una nueva carta o stand para quedarse con sus cartas)";
	}
	
	public int cardSum2(Scanner input)
	{
	    String D; //decision
	    this.totalPoints = this.dieSum + this.die[newCard()];
	    System.out.println("Su nueva carta es: "
				+ die[newDie] + "\nSu total de puntos es: " + this.totalPoints);
		if (pointEvalution() == false)
		{
		    return this.totalPoints;
		}  
		System.out.println("Desea otro carta? ");
		D = input.nextLine();
		D = inputVal(D, input);
		if (D.equalsIgnoreCase("Hit"))
		{
    	    while(pointEvalution() == true && D.equalsIgnoreCase("hit"))
    	    {
    	        System.out.println("Su nueva carta es: " + die[newCard()]);
    			totalPoints = this.totalPoints + die[newDie];
    			System.out.println("\nSu total de puntos es: " + this.totalPoints);
    			pointEvalution();
    			if (pointEvalution() == true)
    			{
    	        System.out.println("Desea otro carta? ");
    			D = input.nextLine();
    			D = inputVal(D, input);
    			}
    	    }
    	    return this.totalPoints;
		}
		else
		{
		return this.totalPoints;
		}
	}
	
    public boolean pointEvalution()
	{
	    if (this.totalPoints > 21)
	    {
	        return false;
	    }
	    else
	    return true;
	}
    
    public String wagerWinner(House house)
    {
    	if(this.totalPoints > house.getHTotalPoints())
    	{
    		return "Has ganado la apuesta";
    	}
    	else if(this.totalPoints < house.getHTotalPoints())
    	{
    		return "Has perdido la apuesta";
    	}
    	else 
    	{
    		return "Push";
    	}
    	
    }
    
    public String inputVal(String D, Scanner input)
	{
		while(!(D.equalsIgnoreCase("hit") || D.equalsIgnoreCase("Stand"))) 
		{
			System.out.println("Error... Ingrese correctamente su decision");
			D = input.nextLine();
		}
		return D;
	}

}
