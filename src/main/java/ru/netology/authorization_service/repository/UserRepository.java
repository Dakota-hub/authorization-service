package ru.netology.authorization_service.repository;

import org.springframework.stereotype.Repository;
import ru.netology.authorization_service.model.Authorities;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    public List<Authorities> getUserAuthorities(String user, String password) {
        if ("admin".equals(user) && "123".equals(password)) {
            List<Authorities> authorities = new ArrayList<>();
            authorities.add(Authorities.READ);
            authorities.add(Authorities.WRITE);
            return authorities;
        }
        return new ArrayList<>();
    }
}