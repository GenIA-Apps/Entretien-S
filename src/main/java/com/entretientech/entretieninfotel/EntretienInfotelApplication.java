package com.entretientech.entretieninfotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EntretienInfotelApplication {

    /*
        Dernier exercice sur les notions de structuration de l'application.

        Etape 1 : Récupérer le contenu de votre branche local de l'exercice 2 et refacto ce qu'il faut.

        Etape 2 :

        On a un récit dans notre backlog comme suit :

        Développer un appel dans notre api, qui recupère la distance du client en entrée en entier.
        On ne doit pas accepter de distance négative.
        On doit développer un Service qui gère la distance. Si la distance est supérieure à notre distance de propriété,
        on doit retourner une erreur Business 400, DistanceTooHighException, si elle est inférieure,
        on enregistre la distance dans la base de données.

        L'objectif n'est pas un code parfait, mais observer les choix du codeur.

        pour l'exercice :

        on simule un appel bdd avec une méthode mocké void saveUserDistance(distance)

        Se service du précédent curl pour vérifier la réponse. Naviguer sur la branche exercice_2 si le curl est perdu.
    * */


    public static void main(String[] args) {
        SpringApplication.run(EntretienInfotelApplication.class, args);
    }
}
