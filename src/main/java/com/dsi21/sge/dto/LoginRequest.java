package com.dsi21.sge.dto;

import com.dsi21.sge.model.Role;

public class LoginRequest {
    private String username;
    private String password;
    private Role role;

    public String getUsername()         { return username; }
    public void   setUsername(String u) { this.username = u; }
    public String getPassword()         { return password; }
    public void   setPassword(String p) { this.password = p; }

    public void setRole(Role role) {
        this.role = role;
    }

    public Role getRole() {
        return role;
    }
}
