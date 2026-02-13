package uce.edu.ec.resource;

import uce.edu.ec.representation.VehiculoRepresentation;
import uce.edu.ec.service.VehiculoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/vehiculos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VehiculoResource {

    @Inject
    VehiculoService vehiculoService;

    @GET
    public Response obtenerTodos() {
        try {
            List<VehiculoRepresentation> vehiculos = vehiculoService.obtenerTodos();
            return Response.ok(vehiculos).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al obtener vehículos: " + e.getMessage())
                    .build();
        }
    }

    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") long id) {
        try {
            VehiculoRepresentation vehiculo = vehiculoService.obtenerPorId(id);
            if (vehiculo != null) {
                return Response.ok(vehiculo).build();
            }
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Vehículo no encontrado")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al obtener vehículo: " + e.getMessage())
                    .build();
        }
    }

    @POST
    public Response crear(VehiculoRepresentation representation) {
        try {
            VehiculoRepresentation vehiculoCreado = vehiculoService.crearVehiculo(representation);
            return Response.status(Response.Status.CREATED)
                    .entity(vehiculoCreado)
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al crear vehículo: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") long id, VehiculoRepresentation representation) {
        try {
            VehiculoRepresentation vehiculoActualizado = vehiculoService.actualizar(id, representation);
            if (vehiculoActualizado != null) {
                return Response.ok(vehiculoActualizado).build();
            }
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Vehículo no encontrado")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al actualizar vehículo: " + e.getMessage())
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") long id) {
        try {
            if (vehiculoService.eliminar(id)) {
                return Response.noContent().build();
            }
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Vehículo no encontrado")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Error al eliminar vehículo: " + e.getMessage())
                    .build();
        }
    }
}
