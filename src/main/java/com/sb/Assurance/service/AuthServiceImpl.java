package com.sb.Assurance.service;

import com.sb.Assurance.dto.JwtResponse;
import com.sb.Assurance.dto.LoginRequest;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.dto.SignupRequest;
import com.sb.Assurance.entities.Agent;
import com.sb.Assurance.entities.ERole;
import com.sb.Assurance.entities.Role;
import com.sb.Assurance.exception.DuplicateResourceException;
import com.sb.Assurance.exception.ResourceNotFoundException;
import com.sb.Assurance.repository.AgentRepository;
import com.sb.Assurance.repository.RoleRepository;
import com.sb.Assurance.security.jwt.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    private final AuthenticationManager authenticationManager;
    private final AgentRepository agentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @Override
    public JwtResponse login(LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        SecurityContextHolder.getContext().setAuthentication(auth);

        String jwt = jwtUtils.generateJwtToken(auth);
        UserDetailsImpl userDetails = (UserDetailsImpl) auth.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
            .map(a -> a.getAuthority())
            .toList();

        log.info("Connexion réussie — username={}", request.username());
        return new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(), roles);
    }

    @Override
    @Transactional
    public MessageResponse registerAdmin(SignupRequest request) {
        if (agentRepository.existsByUsername(request.username())) {
            throw new DuplicateResourceException("Ce nom d'utilisateur est déjà pris !");
        }
        Agent user = new Agent(
            request.cin(), request.nom(), request.prenom(),
            request.username(), passwordEncoder.encode(request.password())
        );

        Set<Role> roles = resolveRoles(request);
        user.setRoles(roles);
        user.setActif(1);
        agentRepository.save(user);
        log.info("Admin enregistré — username={}", request.username());
        return new MessageResponse(true, "Succès", "Utilisateur enregistré avec succès.");
    }

    private Set<Role> resolveRoles(SignupRequest request) {
        if (request.role() == null || request.role().isEmpty()) {
            return Set.of(findRole(ERole.User));
        }
        return request.role().stream()
            .map(r -> "Admin".equals(r) ? findRole(ERole.Admin) : findRole(ERole.User))
            .collect(java.util.stream.Collectors.toSet());
    }

    private Role findRole(ERole role) {
        return roleRepository.findByName(role)
            .orElseThrow(() -> new ResourceNotFoundException("Rôle '" + role + "' introuvable."));
    }
}
