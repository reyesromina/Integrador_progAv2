package com.undec.persistence.crud;

import com.undec.persistence.entity.UserData;
import model.UserStatus;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface UserRepositoryCrud extends CrudRepository<UserData, Long> {

    List<UserData> findByStatus(UserStatus status);
    boolean existsByEmail(String email);

}