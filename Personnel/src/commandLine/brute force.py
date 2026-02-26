import itertools
import string
import time

def brute_force_complet(cible):
    # On combine : minuscules + majuscules + chiffres + ponctuation
    caracteres = string.ascii_letters + string.digits + string.punctuation
    tentatives = 0
    debut = time.time()

    print(f"Début de l'attaque sur : {cible}")
    print(f"Jeu de caractères utilisé : {caracteres}\n")

    # On teste des longueurs de 1 à 12 caractères
    for longueur in range(1, 13):
        print(f"--- Test des combinaisons de longueur : {longueur} ---")
        
        # itertools.product génère toutes les combinaisons possibles
        for essai in itertools.product(caracteres, repeat=longueur):
            tentatives += 1
            essai_str = "".join(essai)
            
            # Comparaison
            if essai_str == cible:
                fin = time.time()
                return essai_str, tentatives, fin - debut
            
            # Optionnel : Afficher l'avancement tous les 1 000 000 d'essais
            if tentatives % 1000000 == 0:
                print(f"[Info] {tentatives} combinaisons testées...")

    return None, tentatives, 0

# --- CONFIGURATION ---
# Teste avec un mot de passe court, sinon ton PC va chauffer longtemps !
mot_de_passe_test = "AaaAaA" 

trouve, total, duree = brute_force_complet(mot_de_passe_test)

if trouve:
    print(f"\n[SUCCÈS] Mot de passe déchiffré : {trouve}")
    print(f"[STATS] Tentatives : {total}")
    print(f"[STATS] Temps : {duree:.2f} secondes")