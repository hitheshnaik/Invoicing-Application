package in.hithesh.billingsoftware.service;

import in.hithesh.billingsoftware.io.UserRequest;
import in.hithesh.billingsoftware.io.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest request);

    String getUserRole(String email);

    List<UserResponse> readUsers();

    void deleteUser(String id);
}
