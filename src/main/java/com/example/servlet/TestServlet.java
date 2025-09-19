package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.example.service.ServiceLocator;
import com.example.service.SimpleService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

@WebServlet(name = "TestServlet", urlPatterns = {"/servlet"}, loadOnStartup = 1)
public class TestServlet extends HttpServlet {
    
    private static final Logger logger = Logger.getLogger(TestServlet.class.getName());
    private SimpleService simpleService;
    
    @Override
    public void init() throws ServletException {
        super.init();
        logger.info("=== TestServlet Initialization ===");
        
        // Manual service lookup instead of @Inject
        // ServiceLocator locator = ServiceLocator.getInstance();
        simpleService = ServiceLocator.getInstance().getService(SimpleService.class);
        
        if (simpleService != null) {
            logger.info("SimpleService obtained successfully: " + simpleService.getMessage());
        } else {
            logger.warning("SimpleService lookup failed!");
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Servlet Test</title></head><body>");
        out.println("<h1>Servlet Test Results</h1>");
        
        // Test manual service lookup
        try {
            ServiceLocator locator = ServiceLocator.getInstance();
            out.println("<p><strong>✅ ServiceLocator:</strong> " + locator.getClass().getName() + "</p>");
            
            if (simpleService != null) {
                String name = request.getParameter("name");
                if (name == null) name = "Servlet User";
                
                out.println("<p><strong>✅ Service Lookup:</strong> Working</p>");
                out.println("<p><strong>Message:</strong> " + simpleService.greet(name) + "</p>");
            } else {
                out.println("<p><strong>❌ Service Lookup:</strong> Failed</p>");
            }
            
        } catch (Exception e) {
            out.println("<p><strong>❌ Error:</strong> " + e.getMessage() + "</p>");
            e.printStackTrace();
        }
        
        out.println("<hr>");
        out.println("<p><strong>Comparison:</strong></p>");
        out.println("<ul>");
        out.println("<li><a href='/servlet?name=ServletTest'>Test Servlet with parameter</a></li>");
        out.println("<li><a href='/api/test?name=RestTest'>Test REST endpoint</a></li>");
        out.println("<li><a href='/'>Home</a></li>");
        out.println("</ul>");
        
        out.println("<h2>How this works:</h2>");
        out.println("<ul>");
        out.println("<li>Manual service lookup in <code>init()</code> method</li>");
        out.println("<li>No <code>@Inject</code> annotations</li>");
        out.println("<li>ServiceLocator pattern instead of CDI</li>");
        out.println("<li>Same services used by both servlet and REST endpoints</li>");
        out.println("</ul>");
        
        out.println("</body></html>");
    }
}