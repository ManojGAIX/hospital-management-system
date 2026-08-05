package com.hospital.dto;

import java.util.List;

public class LoginResponse {

    private String token;

    private String username;

    private String role;

    private List<String> privileges;
    
    private List<String> permissions;
    private List<String> pageLinks;


    public LoginResponse() {
    }

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public List<String> getPrivileges() {
		return privileges;
	}

	public void setPrivileges(List<String> privileges) {
		this.privileges = privileges;
	}

	public List<String> getPermissions() {
		return permissions;
	}

	public void setPermissions(List<String> permissions) {
		this.permissions = permissions;
	}

	public List<String> getPageLinks() {
		return pageLinks;
	}

	public void setPageLinks(List<String> pageLinks) {
		this.pageLinks = pageLinks;
	}

    
}