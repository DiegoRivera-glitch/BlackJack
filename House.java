package lab_CPEN358;

import java.util.Random;

public class House 
{
    //atributos
    private int[] hDie = {2,3,4,5,6,7,8,9,10,10,10,10,11}; //Weighted Array
	private int hDieValue = 0;
	private int hDieValue2 = 0;
	private int hDieSum = 0;
	private int hNewDie = 0;
	private int hTotalPoints; 
	
	//objetos
	Random hRoll = new Random();
	
	//constructors
	public House() 
	{
	    this.hDie = hDie; 
	    this.hDieValue2 = hDieValue2;
	    this.hDieSum = hDieSum;
	    this.hNewDie = hNewDie;
	    this.hTotalPoints = hTotalPoints;
	}
	
	//getter
	public int getHTotalPoints()
	{
		return this.hTotalPoints;
	}
	
	//metodos
	//primera carta de la casa
	public int hFirstCard()
	{
		return this.hDieValue = this.hRoll.nextInt(this.hDie.length);
	}
	
	public int hSecondCard()
	{
		return this.hDieValue2 = this.hRoll.nextInt(this.hDie.length);
	}
	
	public int hNewCard()
	{
		return this.hNewDie = this.hRoll.nextInt(this.hDie.length);
	}
	
	public int hCardSum()
	{
		return this.hDieSum = this.hDie[this.hDieValue] + this.hDie[hSecondCard()]; 
	}
	
	public String toStringH() //Demostrar cartas de la casa
	{
		return "Carta de la casa: "
				+ this.hDie[hFirstCard()]; 
	}
	
	public String toStringH2() //Demostrar puntos
	{
		return "Total de puntos de la casa: \n"
		       + hCardSum2();
	}
	
	public int hCardSum2()
	{
	    //Sumar el total de puntos de la casa
	    this.hTotalPoints = hCardSum();
	    
	    //Tener un total de puntos entre 17 y 21
	    while (hTotalPoints < 17 && hPointEvalution() == true)
	    {
	    	hPointEvalution();
	    	if (hPointEvalution() == true)
	    	{
	        this.hTotalPoints = this.hDieSum + this.hDie[hNewCard()];
	    	}
	    }
	    return this.hTotalPoints;
	}
	
	//Evaluar el total de puntos
	public boolean hPointEvalution()
		{
		    if (this.hTotalPoints > 21)
		    {
		        return false;
		    }
		    else
		    return true;
		}
}