package dev.platon.orderflow.services;

import dev.platon.orderflow.models.Client;
import dev.platon.orderflow.repositories.ClientRepository;
import lombok.Builder;
import lombok.Getter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class CustomUserDetailService implements UserDetailsService {
    private final ClientRepository clientRepository;

    public CustomUserDetailService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Client client = this.clientRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("No client found"));

        return CustomUserDetail.builder()
                .clientId(client.getId())
                .username(client.getUserName())
                .password(client.getUserPass())
                .role(client.getRole().getRoleName())
                .build();
    }

    @Builder
    public static class CustomUserDetail implements UserDetails, CredentialsContainer {
        @Getter
        private final Integer clientId;
        private final String username;
        @Getter
        private final String email;
        private String password;
        @Getter
        private final String role;
        private final Collection<? extends GrantedAuthority> authorities;

        public CustomUserDetail(Integer clientId, String username, String email, String password, String role, Collection<? extends GrantedAuthority> authorities) {
            this.clientId = clientId;
            this.username = username;
            this.email = email;
            this.password = password;
            this.role = role;
            this.authorities = authorities;
        }

        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
            return authorities;
        }

        @Override
        public @Nullable String getPassword() {
            return password;
        }

        @Override
        public String getUsername() {
            return username;
        }

        @Override
        public boolean isAccountNonExpired() {
            return UserDetails.super.isAccountNonExpired();
        }

        @Override
        public boolean isAccountNonLocked() {
            return UserDetails.super.isAccountNonLocked();
        }

        @Override
        public boolean isCredentialsNonExpired() {
            return UserDetails.super.isCredentialsNonExpired();
        }

        @Override
        public boolean isEnabled() {
            return UserDetails.super.isEnabled();
        }

        @Override
        public void eraseCredentials() {
            this.password = null;
        }
    }
}
