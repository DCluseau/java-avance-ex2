import java.util.Date;
public class FoundException {

	public FoundException() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date date = null;
		Date today = new Date();
		try {
			// Pb : on ne peut pas accéder à la méthode getClass() parce que date est null
			// getClass() permet de récupérer la classe de date et getTypeName() permet de récupérer son nom
			System.out.println(date.getClass().getTypeName());
		}catch(Exception e) {
			System.out.println("Erreur : \n" + e.getMessage());
		}finally {
			System.out.println("Type de la variable today : " + today.getClass().getTypeName());
		}
		
	}
}
