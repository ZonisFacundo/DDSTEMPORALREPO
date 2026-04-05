package servicios.donativo.usuario;
import servicios.donativo.MedioDeContacto;

abstract class Donante extends Usuario {

        public Donante(String nombre, String direccion, String tipoDocumento, String documento, MedioDeContacto... contactos) {
                super(nombre, direccion, tipoDocumento, documento, contactos);
        }
        public void verHistorialDonaciones(){
            //TODO
        }

}
