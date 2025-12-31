package com.nexora.admin.service.controller;

import com.nexora.admin.entity.MallAdmin;
import com.nexora.admin.service.MallAdminService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class MallAdminController {

    private final MallAdminService service;

    public MallAdminController(MallAdminService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public MallAdmin register(@RequestBody MallAdmin admin) {
        return service.register(admin);
    }

    @PutMapping("/update/{id}")
    public MallAdmin update(@PathVariable Long id, @RequestBody MallAdmin admin) {
        return service.update(id, admin);
    }
    @GetMapping("/all")
    public List<MallAdmin> getAllAdmins() {
        return service.getAll();
    }
    
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Admin data is deleted successfully";
    }
}
