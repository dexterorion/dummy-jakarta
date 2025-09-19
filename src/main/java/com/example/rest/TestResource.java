package com.example.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import com.example.service.ServiceLocator;
import com.example.service.SimpleService;

import java.util.logging.Logger;

@Path("/test")
public class TestResource {
    
    private static final Logger logger = Logger.getLogger(TestResource.class.getName());
    
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response test(@QueryParam("name") String name) {
        
        logger.info("TestResource called");
        
        try {
            // Use manual service locator instead of CDI
            // ServiceLocator locator = ServiceLocator.getInstance();
            SimpleService service = ServiceLocator.getInstance().getService(SimpleService.class);
            
            if (service == null) {
                return Response.status(500)
                    .entity("{\"error\": \"Service not found\"}")
                    .build();
            }
            
            String greeting = service.greet(name != null ? name : "World");
            
            String json = String.format(
                "{\"status\": \"success\", \"message\": \"%s\", \"service\": \"working\"}", 
                greeting
            );
            
            return Response.ok(json).build();
            
        } catch (Exception e) {
            logger.severe("Error in TestResource: " + e.getMessage());
            e.printStackTrace();
            
            String errorJson = String.format(
                "{\"status\": \"error\", \"message\": \"%s\"}", 
                e.getMessage()
            );
            
            return Response.status(500).entity(errorJson).build();
        }
    }
    
    @GET
    @Path("/health")
    @Produces(MediaType.APPLICATION_JSON)
    public Response health() {
        return Response.ok("{\"status\": \"healthy\", \"cdi\": \"not_used\"}").build();
    }
}