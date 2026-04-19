package com.entretientech.entretieninfotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EntretienInfotelApplication {

    /*
    *   Je veux au démarrage de l'application un log qui affiche l'ensemble de mes propriété application.yml
    *   Mes propriétés : valeur de la variable url, localisation, distance
    *   toutes présentes dans le fichier application.yml
    *
    * */


    public static void main(String[] args) {
        SpringApplication.run(EntretienInfotelApplication.class, args);
    }
}
