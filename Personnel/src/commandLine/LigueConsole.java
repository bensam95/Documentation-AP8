package commandLine;

import static commandLineMenus.rendering.examples.util.InOut.getString;

import java.util.ArrayList;

import commandLineMenus.List;
import commandLineMenus.Menu;
import commandLineMenus.Option;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import personnel.*;

public class LigueConsole 
{
	private GestionPersonnel gestionPersonnel;
	private EmployeConsole employeConsole;

	public LigueConsole(GestionPersonnel gestionPersonnel, EmployeConsole employeConsole)
	{
		this.gestionPersonnel = gestionPersonnel;
		this.employeConsole = employeConsole;
	}

	Menu menuLigues()
	{
		Menu menu = new Menu("Gérer les ligues", "l");
		menu.add(afficherLigues());
		menu.add(ajouterLigue());
		menu.add(selectionnerLigue());
		menu.addBack("q");
		return menu;
	}

	private Option afficherLigues()
	{
		return new Option("Afficher les ligues", "l", () -> {System.out.println(gestionPersonnel.getLigues());});
	}

	private Option afficher(final Ligue ligue)
	{
		return new Option("Afficher la ligue", "l", 
				() -> 
				{
					System.out.println(ligue);
					System.out.println("administrée par " + ligue.getAdministrateur());
				}
		);
	}
	private Option afficherEmployes(final Ligue ligue)
	{
		return new Option("Afficher les employes", "l", () -> {System.out.println(ligue.getEmployes());});
	}

	private Option ajouterLigue()
	{
		return new Option("Ajouter une ligue", "a", () -> 
		{
			try
			{
				gestionPersonnel.addLigue(getString("nom : "));
			}
			catch(SauvegardeImpossible exception)
			{
				System.err.println("Impossible de sauvegarder cette ligue");
			}
		});
	}
	
	private Menu editerLigue(Ligue ligue)
	{
		Menu menu = new Menu("Editer " + ligue.getNom());
		menu.add(afficher(ligue));
		menu.add(gererEmployes(ligue));
		menu.add(changerNom(ligue));
		menu.add(afficherAdministrateur(ligue));
		menu.add(changerAdministrateur(ligue));
		menu.add(supprimer(ligue));
		menu.addBack("q");
		return menu;
	}

	private Option changerNom(final Ligue ligue)
	{
		return new Option("Renommer", "r", 
				() -> {ligue.setNom(getString("Nouveau nom : "));});
	}
	
	private Option afficherAdministrateur(final Ligue ligue)
	{
		return new Option("Afficher l'administrateur", "a",
				() -> {
					System.out.println("Administrateur : " + ligue.getAdministrateur().getPrenom() + " " + ligue.getAdministrateur().getNom());
				}
		);
	}
	

	private List<Ligue> selectionnerLigue()
	{
		return new List<Ligue>("Sélectionner une ligue", "e", 
				() -> new ArrayList<>(gestionPersonnel.getLigues()),
				(element) -> editerLigue(element)
				);
	}
	
	private Option ajouterEmploye(final Ligue ligue)
	{
		return new Option("ajouter un employé", "a",
				() -> 
				{
					LocalDate dateEmbauche = readDate("Date d'embauche (YYYY-MM-DD) : ", false);
					LocalDate dateFin = readDate("Date de fin de contrat (YYYY-MM-DD) (laisser vide si aucune) : ", true);
					ligue.addEmploye(getString("nom : "), 
						getString("prenom : "), getString("mail : "), 
						getString("password : "), dateEmbauche, dateFin );
				}
		);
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
					// essayer le format suivant
				}
			}
			System.out.println("Format de date invalide. Exemples acceptés : 2023-02-01, 01/02/2023, 01-02-2023");
		}
	}
	
	private Menu gererEmployes(Ligue ligue)
	{
		Menu menu = new Menu("Gérer les employés de " + ligue.getNom(), "e");
		menu.add(afficherEmployes(ligue));
		menu.add(ajouterEmploye(ligue));
		menu.add(selectionnerEmploye(ligue));  
		menu.addBack("q");
		return menu;
	}
		
	private List<Employe> selectionnerEmploye(final Ligue ligue)
	{
		return new List<Employe>("Sélectionner un employé", "e", 
				() -> new ArrayList<>(ligue.getEmployes()),
				(employe) -> menuApresSelectionEmploye(employe)
				);
	}
	
	private Menu menuApresSelectionEmploye(Employe employe)
	{
		Menu menu = new Menu("Que faire avec " + employe.getNom() + " " + employe.getPrenom() + " ?");
		menu.add(employeConsole.editerEmploye(employe));    
		menu.add(supprimerEmploye(employe));    
		menu.addBack("q");
		return menu;
	}
	
	private Option supprimerEmploye(final Employe employe)
	{
		return new Option("Supprimer cet employé", "s", 
				() -> {employe.remove();}
		);
	}

		
	private List<Employe> changerAdministrateur(final Ligue ligue)
	{
		return new List<Employe>("Changer l'administrateur", "c", 
				() -> new ArrayList<>(ligue.getEmployes()),
				(employe) -> optionChangerAdministrateur(ligue, employe)
		);
	}
	
	private Option optionChangerAdministrateur(final Ligue ligue, final Employe employe)
	{
		return new Option("Confirmer " + employe.getPrenom() + " " + employe.getNom(), "c",
				() -> {ligue.setAdministrateur(employe);}
		);
	}
	
	private Option supprimer(Ligue ligue)
	{
		return new Option("Supprimer", "d", () -> {ligue.remove();});
	}
}