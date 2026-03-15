package com.x.user.entity;

import java.util.List;
import java.util.UUID;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_info" )
@AllArgsConstructor
@NoArgsConstructor
//TODO: WHAT IS Projection / Partial Fetch
public class UserInfo {
    
    @Id
    @GeneratedValue
    @Column(name = "id", columnDefinition = "uuid DEFAULT gen_random_uuid()", updatable = false, nullable = false)
    @Getter
    private UUID id;

    @Getter
    @Setter
    @Column(name = "email")
    private String email;
    
    @Getter
    @Setter
    @Column(name = "first_name")
    private String firstName;
    
    @Getter
    @Setter
    @Column(name = "last_name")
    private String lastName;
    
    @Column(name = "mobile_no", nullable = false)
    @Getter
    @Setter
    private String mobileNo;

    @OneToMany(mappedBy = "userInfo", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Getter
    @Setter
    private List<UserAddress> userAddresses;
    
    //private Country country;

}
