
package com.nisum.msdomainuser.adapters.out.jpa;

import com.nisum.msdomainuser.adapters.out.jpa.entity.PhoneEntity;
import com.nisum.msdomainuser.adapters.out.jpa.entity.UserEntity;
import com.nisum.msdomainuser.domain.model.Phone;
import com.nisum.msdomainuser.domain.model.User;
import com.nisum.msdomainuser.domain.port.out.LoadUserByEmailPort;
import com.nisum.msdomainuser.domain.port.out.SaveUserPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserJpaAdapter implements SaveUserPort, LoadUserByEmailPort {

  private final SpringDataUserRepository repo;

  public UserJpaAdapter(SpringDataUserRepository repo) { this.repo = repo; }

  @Override
  public Optional<User> findByEmail(String email) {
    return repo.findByEmail(email).map(this::toDomain);
  }

  @Override
  public User save(User u) {
    var e = toEntity(u);
    e.getPhones().forEach(p -> p.setUser(e));
    var saved = repo.save(e);
    return toDomain(saved);
  }

  private UserEntity toEntity(User u) {
    var e = new UserEntity();
    e.setId(u.getId());
    e.setName(u.getName());
    e.setEmail(u.getEmail());
    e.setCreated(u.getCreated());
    e.setModified(u.getModified());
    e.setLastLogin(u.getLastLogin());
    e.setToken(u.getToken());
    e.setActive(u.isActive());
    List<PhoneEntity> ph = u.getPhones() == null ? List.of() :
            u.getPhones().stream().map(p -> {
              var pe = new PhoneEntity();
              pe.setNumber(p.number());
              pe.setCitycode(p.citycode());
              pe.setContrycode(p.contrycode());
              return pe;
            }).toList();
    e.setPhones(ph);
    return e;
  }

  private User toDomain(UserEntity e) {
    var u = new User();
    u.setId(e.getId());
    u.setName(e.getName());
    u.setEmail(e.getEmail());
    u.setCreated(e.getCreated());
    u.setModified(e.getModified());
    u.setLastLogin(e.getLastLogin());
    u.setToken(e.getToken());
    u.setActive(e.isActive());
    List<Phone> ph = e.getPhones() == null ? List.of() :
            e.getPhones().stream().map(p -> new Phone(p.getNumber(), p.getCitycode(), p.getContrycode()))
                    .toList();
    u.setPhones(ph);
    return u;
  }
}
