package com.x.user.dto;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInfoDto {

    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String mobileNo;
    private List<UserAddressDto> userAddresses;

}
