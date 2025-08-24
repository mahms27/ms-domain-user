
package com.nisum.msdomainuser.adapters.out.jpa.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;

@Entity
@Table(name="users")
public class UserEntity {
  @Id
  @Column(columnDefinition="uuid")
  private UUID id;
  private String name;
  @Column(unique = true, nullable = false)
  private String email;
  private Instant created;
  private Instant modified;
  private Instant lastLogin;
  @Column(length = 2000)
  private String token;
  private boolean active;

  @OneToMany(mappedBy="user", cascade=CascadeType.ALL, orphanRemoval=true, fetch=FetchType.EAGER)
  private List<PhoneEntity> phones = new ArrayList<>();

  public UUID getId() { return id; }
  public void setId(UUID id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }
  public Instant getCreated() { return created; }
  public void setCreated(Instant created) { this.created = created; }
  public Instant getModified() { return modified; }
  public void setModified(Instant modified) { this.modified = modified; }
  public Instant getLastLogin() { return lastLogin; }
  public void setLastLogin(Instant lastLogin) { this.lastLogin = lastLogin; }
  public String getToken() { return token; }
  public void setToken(String token) { this.token = token; }
  public boolean isActive() { return active; }
  public void setActive(boolean active) { this.active = active; }
  public List<PhoneEntity> getPhones() { return phones; }
  public void setPhones(List<PhoneEntity> phones) { this.phones = phones; }
}
