package com.example.security.filter;

import com.example.security.utils.JwtUtils;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class AuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;
    private final String BEARER="Bearer ";

    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws IOException, ServletException {

        String authheader=request.getHeader("Authorization");

        if(authheader!=null && authheader.startsWith(BEARER)){
            try{
                String token=authheader.substring(BEARER.length());
                String email=jwtUtils.ExtractSubject(token);

                if(email!=null && SecurityContextHolder.getContext().getAuthentication()==null){
                    UsernamePasswordAuthenticationToken authenticationToken=
                            new UsernamePasswordAuthenticationToken(email,null,null);

                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            }
            catch (JwtException e){
                FillResponseWithException(response);
                return;
            } catch (Exception e) {
                response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
                response.setContentType("application/json");
                response.getWriter().write("""
                        {
                            "status":500,
                            "message":"Internal server error"
                        }""");
                return;
            }
        }

        filterChain.doFilter(request,response);
    }

    public void FillResponseWithException(HttpServletResponse response) throws IOException{
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json");
        response.getWriter().write("""
                {
                    "status":401,
                    "message":"UnAuthorized request"
                }""");
    }
}
