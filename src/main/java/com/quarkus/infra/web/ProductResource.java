package com.quarkus.infra.web;

import com.quarkus.application.dto.CreateProductRequest;
import com.quarkus.application.dto.StandardResponse;
import com.quarkus.application.dto.UpdateProductRequest;
import com.quarkus.application.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.UUID;

@Path("/api/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {
    private final ProductService productService;

    public ProductResource(ProductService productService) {
        this.productService = productService;
    }

    @GET
    public Response getAll(
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("20") @Max(50) int size
    ){
        return Response
                .ok(StandardResponse.success(
                        productService.getAll(page, size)
                ))
                .build();
    }

    @GET @Path("/{id}")
    public Response getById(@PathParam("id") UUID id){
        return Response
                .ok(StandardResponse.success(productService.getById(id)))
                .build();
    }

    @POST
    public Response create(@Valid CreateProductRequest request){
        return Response
                .status(201)
                .entity(StandardResponse.success(productService.create(request)))
                .build();
    }

    @PATCH @Path("/{id}")
    public Response update(
            @PathParam("id") UUID id,
            @Valid UpdateProductRequest request
    ){
        return Response
                .ok(StandardResponse.success(productService.updateById(id, request)))
                .build();
    }

    @DELETE @Path("/{id}")
    public Response delete(@PathParam("id") UUID id){
        productService.deleteById(id);

        return Response.ok().build();
    }
}
