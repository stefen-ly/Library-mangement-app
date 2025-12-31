package src.repository;

import src.model.user.User;
import java.util.List;

public interface UserRepository {
    void save(User user);
    User findById(String id);
    List<User> findAll();
    List<User> findByRole(String role);
    void update(User user);
    void delete(String id);
    User findByEmail(String email);
}
