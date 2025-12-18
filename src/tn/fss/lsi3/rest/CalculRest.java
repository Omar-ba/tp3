package tn.fss.lsi3.rest;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/calcul")
@Produces(MediaType.APPLICATION_JSON)
public class CalculRest {

    Calculatrice calc = new Calculatrice();

    @GET
    @Path("/add")
    public Operation add(@QueryParam("a") double a,
                         @QueryParam("b") double b) {
        return new Operation(a, b, calc.addition(a, b), "addition");
    }

    @GET
    @Path("/sub")
    public Operation sub(@QueryParam("a") double a,
                         @QueryParam("b") double b) {
        return new Operation(a, b, calc.soustraction(a, b), "soustraction");
    }

    @GET
    @Path("/mul")
    public Operation mul(@QueryParam("a") double a,
                         @QueryParam("b") double b) {
        return new Operation(a, b, calc.multiplication(a, b), "multiplication");
    }

    @GET
    @Path("/div")
    public Operation div(@QueryParam("a") double a,
                         @QueryParam("b") double b) {
        return new Operation(a, b, calc.division(a, b), "division");
    }
}
