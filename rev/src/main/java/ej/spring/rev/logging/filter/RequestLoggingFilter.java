package ej.spring.rev.logging.filter;

import java.io.IOException;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger logger =
            LoggerFactory.getLogger(RequestLoggingFilter.class);

    private static final String TRACE_ID = "traceId";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

                  Long start = System.currentTimeMillis();
        try {

          
            String traceId = UUID.randomUUID().toString().substring(0, 8);

            MDC.put(TRACE_ID, traceId);
            MDC.put("method", request.getMethod());
            MDC.put("uri", request.getRequestURI());

            logger.info("Incoming request {} {}",
                    request.getMethod(),
                    request.getRequestURI())
                    ;


            filterChain.doFilter(request, response);

        
            

        } finally {


                Long duration = System.currentTimeMillis() - start;
                MDC.put("status",String.valueOf(response.getStatus()));
                MDC.put("duration", String.valueOf(duration));
               String message = "Request completed";

            int status = response.getStatus();

            if (status >= 500) {
                logger.error(message);
            } else if (status >= 400) {
                logger.warn(message);
            } else {
                logger.info(message);
            }

            MDC.clear();
        }
    }
}