package com.btvn.bai4.service;

import com.btvn.bai4.entity.User;

public interface UserService {
    User changeRole(Long id, String newRole);
    User getMyInfo(String email);
}
