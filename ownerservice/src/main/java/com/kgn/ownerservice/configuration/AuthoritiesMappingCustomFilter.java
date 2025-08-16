package com.kgn.ownerservice.configuration;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.OidcUserAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.filter.GenericFilterBean;

import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
public class AuthoritiesMappingCustomFilter extends GenericFilterBean {
    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain) throws IOException, ServletException {
        log.info("AUTHMAPFILTER : filter called");

        var authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication instanceof JwtAuthenticationToken) {
            log.info("AUTHMAPFILTER : is an instance of JwtAuthenticationToken");

            var token = (JwtAuthenticationToken) authentication;
            var authorities = token.getAuthorities();
            Set<GrantedAuthority> mappedAuthorities = new HashSet<>(authorities);
            mappedAuthorities.add(new SimpleGrantedAuthority("ROLE_" + "role"));

            var jwt = token.getToken();

            if (jwt.hasClaim("realm_access")) {
                var realmAccess = jwt.getClaimAsMap("realm_access");
                var roles = (Collection<String>) realmAccess.get("roles");

                mappedAuthorities.addAll(generateAuthoritiesFromClaim(roles));
            } else {
                log.info("AUTHMAPFILTER : no realm_access claim");
            }

            var newToken = new JwtAuthenticationToken(token.getToken(), mappedAuthorities);
            SecurityContextHolder.getContext().setAuthentication(newToken);

            log.info("AUTHMAPFILTER : Set SecurityContextHolder to {}", newToken);
        } else {
            log.info("AUTHMAPFILTER : authentication is not an instance of JwtAuthenticationToken");
        }

        chain.doFilter(request, response);
    }

    Collection<GrantedAuthority> generateAuthoritiesFromClaim(Collection<String> roles) {
        return roles.stream().map(role -> new SimpleGrantedAuthority("ROLE_" + role)).collect(Collectors.toList());
    }
}
