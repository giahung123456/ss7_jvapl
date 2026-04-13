package com.example.btvnss6.config;
import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.lang.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInit extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Nullable
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[0];
    }

    @Nullable
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{WebConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[] {"/"};

    }
    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {

        long maxFileSize = 2 * 1024 * 1024;
        long maxRequestSize = 2 * 1024 * 1024;
        int fileSizeThreshold = 0;

        MultipartConfigElement multipartConfigElement = new MultipartConfigElement(
                null,
                maxFileSize,
                maxRequestSize,
                fileSizeThreshold
        );
        registration.setMultipartConfig(multipartConfigElement);
    }


}