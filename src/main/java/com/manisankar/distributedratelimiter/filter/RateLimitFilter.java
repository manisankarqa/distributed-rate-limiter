package com.manisankar.distributedratelimiter.filter;

import java.io.IOException;
import com.manisankar.distributedratelimiter.entity.RateLimitConfig;
import com.manisankar.distributedratelimiter.service.RateLimitConfigService;
import com.manisankar.distributedratelimiter.dto.RateLimitResult;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.manisankar.distributedratelimiter.service.RateLimiterService;
import com.manisankar.distributedratelimiter.config.WhitelistConfig;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

	private final RateLimiterService rateLimiterService;
	private final RateLimitConfigService configService;
	private final WhitelistConfig whitelistConfig;
	
	private static final Logger logger =
	        LoggerFactory.getLogger(RateLimitFilter.class);

	public RateLimitFilter(
	        RateLimiterService rateLimiterService,
	        RateLimitConfigService configService,
	        WhitelistConfig whitelistConfig) {

	    this.rateLimiterService = rateLimiterService;
	    this.configService = configService;
	    this.whitelistConfig = whitelistConfig;
	}

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String uri = request.getRequestURI();

        if (uri.startsWith("/api/products")
                || uri.startsWith("/api/orders")) {
        	
        	String apiKey = request.getHeader("X-API-KEY");
        	System.out.println("API KEY = " + apiKey);

        	if (apiKey == null || apiKey.isBlank()) {
        		
        		if (whitelistConfig.isWhitelisted(apiKey)) {

        		    filterChain.doFilter(request, response);
        		    return;
        		}

        		logger.warn(
        		        "Unauthorized request - Missing API Key | Endpoint={} | IP={}",
        		        uri,
        		        request.getRemoteAddr());

        		response.setStatus(401);

        		response.getWriter().write(
        		        "API Key is required");

        		return;
        	}

            String clientIp = request.getRemoteAddr();

            String redisKey =
                    "rate_limit:apikey:"
                    + apiKey
                    + ":"
                    + uri;

//            boolean allowed =
//                    rateLimiterService.isAllowed(redisKey, 5, 60);
            
            RateLimitConfig config =
                    configService.getConfigByEndpoint(uri);

            if (config == null || !Boolean.TRUE.equals(config.getActive())) {

                filterChain.doFilter(request, response);
                return;
            }

            int applicableLimit = config.getRequestLimit();

            if ("premium-user".equals(apiKey)) {
                applicableLimit = config.getPremiumUserLimit();
            }

            RateLimitResult result =
                    rateLimiterService.checkLimit(
                            redisKey,
                            applicableLimit,
                            config.getTimeWindowSeconds());

            response.setHeader(
                    "X-RateLimit-Limit",
                    String.valueOf(result.getLimit()));

            response.setHeader(
                    "X-RateLimit-Remaining",
                    String.valueOf(result.getRemaining()));

            response.setHeader(
                    "X-RateLimit-Reset",
                    String.valueOf(result.getReset()));

            if (!result.isAllowed()) {

                logger.warn(
                        "Rate limit exceeded | API Key={} | Endpoint={} | IP={}",
                        apiKey,
                        uri,
                        request.getRemoteAddr());

                response.setStatus(429);

                response.getWriter().write(
                        "Too Many Requests. Try again later.");

                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}