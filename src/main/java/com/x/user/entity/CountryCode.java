package com.x.user.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "country_code")
@AllArgsConstructor
@NoArgsConstructor
public class CountryCode {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "country_id_seq")
    @SequenceGenerator(name = "country_id_seq",
        sequenceName = "country_id_seq",
        allocationSize = 1,
        initialValue = 100
    )
    private Integer id;

    @Getter
    @Setter
    @Column(name = "country_code", nullable = false)
    private String countryCode;

    @Getter
    @Setter
    @Column(name = "country_name", nullable = false)
    private String countryName;

    @Getter
    @Setter
    @OneToMany(mappedBy = "countryCode", fetch = FetchType.LAZY)
    private List<UserAddress> addresses;
    
}
