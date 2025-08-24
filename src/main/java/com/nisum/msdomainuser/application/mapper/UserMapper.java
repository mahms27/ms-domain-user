package com.nisum.msdomainuser.application.mapper;

import com.nisum.msdomainuser.application.dto.PhoneRequest;   // 👈 usa el record top-level
import com.nisum.msdomainuser.application.dto.UserResponse;
import com.nisum.msdomainuser.domain.model.Phone;
import com.nisum.msdomainuser.domain.model.User;

import java.util.List;

public final class UserMapper {
    private UserMapper(){}

    public static List<Phone> toDomainPhones(List<PhoneRequest> list) {
        if (list == null) {
            return List.of();
        }
        return list.stream()
                .map(p -> new Phone(p.number(), p.citycode(), p.countrycode())) // 👈 usa countrycode()
                .toList();
    }

    public static UserResponse toResponse(User u){
        return new UserResponse(
                u.getId(), u.getName(), u.getEmail(),
                u.getCreated(), u.getModified(), u.getLastLogin(),
                u.getToken(), u.isActive()
        );
    }
}
