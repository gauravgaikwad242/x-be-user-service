package com.x.user.entity;

import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_address")
@AllArgsConstructor
@NoArgsConstructor
public class UserAddress {

    @Id
    @GeneratedValue
    @Column(name = "id", columnDefinition = "uuid DEFAULT gen_random_uuid()", updatable = false, nullable = false)
    @Getter
    private UUID id;

    @Column(name = "address_line")
    @Getter
    @Setter
    private String addressLine;

    @Column(name = "city")
    @Getter
    @Setter
    private String city;

    @Column(name = "country_state")
    @Getter
    @Setter
    private String countryState;

    @Column(name = "country")
    @Getter
    @Setter
    private String country;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_info", foreignKey = @ForeignKey(name = "fk_user_address_user"))
    @Getter
    @Setter
    private UserInfo userInfo;

    @Getter
    @Setter
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "country_code_id", foreignKey = @ForeignKey(name = "fk_user_address_country_code"))
    private CountryCode countryCode;
}

/*
 * CREATE TABLE user_address (
 * id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
 * address_line VARCHAR(300),
 * city VARCHAR(50),
 * country_state VARCHAR(50),
 * country VARCHAR(50),
 * user_info UUID,
 * 
 * -- constraint is just name of the relation, if not provided db with auto
 * generate it
 * CONSTRAINT fk_user_address_user
 * FOREIGN KEY (user_info)
 * REFERENCES user_info(id)
 * ON DELETE CASCADE
 * );
 */