package adivinanzas;

import java.time.Instant;

public class Adivinanza {
    private String enunciado;
    private String respuestaCorrecta;
    private Instant inicio;

    public Adivinanza (String e,String rc){
     this.enunciado=e;
     this.respuestaCorrecta=rc;
     this.inicio=null;
    }

    public String getEnunciado(){
        this.inicio=Instant.now();
        return enunciado;
    }
    public void comprobar(String respuesta){

    }
}
