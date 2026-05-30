package com.sb.Assurance.service;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sb.Assurance.entities.Agent;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serial;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class UserDetailsImpl implements UserDetails {

    @Serial
    private static final long serialVersionUID = 1L;

    private final Long id;
    private final String username;

    @JsonIgnore
    private final String password;

    private final Collection<? extends GrantedAuthority> authorities;

    private UserDetailsImpl(Long id, String username, String password,
                            Collection<? extends GrantedAuthority> authorities) {
        this.id          = id;
        this.username    = username;
        this.password    = password;
        this.authorities = authorities;
    }

    public static UserDetailsImpl build(Agent agent) {
        List<GrantedAuthority> authorities = agent.getRoles().stream()
            .map(role -> (GrantedAuthority) new SimpleGrantedAuthority(role.getName().name()))
            .toList();
        return new UserDetailsImpl(agent.getId(), agent.getUsername(), agent.getPassword(), authorities);
    }

    public Long getId() { return id; }

    @Override public String getUsername()  { return username; }
    @Override public String getPassword()  { return password; }
    @Override public Collection<? extends GrantedAuthority> getAuthorities() { return authorities; }
    @Override public boolean isAccountNonExpired()    { return true; }
    @Override public boolean isAccountNonLocked()     { return true; }
    @Override public boolean isCredentialsNonExpired(){ return true; }
    @Override public boolean isEnabled()              { return true; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserDetailsImpl u)) return false;
        return Objects.equals(id, u.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}