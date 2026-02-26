package commandLine;

import static commandLineMenus.rendering.examples.util.InOut.getString;

import commandLineMenus.ListOption;
import commandLineMenus.Menu;
import commandLineMenus.Option;
import personnel.Employe;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class EmployeConsole 
{
	private Option afficher(final Employe employe)
	{
		return new Option("Afficher l'employé", "l", () -> {System.out.println(employe);});
	}

	ListOption<Employe> editerEmploye()
	{
		return (employe) -> editerEmploye(employe);		
	}

	

	Option editerEmploye(Employe employe)
	{
				Menu menu = new Menu("Gérer le compte " + employe.getNom(), "c");
				menu.add(afficher(employe));
				menu.add(changerNom(employe));
				menu.add(changerPrenom(employe));
				menu.add(changerMail(employe));
				menu.add(changerPassword(employe));
				menu.add(changerDateEmbauche(employe));
				menu.add(changerDateFinContrat(employe));
				menu.addBack("q");
				return menu;
	}

	private LocalDate readDate(String prompt, boolean allowEmpty)
	{
		DateTimeFormatter[] fmts = new DateTimeFormatter[] {
			DateTimeFormatter.ISO_LOCAL_DATE,
			DateTimeFormatter.ofPattern("dd/MM/yyyy"),
			DateTimeFormatter.ofPattern("dd-MM-yyyy")
		};
		while (true)
		{
			String s = getString(prompt).trim();
			if (s.isEmpty() && allowEmpty)
				return null;
			for (DateTimeFormatter fmt : fmts)
			{
				try
				{
					return LocalDate.parse(s, fmt);
				}
				catch (DateTimeParseException e)
				{
					// try next
				}
			}
			System.out.println("Format de date invalide. Exemples : 2023-02-01, 01/02/2023");
		}
	}
	private Option changerNom(final Employe employe)
	{
		return new Option("Changer le nom", "n", 
				() -> {employe.setNom(getString("Nouveau nom : "));}
			);
	}
	
	private Option changerPrenom(final Employe employe)
	{
		return new Option("Changer le prénom", "p", () -> {employe.setPrenom(getString("Nouveau prénom : "));});
	}
	
	private Option changerMail(final Employe employe)
	{
		return new Option("Changer le mail", "e", () -> {employe.setMail(getString("Nouveau mail : "));});
	}
	
	private Option changerPassword(final Employe employe)
	{
		return new Option("Changer le password", "x", () -> {employe.setPassword(getString("Nouveau password : "));});
	}
    
	private Option changerDateEmbauche(final Employe employe)
	{
		return new Option("Changer la date d'embauche", "d", () -> {
			try {
				LocalDate d = readDate("Nouvelle date d'embauche (YYYY-MM-DD) : ", false);
				employe.setDateEmbauche(d);
				System.out.println("Date d'embauche mise à jour.");
			} catch (IllegalArgumentException e) {
				System.out.println("Erreur : " + e.getMessage());
			}
		});
	}

	private Option changerDateFinContrat(final Employe employe)
	{
		return new Option("Changer la date de fin de contrat", "f", () -> {
			try {
				LocalDate d = readDate("Nouvelle date de fin (laisser vide pour annuler) : ", true);
				employe.setDateFinContrat(d);
				System.out.println("Date de fin de contrat mise à jour.");
			} catch (IllegalArgumentException e) {
				System.out.println("Erreur : " + e.getMessage());
			}
		});
	}
	

}
