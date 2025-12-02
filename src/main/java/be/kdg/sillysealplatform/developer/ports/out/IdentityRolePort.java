package be.kdg.sillysealplatform.developer.ports.out;

public interface IdentityRolePort {
    void assignRealmRoleToUser(String externalUserId, String roleName);
}
