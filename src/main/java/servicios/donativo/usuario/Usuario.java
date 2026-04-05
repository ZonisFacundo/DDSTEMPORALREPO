package servicios.donativo.usuario;


import servicios.donativo.MedioDeContacto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

abstract class Usuario {


    String nombre;
    String direccion;
    String tipoDocumento;
    String NumeroDocumento;
    List<MedioDeContacto> MediosDeContacto = new ArrayList<>();

    public Usuario(String nombre, String direccion, String tipoDocumento, String Documento, MedioDeContacto... contactos) {

        this.nombre = nombre;
        this.direccion = direccion;
        this.tipoDocumento = tipoDocumento;
        this.NumeroDocumento = Documento;
        if (contactos.length == 0){
            System.out.println("ERROR, FALTA MEDIO DE CONTACTO");
        }
        this.MediosDeContacto.addAll(Arrays.asList(contactos));

    }


    public void registrarse(){
        //TODO
    }

    public void iniciarSesion(){
        //TODO
    }
}

