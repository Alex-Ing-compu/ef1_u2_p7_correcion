package ec.edu.uce.paquete.aplication;

import java.util.List;

import ec.edu.uce.paquete.domain.model.Vehiculo;
import ec.edu.uce.paquete.domain.repository.VehiculoRepository;
import ec.edu.uce.paquete.infrastructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;

    @Auditar
    public Vehiculo consultar(Integer id){
        return this.vehiculoRepository.consultar(id);
    }

    @Auditar
    public void insertar(Vehiculo vehiculo){
        this.vehiculoRepository.insertar(vehiculo);
    }

    @Auditar
    public void eliminar(Integer id){
        this.vehiculoRepository.eliminar(id);
    }

    @Auditar
    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepository.actualizar(vehiculo);
    }

    @Auditar
    public Vehiculo buscarPorPlaca(String placa){
        return this.vehiculoRepository.buscarPorPlaca(placa);
    }

    @Auditar
    public List<Vehiculo> buscarPorPrecio(Double precio){
        return this.vehiculoRepository.buscarPorPrecio(precio);
    }

    @Auditar
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMax){
        return this.vehiculoRepository.buscarPorFiltros(marca, modelo, anioFabricacion, precioMax);
    }

}
