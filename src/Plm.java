import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class Plm {

	public static void main(String[] args) {

		// Variables
		Scanner scan = new Scanner(System.in);
		String answerForEach;
		Map<Integer, Map<String, Object>> planes = new HashMap<>();
		String keyWord;
		boolean planeFound = false;

		// Registration of the various aircraft and their specifications
		Map<String, Object> a320 = new HashMap<>();
		a320.put("programme", "A320");
		a320.put("phase", "En service");
		a320.put("type", "Transport de passagers");

		Map<String, Object> a400M = new HashMap<>();
		a400M.put("programme", "A400M");
		a400M.put("phase", "En service");
		a400M.put("type", "Militaire");

		Map<String, Object> a380 = new HashMap<>();
		a380.put("programme", "A380");
		a380.put("phase", "Construction");
		a380.put("type", "Transport de passagers");

		Map<String, Object> a300 = new HashMap<>();
		a300.put("programme", "A300");
		a300.put("phase", "Cloturé");
		a300.put("type", "Transport de passagers");

		Map<String, Object> a321P2F = new HashMap<>();
		a321P2F.put("programme", "A321P2F");
		a321P2F.put("phase", "En service");
		a321P2F.put("type", "Frêt");

		Map<String, Object> acj319 = new HashMap<>();
		acj319.put("programme", "ACJ319");
		acj319.put("phase", "Conception");
		acj319.put("type", "Avion d'affaires");

		Map<String, Object> a322P2F = new HashMap<>();
		a322P2F.put("programme", "A322P2F");
		a322P2F.put("phase", "Conception");
		a322P2F.put("type", "Frêt");

		Map<String, Object> a390 = new HashMap<>();
		a390.put("programme", "A390");
		a390.put("phase", "Définition");
		a390.put("type", "Avion d'affaires");

		Map<String, Object> a420M = new HashMap<>();
		a420M.put("programme", "A420M");
		a420M.put("phase", "Etude");
		a420M.put("type", "Militaire");

		// Added each plane in planes hashMap<>()
		planes.put(1, a320);
		planes.put(2, a400M);
		planes.put(3, a380);
		planes.put(4, a300);
		planes.put(5, a321P2F);
		planes.put(6, acj319);
		planes.put(7, a322P2F);
		planes.put(8, a390);
		planes.put(9, a420M);

		do {

			System.out.println("Voulez vous voir la liste des avions");
			answerForEach = scan.nextLine();

		} while (!answerForEach.equalsIgnoreCase("oui") && !answerForEach.equalsIgnoreCase("o")
				&& !answerForEach.equalsIgnoreCase("non") && !answerForEach.equalsIgnoreCase("n"));

	//PART 1 of the project	
		
	// display method by a for each loop with entrySet()
//			 if (answerForEach.equalsIgnoreCase("oui")|| answerForEach.equalsIgnoreCase("o")) {
//				 for (Entry<Integer, Map<String, Object>> plane : planes.entrySet()) {
//					 
//					 System.out.println(plane);
//				 }
//			 }
//			 else {
//				 
//				 System.out.println("Vous avez décidé de ne pas voir la liste des avions.");
//				 System.out.println("Programme terminé.");
//			 }

	// display method by a for each loop with keySet()
//			 if (answerForEach.equalsIgnoreCase("oui")|| answerForEach.equalsIgnoreCase("o")) {
//				 for (Integer plane : planes.keySet()) {
//					 
//					 System.out.print(plane);
//					 System.out.println(planes.get(plane));
//				 }
//			 }
//			 else {
//				 System.out.println("Vous avez décidé de ne pas voir la liste des avions.");
//				 System.out.println("Programme terminé.");
//			 }
				 
	// display method by a for each loop with entrySet() in loop and with
	// planes.values() in the display
//			if (answerForEach.equalsIgnoreCase("oui") || answerForEach.equalsIgnoreCase("o")) {
//				for (Entry<Integer, Map<String, Object>> plane : planes.entrySet()) {
//					System.out.print(plane.getKey());
//					System.out.println(planes.values());
//				}
//			} else {
//				System.out.println("Vous avez décidé de ne pas voir la liste des avions.");
//				System.out.println("Programme terminé.");
//			}

	// display method by StringBuilder
//			StringBuilder stringBuilder = new StringBuilder();
//			if (answerForEach.equalsIgnoreCase("oui") || answerForEach.equalsIgnoreCase("o")) {
//				for (Entry<Integer, Map<String, Object>> plane : planes.entrySet()) {
//					stringBuilder.append(plane.getKey());
//					stringBuilder.append(plane.getValue());
//					stringBuilder.append("\n");
//					
//				}
//				System.out.println(stringBuilder.toString());
//			} else {
//			System.out.println("Vous avez décidé de ne pas voir la liste des avions.");
//			System.out.println("Programme terminé.");
//			}

	// display method by a toString() method
//			if (answerForEach.equalsIgnoreCase("oui") || answerForEach.equalsIgnoreCase("o")) {
//				for (Entry<Integer, Map<String, Object>> plane : planes.entrySet()) {
//					System.out.println(plane.toString());
//				}
//			} else {
//			System.out.println("Vous avez décidé de ne pas voir la liste des avions.");
//			System.out.println("Programme terminé.");
//			}

	// display method by a while loop + Iterator
		
//			if (answerForEach.equalsIgnoreCase("oui") || answerForEach.equalsIgnoreCase("o")) {
//				Iterator<Map.Entry<Integer, Map<String, Object>>> iterator = planes.entrySet().iterator();
//				
//				while(iterator.hasNext()) {
//					Map.Entry<Integer,Map<String, Object>> entry = iterator.next();
//					System.out.print(entry.getKey());
//					System.out.println(entry.getValue());
//					
//				}
//			} else {
//				System.out.println("Vous avez décidé de ne pas voir la liste des avions.");
//				System.out.println("Programme terminé.");
//			}
		
	// display method by a lambda
		if (answerForEach.equalsIgnoreCase("oui") || answerForEach.equalsIgnoreCase("o")) {
		
			planes.forEach((planeId, planeCharacteristics) -> {
				System.out.print(planeId);
				System.out.println(planeCharacteristics);
				});
			
		} else {
			System.out.println("Vous avez décidé de ne pas voir la liste des avions.");
			System.out.println("Programme terminé.");
		}
		
	// PART 2 of the project
		
			System.out.println("\n");
			System.out.println("Souhaitez-vous afficher tous les avions contenant ce mot clé ? ");
			keyWord = scan.nextLine();

			for (Entry<Integer, Map<String, Object>> plane : planes.entrySet()) {
				
				if( plane.getValue().get("programme").toString().toUpperCase().contains(keyWord.toUpperCase())) {
					System.out.println(plane);
					planeFound = true;
					
				}
			}
			if(planeFound == false) {
				System.out.println("La saisie ne permet pas l'affichage d'un avion. Aucun avion ne correspond.");
			}
			
		scan.close();
	}
}
