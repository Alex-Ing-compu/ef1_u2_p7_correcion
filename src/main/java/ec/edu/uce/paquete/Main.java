package ec.edu.uce.paquete;

import ec.edu.uce.paquete.aplication.VehiculoService;
import ec.edu.uce.paquete.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{


    public static void main(String[] args){
        Quarkus.run(Main.class,args);
    }

    @Override
    public int run(String... args) throws Exception {
         System.out.println("Hola, Quarkus");   

    



        return 0;
    }

}
