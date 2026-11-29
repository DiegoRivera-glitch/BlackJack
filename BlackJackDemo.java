package lab_CPEN358;
import java.util.Scanner;

public class BlackJackDemo 
{
	
	public static void main(String[] args) 
	{
		String D; //Decision
		int Points;
        
		//Objetos
		Scanner input = new Scanner(System.in);
		BlackJack roll = new BlackJack();
		House house = new House();
		Wager wager = new Wager();
		
		System.out.println("Bienvenido a BlackJack");
		
		//El juego empieza 
		for (int i = 1; wager.getTotal() > 0; i++)
		{
			//La ronda empieza
    		System.out.println("\nRonda " + i);
    		
    		//Se establece la apuesta
    		System.out.println(wager.inicializarApuesta());
    		
    		//dar dos cartas al jugador y una carta a la casa  
    		//Enseñar el total de puntos del jugador
    		System.out.println(roll.toString() + house.toStringH());
    		
    		roll.setTotalPoints();
    		
    		//Evaluar el total de puntos
    		if (roll.pointEvalution() == true)
    		{
    		    //Preguntar si quiere mas cartas
    		    System.out.println(roll.toString2());
        		D = input.nextLine();
        		D = roll.inputVal(D, input);
        		if (D.equalsIgnoreCase("Hit"))
        	    {
        	        Points = roll.cardSum2(input);
        		}
    		}
    		
    		//Evaluar si el jugador tiene mas de 21 puntos
    		if (roll.pointEvalution() == false)
    		{
    		    System.out.println("bust");
    		}
    		
    		//La casa empieza a jugar
    		else 
    		{
	    		System.out.println("La casa va a jugar");
	    		
	    		//Enseñar el total de puntos de la casa 
	    		System.out.println(house.toStringH2());
	    		
	    		//Evaluar si la casa tiene menos de 21 puntos
	    		if(house.hPointEvalution() == true)
	    		{
	    		//Enseñar el ganador de la apuesta
	    		System.out.println(roll.wagerWinner(house));
	    		
	    		//Cambiar el presupuesto del jugador
	    		wager.setTotal(house, roll);
	    		}
	    		else 
	    		{
	    			System.out.println("bust\nHas ganado");
	    			wager.setTotal2(house, roll);
	    		}
    		}
    		if (wager.getTotal() == 0)
    		{
    			System.out.println("Hay perdido todo su dinero");
    			System.exit(0);
    		}
    		System.out.println("Desea continuar\n(Ingrese Si o No)");
    		D = input.nextLine();
    		D = InputVal2(D, input);
    		if (D.equalsIgnoreCase("no"))
    		{
    			System.out.println("Gracias por jugar");
    			System.exit(0);
    		}
		}	
	}
	public static String InputVal2(String D, Scanner input)
	{
		while(!(D.equalsIgnoreCase("si") || D.equalsIgnoreCase("no"))) 
		{
			System.out.println("Error... Ingrese correctamente su decision");
			D = input.nextLine();
		}
		return D;
	}
}