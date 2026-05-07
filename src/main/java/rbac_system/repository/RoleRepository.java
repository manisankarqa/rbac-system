package rbac_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rbac_system.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Role findByName(String name);
}