package uce.edu.ec.service;

import uce.edu.ec.domain.Vehiculo;
import uce.edu.ec.repository.VehiculoRepository;
import uce.edu.ec.representation.VehiculoRepresentation;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class VehiculoService {

    @Inject
    VehiculoRepository vehiculoRepository;

    @Transactional
    public VehiculoRepresentation crearVehiculo(VehiculoRepresentation representation) {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setChasis(representation.getChasis());
        vehiculo.setMarca(representation.getMarca());
        vehiculo.setModelo(representation.getModelo());
        vehiculo.setFechaFabricacion(representation.getFechaFabricacion());
        vehiculo.setFechaMatricula(representation.getFechaMatricula());
        
        vehiculoRepository.persist(vehiculo);
        representation.setId(vehiculo.getId());
        
        return representation;
    }

    public List<VehiculoRepresentation> obtenerTodos() {
        return vehiculoRepository.listAll()
                .stream()
                .map(this::convertirARepresentation)
                .collect(Collectors.toList());
    }

    public VehiculoRepresentation obtenerPorId(long id) {
        Optional<Vehiculo> vehiculo = vehiculoRepository.findByIdOptional(id);
        return vehiculo.map(this::convertirARepresentation).orElse(null);
    }

    @Transactional
    public VehiculoRepresentation actualizar(long id, VehiculoRepresentation representation) {
        Optional<Vehiculo> vehiculoOpt = vehiculoRepository.findByIdOptional(id);
        
        if (vehiculoOpt.isPresent()) {
            Vehiculo vehiculo = vehiculoOpt.get();
            vehiculo.setChasis(representation.getChasis());
            vehiculo.setMarca(representation.getMarca());
            vehiculo.setModelo(representation.getModelo());
            vehiculo.setFechaFabricacion(representation.getFechaFabricacion());
            vehiculo.setFechaMatricula(representation.getFechaMatricula());
            
            vehiculoRepository.persist(vehiculo);
            return convertirARepresentation(vehiculo);
        }
        
        return null;
    }

    @Transactional
    public boolean eliminar(long id) {
        return vehiculoRepository.deleteById(id);
    }

    private VehiculoRepresentation convertirARepresentation(Vehiculo vehiculo) {
        return new VehiculoRepresentation(
                vehiculo.getId(),
                vehiculo.getChasis(),
                vehiculo.getMarca(),
                vehiculo.getModelo(),
                vehiculo.getFechaFabricacion(),
                vehiculo.getFechaMatricula()
        );
    }
}
