package src.controller;

import src.model.user.*;
import src.repository.impl.UserRepositoryImpl;
import java.util.List;

public class UserController {
    private UserRepositoryImpl userRepository;
    
    public UserController() {
        this.userRepository = new UserRepositoryImpl();
    }
    
    public String addMember(String id, String name, String email, String phone, String address) {
        try {
            Member member = new Member(id, name, email, phone, address);
            userRepository.save(member);
            return "Member added successfully. ID: " + member.getId();
        } catch (Exception e) {
            return "Error adding member: " + e.getMessage();
        }
    }
    
    public String addLibrarian(String id, String name, String email, String phone, String address) {
        try {
            Librarian librarian = new Librarian(id, name, email, phone, address);
            userRepository.save(librarian);
            return "Librarian added successfully. ID: " + librarian.getId();
        } catch (Exception e) {
            return "Error adding librarian: " + e.getMessage();
        }
    }
    
    public String addAdmin(String id, String name, String email, String phone, String address) {
        try {
            Admin admin = new Admin(id, name, email, phone, address);
            userRepository.save(admin);
            return "Admin added successfully. ID: " + admin.getId();
        } catch (Exception e) {
            return "Error adding admin: " + e.getMessage();
        }
    }
    
    public User getUser(String id) {
        return userRepository.findById(id);
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public List<User> getUsersByRole(String role) {
        return userRepository.findByRole(role);
    }
}
