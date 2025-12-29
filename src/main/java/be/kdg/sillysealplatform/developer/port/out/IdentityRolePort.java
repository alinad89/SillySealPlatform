package be.kdg.sillysealplatform.developer.port.out;

public interface IdentityRolePort {
    void assignRealmRoleToUser(String externalUserId, String roleName);
}
