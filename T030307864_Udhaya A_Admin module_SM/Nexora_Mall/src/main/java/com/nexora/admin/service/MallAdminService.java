package com.nexora.admin.service;

import com.nexora.admin.entity.MallAdmin;
import com.nexora.admin.repository.MallAdminRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MallAdminService {

    private final MallAdminRepository repo;
    private final PasswordEncoder encoder;

    public MallAdminService(MallAdminRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public MallAdmin register(MallAdmin admin) {
    	if (repo.findByEmail(admin.getEmail()).isPresent())
            throw new RuntimeException("Email already exists");
    	
        admin.setPassword(encoder.encode(admin.getPassword()));
        return repo.save(admin);
    }

    public MallAdmin update(Long id, MallAdmin admin) {

        MallAdmin existing = repo.findById(id).orElseThrow();

        if (admin.getUsername() != null)
            existing.setUsername(admin.getUsername());

        if (admin.getEmail() != null)
            existing.setEmail(admin.getEmail());

        if (admin.getFullName() != null)
            existing.setFullName(admin.getFullName());

        if (admin.getPassword() != null && !admin.getPassword().isEmpty())
            existing.setPassword(encoder.encode(admin.getPassword()));

        return repo.save(existing);
    }



    public MallAdmin findByUsername(String username) {
        return repo.findByUsername(username).orElse(null);
    }
    
    public List<MallAdmin> getAll() {
        return repo.findAll();
    }
    
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
