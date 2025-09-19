package com.example.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

public class ServiceLocator {
    
    private static final Logger logger = Logger.getLogger(ServiceLocator.class.getName());
    private static ServiceLocator instance;
    private Map<Class<?>, Object> services = new ConcurrentHashMap<>();
    
    private ServiceLocator() {
        // Initialize services manually
        SimpleService simpleService = new SimpleService();
        simpleService.init();
        services.put(SimpleService.class, simpleService);
        
        logger.info("ServiceLocator initialized with manual service registry");
    }
    
    public static synchronized ServiceLocator getInstance() {
        if (instance == null) {
            instance = new ServiceLocator();
        }
        return instance;
    }
    
    @SuppressWarnings("unchecked")
    public <T> T getService(Class<T> clazz) {
        T service = (T) services.get(clazz);
        if (service == null) {
            logger.warning("Service not found for: " + clazz.getName());
        }
        return service;
    }
    
    public <T> void registerService(Class<T> clazz, T service) {
        services.put(clazz, service);
        logger.info("Registered service: " + clazz.getName());
    }
}