package com.entretientech.entretieninfotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EntretienInfotelApplication {

    /*
     Développer un endpoint Restfull :
     Qui prend un body {"name":"ton prenom"} et qui retourne
     un body {"responseString":"Hello ton prenom, tu es à une distance de "la valeur de ta proriété dans application.yml"}
         /!\, il faut que la réponse contienne responseString en propriété du json de la réponse

         ouvrir CMD le curl suivant doit marcher :

curl --location 'http://localhost:8080' --header 'Content-Type: application/json' --data '{"name": "My Name"}'

     * */


    public static void main(String[] args) {
        SpringApplication.run(EntretienInfotelApplication.class, args);
    }
}
