package rbac_system.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rbac_system.entity.Role;
import rbac_system.entity.User;
import rbac_system.repository.RoleRepository;
import rbac_system.repository.UserRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserService {

	@Autowired
	private PasswordEncoder passwordEncoder;
	
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    public User saveUser(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Assign role to user
    public User assignRoleToUser(String username, String roleName) {

        User user = userRepository.findByUsername(username);

        Role role = roleRepository.findByName(roleName);

        Set<Role> roles = user.getRoles();

        if (roles == null) {
            roles = new HashSet<>();
        }

        roles.add(role);

        user.setRoles(roles);

        return userRepository.save(user);
    }
}