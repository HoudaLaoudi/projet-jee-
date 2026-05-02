package org.example;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;
import org.example.config.AppConfig;
import org.example.config.WebConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class Main implements WebApplicationInitializer {

    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {
        AnnotationConfigWebApplicationContext context =
                new AnnotationConfigWebApplicationContext();
        context.register(AppConfig.class, WebConfig.class);
        context.setServletContext(servletContext);

        DispatcherServlet dispatcher = new DispatcherServlet(context);
        ServletRegistration.Dynamic servlet =
                servletContext.addServlet("dispatcher", dispatcher);

        if (servlet != null) {
            servlet.setLoadOnStartup(1);
            servlet.addMapping("/");
        }
    }
}