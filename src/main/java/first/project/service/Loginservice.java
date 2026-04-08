package first.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import first.project.model.Loginmodel;
import first.project.repository.Loginrepository;

@Service
public class Loginservice {

    @Autowired
    private Loginrepository repository;

    public String login(Loginmodel user) {
        if (user.getUsername() == null || user.getPassword() == null) {
            return "Username or Password is empty";
        }

        String username = user.getUsername().trim();
        Loginmodel existingUser = repository.findByUsernameIgnoreCase(username);

        if (existingUser == null) return "User Not Found";
        if (!existingUser.getPassword().equals(user.getPassword())) return "Invalid Password";

        return "Login Success";
    }

    public Loginmodel register(Loginmodel user) {
        // Optional: prevent duplicate usernames
        Loginmodel existing = repository.findByUsernameIgnoreCase(user.getUsername());
        if (existing != null) throw new RuntimeException("Username already exists");
        return repository.save(user);
    }
}