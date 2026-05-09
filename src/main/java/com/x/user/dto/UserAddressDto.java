package com.x.user.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAddressDto {

    private UUID id; 
    private String addressLine;
    private String city;
    private String countryState;
    private String country;
    private UserInfoDto userInfo;
    private CountryCodeDto countryCode;
    
}
