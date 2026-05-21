package com.mthoko.chess.model;

import com.mthoko.chess.enums.CrossCheck;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class OwnerParticulars {

    private String idNumber;
    private String issueCountry;
    private String surname;
    private String initials;
    private String email;
    private String telephoneCode;
    private String telephoneNumber;
    private CrossCheck crossCheck;
}
