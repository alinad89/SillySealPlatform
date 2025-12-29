package be.kdg.sillysealplatform.developer.adapter.out.kc;

import be.kdg.sillysealplatform.developer.port.out.IdentityRolePort;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.representations.idm.RoleRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class KeycloakIdentityRoleAdapter implements IdentityRolePort {

    private final Keycloak keycloak;
    private final String realm;

    public KeycloakIdentityRoleAdapter(
            Keycloak keycloak,
            @Value("${keycloak.realm}") String realm
    ) {
        this.keycloak = keycloak;
        this.realm = realm;
    }

    private RealmResource realmResource() {
        return keycloak.realm(realm);
    }

    @Override
    public void assignRealmRoleToUser(String userId, String roleName) {
        RoleRepresentation role = realmResource()
                .roles()
                .get(roleName)
                .toRepresentation();

        realmResource()
                .users()
                .get(userId)
                .roles()
                .realmLevel()
                .add(List.of(role));
    }
}
