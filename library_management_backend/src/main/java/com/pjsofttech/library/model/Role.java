package com.pjsofttech.library.model;

import lombok.Getter;

import java.util.Set;

@Getter
public enum Role {
    ADMIN(Set.of(Permissions.READ,Permissions.WRITE,Permissions.DELETE)),
    LIBRARIAN(Set.of(Permissions.READ,Permissions.WRITE)),
    MEMBER(Set.of(Permissions.READ));

    private final Set<Permissions> permissions;

    Role(Set<Permissions> permissions){
        this.permissions = permissions;
    }
}
