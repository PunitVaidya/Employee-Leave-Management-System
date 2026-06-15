package org.techhub.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserModel {

	private int id;
    private String name;
    private String email;
    private String password;
    private String role;
}
