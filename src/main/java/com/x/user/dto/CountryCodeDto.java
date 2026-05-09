package com.x.user.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CountryCodeDto {

    private Integer id;
    private String countryCode;
    private String countryName;
    private List<UserAddressDto> addresses; 
}
