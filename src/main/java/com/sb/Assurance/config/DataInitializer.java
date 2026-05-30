package com.sb.Assurance.config;

import com.sb.Assurance.entities.*;
import com.sb.Assurance.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

/**
 * Initialise toutes les tables de référence au démarrage :
 *   - role        (User, Admin)
 *   - chevaux
 *   - classe
 *   - assurance   (barème véhicule privé)
 *   - taxi        (barème taxi)
 *   - commerciale (barème véhicule commercial)
 *   - agent admin (username=admin / password=admin123)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final RoleRepository      roleRepository;
    private final AgentRepository     agentRepository;
    private final ChevauxRepository   chevauxRepository;
    private final ClasseRepository    classeRepository;
    private final CalculRepository    assuranceRepository;
    private final TaxiRepository      taxiRepository;
    private final CalculComRepository commercialeRepository;
    private final PasswordEncoder     passwordEncoder;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        initRoles();
        initChevaux();
        initClasse();
        initAssurance();
        initTaxi();
        initCommerciale();
        initAdminAgent();
    }

    // ─────────────────────────────────────────────
    // 1. ROLES
    // ─────────────────────────────────────────────
    private void initRoles() {
        if (roleRepository.count() == 0) {
            roleRepository.saveAll(List.of(
                new Role(null, ERole.User),
                new Role(null, ERole.Admin)
            ));
            log.info("[Init] Rôles insérés : User, Admin");
        } else {
            log.info("[Init] Rôles déjà présents — skip");
        }
    }

    // ─────────────────────────────────────────────
    // 2. CHEVAUX  (CV / RC / RC1)
    //    CV = clé utilisée par resolveChevaux() : 2,3,5,7,11,15
    // ─────────────────────────────────────────────
    private void initChevaux() {
        if (chevauxRepository.count() == 0) {
            chevauxRepository.saveAll(List.of(
                new Chevaux(2,  60.0,  48.0),
                new Chevaux(3,  80.0,  64.0),
                new Chevaux(5,  120.0, 96.0),
                new Chevaux(7,  154.0, 123.2),
                new Chevaux(11, 198.0, 158.4),
                new Chevaux(15, 286.0, 228.8)
            ));
            log.info("[Init] Table chevaux insérée ({} lignes)", chevauxRepository.count());
        } else {
            log.info("[Init] Table chevaux déjà présente — skip");
        }
    }

    // ─────────────────────────────────────────────
    // 3. CLASSE  (IdClasse / Taux)
    // ─────────────────────────────────────────────
    private void initClasse() {
        if (classeRepository.count() == 0) {
            classeRepository.saveAll(List.of(
                new Classe(1,  1.00),
                new Classe(2,  1.10),
                new Classe(3,  1.20),
                new Classe(4,  1.30),
                new Classe(5,  1.40),
                new Classe(6,  1.50),
                new Classe(7,  1.60),
                new Classe(8,  1.70),
                new Classe(9,  1.80),
                new Classe(10, 1.90)
            ));
            log.info("[Init] Table classe insérée ({} lignes)", classeRepository.count());
        } else {
            log.info("[Init] Table classe déjà présente — skip");
        }
    }

    // ─────────────────────────────────────────────
    // 4. ASSURANCE  (barème véhicule privé)
    //    MF | AWA | Assistance | VOL  | INcen | IndAcc | PTA | BGL  | CP  | Taxe | FG   | FSSR | TBGL
    // ─────────────────────────────────────────────
    private void initAssurance() {
        if (assuranceRepository.count() == 0) {
            assuranceRepository.saveAll(List.of(
                new Assurance(1, 20, 30,  55.0,  30.0, 10, 5,  12.0, 15, 0.08, 0.04, 8,  12),
                new Assurance(2, 20, 30,  65.0,  35.0, 10, 5,  14.0, 15, 0.08, 0.04, 8,  12),
                new Assurance(3, 25, 30,  75.0,  40.0, 10, 5,  16.0, 15, 0.08, 0.04, 8,  12),
                new Assurance(4, 25, 35,  85.0,  45.0, 15, 10, 18.0, 20, 0.09, 0.05, 10, 15),
                new Assurance(5, 25, 35,  95.0,  50.0, 15, 10, 20.0, 20, 0.09, 0.05, 10, 15),
                new Assurance(6, 30, 35, 105.0,  55.0, 15, 10, 22.0, 20, 0.09, 0.05, 10, 15)
            ));
            log.info("[Init] Table assurance insérée ({} lignes)", assuranceRepository.count());
        } else {
            log.info("[Init] Table assurance déjà présente — skip");
        }
    }

    // ─────────────────────────────────────────────
    // 5. TAXI
    //    MF | Assistance | Rc    | CAS | VOL   | INcen | IndAcc | PTA | CP  | Taxe | FG   | FSSR | TBGL
    // ─────────────────────────────────────────────
    private void initTaxi() {
        if (taxiRepository.count() == 0) {
            taxiRepository.saveAll(List.of(
                new Taxi(1, 30, 180.0, 20, 55.0,  30.0, 10, 5,  15, 0.08, 0.04, 8,  12),
                new Taxi(2, 30, 210.0, 20, 65.0,  35.0, 10, 5,  15, 0.08, 0.04, 8,  12),
                new Taxi(3, 30, 240.0, 25, 75.0,  40.0, 10, 5,  15, 0.08, 0.04, 8,  12),
                new Taxi(4, 35, 270.0, 25, 85.0,  45.0, 15, 10, 20, 0.09, 0.05, 10, 15),
                new Taxi(5, 35, 300.0, 25, 95.0,  50.0, 15, 10, 20, 0.09, 0.05, 10, 15),
                new Taxi(6, 35, 330.0, 30, 105.0, 55.0, 15, 10, 20, 0.09, 0.05, 10, 15)
            ));
            log.info("[Init] Table taxi insérée ({} lignes)", taxiRepository.count());
        } else {
            log.info("[Init] Table taxi déjà présente — skip");
        }
    }

    // ─────────────────────────────────────────────
    // 6. COMMERCIALE
    //    MF | CAS | Assistance | VOL   | INcen | IndAcc | PTA | BGL  | CP  | Taxe | FG   | FSSR | TBGL
    // ─────────────────────────────────────────────
    private void initCommerciale() {
        if (commercialeRepository.count() == 0) {
            commercialeRepository.saveAll(List.of(
                new Commerciale(1, 20, 30, 55.0,  30.0, 10, 5,  12.0, 15, 0.08, 0.04, 8,  12),
                new Commerciale(2, 20, 30, 65.0,  35.0, 10, 5,  14.0, 15, 0.08, 0.04, 8,  12),
                new Commerciale(3, 25, 30, 75.0,  40.0, 10, 5,  16.0, 15, 0.08, 0.04, 8,  12),
                new Commerciale(4, 25, 35, 85.0,  45.0, 15, 10, 18.0, 20, 0.09, 0.05, 10, 15),
                new Commerciale(5, 25, 35, 95.0,  50.0, 15, 10, 20.0, 20, 0.09, 0.05, 10, 15),
                new Commerciale(6, 30, 35, 105.0, 55.0, 15, 10, 22.0, 20, 0.09, 0.05, 10, 15)
            ));
            log.info("[Init] Table commerciale insérée ({} lignes)", commercialeRepository.count());
        } else {
            log.info("[Init] Table commerciale déjà présente — skip");
        }
    }

    // ─────────────────────────────────────────────
    // 7. AGENT ADMIN PAR DÉFAUT
    //    username : admin  |  password : admin123
    //    Patch automatique si password non-BCrypt (migration)
    // ─────────────────────────────────────────────
    private static final String ADMIN_USERNAME     = "admin";
    private static final String ADMIN_RAW_PASSWORD = "admin123";

    private void initAdminAgent() {
        Role adminRole = roleRepository.findByName(ERole.Admin)
            .orElseThrow(() -> new IllegalStateException("Rôle Admin introuvable après initRoles()"));

        agentRepository.findByUsername(ADMIN_USERNAME).ifPresentOrElse(
            existing -> {
                boolean needsUpdate = false;

                if (!existing.getPassword().startsWith("$2")) {
                    existing.setPassword(passwordEncoder.encode(ADMIN_RAW_PASSWORD));
                    needsUpdate = true;
                    log.warn("[Init] Password admin en clair détecté — migration BCrypt appliquée");
                }
                boolean hasAdminRole = existing.getRoles().stream()
                    .anyMatch(r -> r.getName() == ERole.Admin);
                if (!hasAdminRole) {
                    existing.getRoles().add(adminRole);
                    needsUpdate = true;
                    log.warn("[Init] Rôle Admin manquant — corrigé");
                }
                if (existing.getActif() != 1) {
                    existing.setActif(1);
                    needsUpdate = true;
                    log.warn("[Init] Agent admin désactivé — réactivé");
                }
                if (needsUpdate) {
                    agentRepository.save(existing);
                    log.info("[Init] Agent admin mis à jour");
                } else {
                    log.info("[Init] Agent admin OK — aucune correction nécessaire");
                }
            },
            () -> {
                Agent admin = new Agent(
                    99999999L, "Admin", "System",
                    ADMIN_USERNAME, passwordEncoder.encode(ADMIN_RAW_PASSWORD)
                );
                admin.setRoles(Set.of(adminRole));
                admin.setActif(1);
                agentRepository.save(admin);
                log.info("[Init] Agent admin créé — username=admin / password=admin123");
            }
        );
    }
}
