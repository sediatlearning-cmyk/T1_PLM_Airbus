import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class Plm {
	
	//-------------------------------Functions---------------------------------------------------
	private static String QuestionToSeeAircraftsList(Scanner scan) {
		String answerForEach;
		do {

			System.out.println("Voulez vous voir la liste des avions");
			answerForEach = scan.nextLine();

		} while (!answerForEach.equalsIgnoreCase("oui") && !answerForEach.equalsIgnoreCase("o")
				&& !answerForEach.equalsIgnoreCase("non") && !answerForEach.equalsIgnoreCase("n"));
		return answerForEach;
	}
	
	//------------------------------------------------------------------------------------------

	public static void main(String[] args) {

		// --------------------------------Variables--------------------------------------------
		
		Scanner scan = new Scanner(System.in);
		Map<Integer, Map<String, Object>> planes = new HashMap<>();
		Map<Integer, Map<String, Object>> aircraftsParts = new HashMap<>();
		String keyWord;
		boolean planeFound = false;
		int choice;
		
		// Registration of the various aircraftParts and their specifications

				Map<String, Object> moteurGauche = new HashMap<>();
				moteurGauche.put("nom", "Moteur Gauche");
				moteurGauche.put("categorie", "Propulsion");
				moteurGauche.put("prix", 14500000.0);

				Map<String, Object> moteurDroit = new HashMap<>();
				moteurDroit.put("nom", "Moteur Droit");
				moteurDroit.put("categorie", "Propulsion");
				moteurDroit.put("prix", 14500000.0);

				Map<String, Object> helice = new HashMap<>();
				helice.put("nom", "Hélice droite");
				helice.put("categorie", "Propulsion");
				helice.put("prix", 400000.0);

				Map<String, Object> heliceIncurvee = new HashMap<>();
				heliceIncurvee.put("nom", "Hélice incurvée");
				heliceIncurvee.put("categorie", "Propulsion");
				heliceIncurvee.put("prix", 520000.0);

				Map<String, Object> trainAtterrissagePrincipal = new HashMap<>();
				trainAtterrissagePrincipal.put("nom", "Train d'atterrissage principal");
				trainAtterrissagePrincipal.put("categorie", "Train d'atterissage");
				trainAtterrissagePrincipal.put("prix", 2800000.0);

				Map<String, Object> trainAvant = new HashMap<>();
				trainAvant.put("nom", "Train d'atterrissage Avant");
				trainAvant.put("categorie", "Train d'atterissage");
				trainAvant.put("prix", 850000.0);

				Map<String, Object> aileGauche = new HashMap<>();
				aileGauche.put("nom", "Aile Gauche");
				aileGauche.put("categorie", "Structure");
				aileGauche.put("prix", 9500000.0);

				Map<String, Object> aileDroite = new HashMap<>();
				aileDroite.put("nom", "Aile Droite");
				aileDroite.put("categorie", "Structure");
				aileDroite.put("prix", 9500000.0);

				Map<String, Object> cockpitComplet = new HashMap<>();
				cockpitComplet.put("nom", "Cockpit complet");
				cockpitComplet.put("categorie", "Avionique");
				cockpitComplet.put("prix", 3200000.0);

				Map<String, Object> radarMeteo = new HashMap<>();
				radarMeteo.put("nom", "Radar météorologique");
				radarMeteo.put("categorie", "Avionique");
				radarMeteo.put("prix", 450000.0);

				Map<String, Object> systemeFrein = new HashMap<>();
				systemeFrein.put("nom", "Système de freinage");
				systemeFrein.put("categorie", "Freinage");
				systemeFrein.put("prix", 320000.0);

				Map<String, Object> portePassagerAvant = new HashMap<>();
				portePassagerAvant.put("nom", "Porte passager Avant");
				portePassagerAvant.put("categorie", "Structure");
				portePassagerAvant.put("prix", 180000.0);

				Map<String, Object> portePassagerArriere = new HashMap<>();
				portePassagerArriere.put("nom", "Porte passager Arrière");
				portePassagerArriere.put("categorie", "Structure");
				portePassagerArriere.put("prix", 180000.0);

				Map<String, Object> siegePilote = new HashMap<>();
				siegePilote.put("nom", "Siège pilote ");
				siegePilote.put("categorie", "Aménagement cabine");
				siegePilote.put("prix", 32000.0);

				Map<String, Object> siegePassager = new HashMap<>();
				siegePassager.put("nom", "Siège passager ");
				siegePassager.put("categorie", "Aménagement cabine");
				siegePassager.put("prix", 10000.0);

				// Added each piece in aircraftsParts hashMap<>()
				aircraftsParts.put(1, moteurGauche);
				aircraftsParts.put(2, moteurDroit);
				aircraftsParts.put(3, helice);
				aircraftsParts.put(4, heliceIncurvee);
				aircraftsParts.put(5, trainAtterrissagePrincipal);
				aircraftsParts.put(6, trainAvant);
				aircraftsParts.put(7, aileGauche);
				aircraftsParts.put(8, aileDroite);
				aircraftsParts.put(9, cockpitComplet);
				aircraftsParts.put(10, radarMeteo);
				aircraftsParts.put(11, systemeFrein);
				aircraftsParts.put(12, portePassagerAvant);
				aircraftsParts.put(13, portePassagerArriere);
				aircraftsParts.put(14, siegePilote);
				aircraftsParts.put(15, siegePassager);

				// Registration of the various aircraft and their specifications
				Map<String, Object> a320 = new HashMap<>();
				a320.put("programme", "A320");
				a320.put("phase", "En service");
				a320.put("type", "Transport de passagers");
				List<Map<String, Object>> a320PiecesList = new ArrayList<Map<String, Object>>();
				a320PiecesList.add(trainAtterrissagePrincipal);
				a320PiecesList.add(siegePilote);
				a320PiecesList.add(portePassagerAvant);
				a320.put("pieces", a320PiecesList);

				Map<String, Object> a400M = new HashMap<>();
				a400M.put("programme", "A400M");
				a400M.put("phase", "En service");
				a400M.put("type", "Militaire");
				List<Map<String, Object>> a400MPiecesList = new ArrayList<Map<String, Object>>();
				a400MPiecesList.add(heliceIncurvee);
				a400MPiecesList.add(heliceIncurvee);
				a400M.put("pieces", a400MPiecesList);

				Map<String, Object> a380 = new HashMap<>();
				a380.put("programme", "A380");
				a380.put("phase", "Construction");
				a380.put("type", "Transport de passagers");
				List<Map<String, Object>> a380PiecesList = new ArrayList<Map<String, Object>>();
				a380PiecesList.add(siegePilote);
				a380PiecesList.add(siegePassager);
				a380.put("pieces", a380PiecesList);

				Map<String, Object> a300 = new HashMap<>();
				a300.put("programme", "A300");
				a300.put("phase", "Cloturé");
				a300.put("type", "Transport de passagers");
				List<Map<String, Object>> a300PiecesList = new ArrayList<Map<String, Object>>();
				a300.put("pieces", a300PiecesList);

				Map<String, Object> a321P2F = new HashMap<>();
				a321P2F.put("programme", "A321P2F");
				a321P2F.put("phase", "En service");
				a321P2F.put("type", "Frêt");
				List<Map<String, Object>> a321P2FPiecesList = new ArrayList<Map<String, Object>>();
				a321P2F.put("pieces", a321P2FPiecesList);

				Map<String, Object> acj319 = new HashMap<>();
				acj319.put("programme", "ACJ319");
				acj319.put("phase", "Conception");
				acj319.put("type", "Avion d'affaires");
				List<Map<String, Object>> aCJ319PiecesList = new ArrayList<Map<String, Object>>();
				acj319.put("pieces", aCJ319PiecesList);


				Map<String, Object> a322P2F = new HashMap<>();
				a322P2F.put("programme", "A322P2F");
				a322P2F.put("phase", "Conception");
				a322P2F.put("type", "Frêt");
				List<Map<String, Object>> a322P2FPiecesList = new ArrayList<Map<String, Object>>();
				a322P2F.put("pieces", a322P2FPiecesList);

				Map<String, Object> a390 = new HashMap<>();
				a390.put("programme", "A390");
				a390.put("phase", "Définition");
				a390.put("type", "Avion d'affaires");
				List<Map<String, Object>> a390PiecesList = new ArrayList<Map<String, Object>>();
				a390.put("pieces", a390PiecesList);


				Map<String, Object> a420M = new HashMap<>();
				a420M.put("programme", "A420M");
				a420M.put("phase", "Etude");
				a420M.put("type", "Militaire");
				List<Map<String, Object>> a420MPiecesList = new ArrayList<Map<String, Object>>();
				a420M.put("pieces", a420MPiecesList);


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
				
		//-------------------------------------------------------------------------------------------
				
		System.out.println("=========================Menu==========================");
		System.out.println("1 - Afficher la liste des avions ");
		System.out.println("2 - Afficher les avions par mot clé ( A, 320 ou A320 ");
		System.out.println("3 - Ajouter une pièce à un avion");
		System.out.println("4 - Retirer une pièce à un avion");
		System.out.println("=======================================================");

		choice = Integer.parseInt(scan.nextLine());
		
		switch (choice) {
		case 1:
			String answerForEach = QuestionToSeeAircraftsList(scan);
			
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
			//				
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
					System.out.println(planeId);

					System.out.println(planeCharacteristics.get("programme").toString());

					System.out.println(planeCharacteristics.get("type").toString());
					System.out.println(planeCharacteristics.get("phase").toString());

					System.out.println("\n");
				});
			} else {
				System.out.println("Vous avez décidé de ne pas voir la liste des avions.");
				System.out.println("Programme terminé.");
			}
			break;
			
		case 2:
			
			System.out.println("Souhaitez-vous afficher tous les avions contenant ce mot clé (par ex : A, 320 ou A320) ? ");
			keyWord = scan.nextLine();

			for (Entry<Integer, Map<String, Object>> plane : planes.entrySet()) {

				if (plane.getValue().get("programme").toString().toUpperCase().contains(keyWord.toUpperCase())) {
					System.out.println(plane.getKey());
					System.out.println(plane.getValue().get("programme"));
					System.out.println(plane.getValue().get("type"));
					System.out.println(plane.getValue().get("phase"));

					planeFound = true;
				}
			}
			if (planeFound == false) {
				System.out.println("La saisie ne permet pas l'affichage d'un avion. Aucun avion ne correspond.");
			}

			break;
		case 3:
			
			String answer;
			String planeAnswer;
			int pieceAnswer;

			do {
				System.out.println("Souhaitez vous acheter une pièce pour un avion ? ");
				answer = scan.nextLine();
			} while(!answer.equalsIgnoreCase("oui") &&
					!answer.equalsIgnoreCase("o") &&
					!answer.equalsIgnoreCase("non") &&
					!answer.equalsIgnoreCase("n"));

			if (answer.equalsIgnoreCase("oui") || answer.equalsIgnoreCase("o")) {

				System.out.println("Liste des avions : " );
				System.out.println("A320");
				System.out.println("A400M");
				System.out.println("A380");
				System.out.println("A300");
				System.out.println("A321P2F");
				System.out.println("ACJ319");
				System.out.println("A322P2F");
				System.out.println("A390");
				System.out.println("A420M");

				do {
					System.out.println("Pour quel avion ? ");
					planeAnswer = scan.nextLine();
				} while(!planeAnswer.equalsIgnoreCase("A320") &&
						!planeAnswer.equalsIgnoreCase("A400M") &&
						!planeAnswer.equalsIgnoreCase("A380") &&
						!planeAnswer.equalsIgnoreCase("A300") &&
						!planeAnswer.equalsIgnoreCase("A321P2F") &&
						!planeAnswer.equalsIgnoreCase("ACJ319") &&
						!planeAnswer.equalsIgnoreCase("A322P2F") &&
						!planeAnswer.equalsIgnoreCase("A390") &&
						!planeAnswer.equalsIgnoreCase("A420M"));

				System.out.println("Liste des pièces à choisir : " );
				System.out.println(" 1 - Moteur Gauche");
				System.out.println(" 2 - Moteur Droit");
				System.out.println(" 3 - Hélice droite");
				System.out.println(" 4 - Hélice incurvée");
				System.out.println(" 5 - Train d'atterrissage principal");
				System.out.println(" 6 - Train d'atterrissage Avant");
				System.out.println(" 7 - Aile Gauche");
				System.out.println(" 8 - Aile Droite");
				System.out.println(" 9 - Cockpit complet");
				System.out.println("10 - Radar météorologique");
				System.out.println("11 - Système de freinage");
				System.out.println("12 - Porte passager Avant");
				System.out.println("13 - Porte passager Arrière");
				System.out.println("14 - Siège pilote");
				System.out.println("15 - Siège passager");

				do{
					
					System.out.println("Quelle pièce souhaitez vous acheter pour cet avion ? ");
					pieceAnswer = Integer.parseInt(scan.nextLine());
					
				} while(pieceAnswer < 1 || pieceAnswer > 15);

				//searching for the plane in the list of planes and comparing the answer given with the plane in the list
				for (Entry<Integer, Map<String, Object>> plane : planes.entrySet()) {
					planeFound = false;
					// if plane found
					if (plane.getValue().get("programme").toString().equalsIgnoreCase(planeAnswer)) {
						planeFound = true;
						// Retrieve the list of parts for this aircraft.
						List<Map<String, Object>> piecesList = (List<Map<String, Object>>) plane.getValue().get("pieces");

						// add this piece in this aircraft list with confirmation message
						piecesList.add(aircraftsParts.get(pieceAnswer));
						System.out.println("La pièce " + aircraftsParts.get(pieceAnswer) + " est ajoutée dans la liste.");
					}
				}
				if (planeFound == false) {
					System.out.println("La saisie ne permet pas l'affichage de l'avion.");
				}
			} else {
				System.out.println("Vous ne souhaitez pas acheter de pièces pour un avion en particulier.");
			}
			break;
			
		case 4:
			
			System.out.println("Souhaitez-vous retirer une pièce de la liste des pièces de cet avion ? ");
			do {
				answer = scan.nextLine();
			} while (!answer.equalsIgnoreCase("oui") &&
					!answer.equalsIgnoreCase("o") &&
					!answer.equalsIgnoreCase("non") &&
					!answer.equalsIgnoreCase("n"));

			if(answer.equalsIgnoreCase("oui")||answer.equalsIgnoreCase("o")){

				do{
					
					System.out.println("Quelle pièce souhaitez-vous retirer pour cet avion ? ");
					pieceAnswer = Integer.parseInt(scan.nextLine());
					
				} while (pieceAnswer < 1 || pieceAnswer > 15);
			}
			break;

		default:
			
			 System.out.println("Programme terminé.");
			break;
		}
		scan.nextLine();
		scan.close();
	}

	
}