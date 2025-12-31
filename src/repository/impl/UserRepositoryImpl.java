package src.repository.impl;

import src.model.user.User;
import src.repository.UserRepository;
import java.util.*;
import java.util.stream.Collectors;

public class UserRepositoryImpl implements UserRepository {
    private Map<String, User> users = new HashMap<>();
    
    @Override
    public void save(User user) {
        if (user != null) {
            users.put(user.getId(), user);
        }
    }
    
    @Override
    public User findById(String id) {
        return users.get(id);
    }
    
    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }
    
    @Override
    public List<User> findByRole(String role) {
        return users.values().stream()
                .filter(user -> user.getRole().equalsIgnoreCase(role))
                .collect(Collectors.toList());
    }
    
    @Override
    public void update(User user) {
        if (user != null && users.containsKey(user.getId())) {
            users.put(user.getId(), user);
        }
    }
    
    @Override
    public void delete(String id) {
        users.remove(id);
    }
    
    @Override
    public User findByEmail(String email) {
        return users.values().stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }
}
