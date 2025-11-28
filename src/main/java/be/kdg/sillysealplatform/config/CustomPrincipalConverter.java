package be.kdg.sillysealplatform.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;

public class CustomPrincipalConverter implements Converter<Jwt, AbstractAuthenticationToken> {
    private final Converter<Jwt, Collection<GrantedAuthority>> authoritiesConverter;

    public CustomPrincipalConverter(Converter<Jwt, Collection<GrantedAuthority>> authoritiesConverter) {
        this.authoritiesConverter = authoritiesConverter;
    }

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        Collection<GrantedAuthority> authorities = authoritiesConverter.convert(jwt);
        if (authorities == null) {
            authorities = Collections.emptyList();
        }

        CustomPrincipal principal = new CustomPrincipal(
                jwt.getClaimAsString("sub"),
                authorities.stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toUnmodifiableSet()),
                jwt.getClaimAsString("email"),
                jwt.getClaimAsString("preferred_username")
        );

        var auth = new UsernamePasswordAuthenticationToken(principal, jwt.getTokenValue(), authorities);
        auth.setDetails(jwt);
        return auth;
    }
}
