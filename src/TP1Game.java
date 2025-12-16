/**
 * TP1 Game
 * Programme demande à l'utilisateur s'il souhaite jouer à notre jeu, 
 * si non alors sortir du programme, si oui, alors propose de saisir un chiffre entre 1 et 100 
 * puis précise à chaque itération si le chiffre est plus petit ou plus grand. 
 * Une fois le chiffre trouvé, affiche le message : vous avez trouvé en x coups
 * 
 * @author El babili - Laclau - DDMàJ 2025
 * 
 */

import java.util.Scanner;
import java.lang.Math;

public class TP1Game {
	static void checkResp(String resp) throws Exception {
		if(!(resp.equalsIgnoreCase("oui") || resp.equalsIgnoreCase("o") || resp.equalsIgnoreCase("non") || resp.equalsIgnoreCase("n"))) {
			throw new Exception("Erreur de saisie : veuillez taper oui ou non");
		}
	}
	public static void main(String []arg) throws Exception{
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Bonjour souhaitez vous jouer à mon jeu (O/N)?");	
		String str = scan.next();
		checkResp(str);
		
		while(str.equalsIgnoreCase("oui") || str.equalsIgnoreCase("o")){
			
			//Math.random renvoie un double entre 0 et 1, 1 exclu.
			//On le multiplie par 100, et on ajoute 1 puis on le cast en int pour avoir un entier compris entre 1 et 100
			int nbAleatoire = (int)(Math.random()*100) + 1;
			
			//Nombre de tentatives de l'utilisateur
			int nbOfTries = 0;
			
			//Nombre entré par l'utilisateur
			int guess = 0;
			String rep;
			
			System.out.println("Saisissez une valeur comprise entre 1 et 100");
			
			//Tant que le nombre entré par l'utilisateur est différent du nombre aléatoire qu'il doit trouver
			while(guess != nbAleatoire){
				//On lit l'entrée de l'utilisateur et on incrémente le nombre de tentatives
				rep = scan.next();
				nbOfTries++;
				try {
					guess = Integer.parseInt(rep);
					if( guess > nbAleatoire) {
						System.out.println("C'est moins");
					}else if( guess < nbAleatoire) {
						System.out.println("C'est plus");
					}
				}catch(NumberFormatException e){
					System.out.println("Erreur de saisie : " + e.getMessage());
					System.out.println("Veuillez réessayer.\n");
					guess = 0;
				}
			}
			System.out.printf("Bravo, vous avez trouvé en %d coups \n", nbOfTries);
			System.out.println("Voulez vous rejouer ?");
			str = scan.next();
		};
		System.out.println("Au revoir");	
		scan.close();
	}
}
