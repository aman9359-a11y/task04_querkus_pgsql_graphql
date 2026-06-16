package com.demo.graphql;

import com.demo.entity.User;
import com.demo.service.UserService;
import jakarta.inject.Inject;
import org.eclipse.microprofile.graphql.*;

import java.util.List;

@GraphQLApi
public class UserGraphQL {

    @Inject
    UserService service;

    @Query("getUsers")
    public List<User> getUsers() {
        return service.getAll();
    }

    @Mutation("createUser")
    public User createUser(UserInput input) {

        User user = new User();
        user.name = input.name;
        user.email = input.email;

        return service.create(user);
    }

    @Query("getUserById")
    public User getUserById(@Name("id") long id) {
        return service.getById(id);
    }
}