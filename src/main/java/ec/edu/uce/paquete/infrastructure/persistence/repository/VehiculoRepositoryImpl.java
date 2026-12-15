package ec.edu.uce.paquete.infrastructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.paquete.domain.model.Vehiculo;
import ec.edu.uce.paquete.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository{

    @Inject
    private EntityManager entityManager;

    
    @Override
    public void insertar(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Vehiculo consultar(Integer id) {
        return this.entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void eliminar(Integer id) {
        
        this.entityManager.remove(this.entityManager.find(Vehiculo.class, id));
    }

    
    @Override
    public Vehiculo buscarPorPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("select v from Vehiculo v where v.placa = :placa", Vehiculo.class);
        query.setParameter("placa", placa);
        return query.getSingleResult();
    }

    @Override
    public List<Vehiculo> buscarPorPrecio(Double precio) {
        TypedQuery<Vehiculo> query = this.entityManager.createNamedQuery("Vehiculo.buscarPrecioSuperior", Vehiculo.class);
        query.setParameter("precio", precio);
        return query.getResultList();
    }

    @Override
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMax) {
        CriteriaBuilder criteriaBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> criteriaQuery = criteriaBuilder.createQuery(Vehiculo.class);

        Root<Vehiculo> entidad = criteriaQuery.from(Vehiculo.class);

        List<Predicate> predicados = new ArrayList<>();

        if (marca != null ) {
            Predicate condicionMarca = criteriaBuilder.equal(entidad.get("marca"), marca);
            predicados.add(condicionMarca);
        }
    
        if (modelo != null) {
            Predicate condicionModelo = criteriaBuilder.like(entidad.get("modelo"), "%" + modelo + "%");
            predicados.add(condicionModelo);
        }
        
        if (anioFabricacion != null) {
            Predicate condicionAnioFabricacion = criteriaBuilder.equal(entidad.get("anioFabricacion"), anioFabricacion);
            predicados.add(condicionAnioFabricacion);
        }
        

        if (precioMax != null) {
            Predicate condicionPrecioMax = criteriaBuilder.lessThanOrEqualTo(entidad.get("precio"), precioMax);
            predicados.add(condicionPrecioMax);
        }

        criteriaQuery.select(entidad).where(predicados);

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(criteriaQuery);
        return query.getResultList();

    }

    
}
