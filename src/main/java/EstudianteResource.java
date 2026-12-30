package bo.edu.examen;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.util.List;

@Path("/estudiante")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteResource {

    @GET
    public List<Estudiante> listar() {
        return Estudiante.listAll();
    }

    @GET
    @Path("/{id}")
    public Response buscar(@PathParam("id") Long id) {
        Estudiante estudiante = Estudiante.findById(id);

        if (estudiante == null) {
            return Response.status(404).build();
        }

        return Response.ok(estudiante).build();
    }

    @POST
    @Transactional
    public Response crear(
            Estudiante estudiante,
            @Context UriInfo uriInfo) {

        estudiante.id = null;
        estudiante.persistAndFlush();

        return Response.created(
            uriInfo.getAbsolutePathBuilder()
                .path(estudiante.id.toString())
                .build()
        ).entity(estudiante).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response actualizar(
            @PathParam("id") Long id,
            Estudiante datos) {

        Estudiante estudiante = Estudiante.findById(id);

        if (estudiante == null) {
            return Response.status(404).build();
        }

        estudiante.nombres = datos.nombres;
        estudiante.apellidos = datos.apellidos;
        estudiante.ci = datos.ci;
        estudiante.correo = datos.correo;
        estudiante.carrera = datos.carrera;
        estudiante.semestre = datos.semestre;

        return Response.ok(estudiante).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response eliminar(@PathParam("id") Long id) {

        if (Estudiante.deleteById(id)) {
            return Response.noContent().build();
        }

        return Response.status(404).build();
    }
}