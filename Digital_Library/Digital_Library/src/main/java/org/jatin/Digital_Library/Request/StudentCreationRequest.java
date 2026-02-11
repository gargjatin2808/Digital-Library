package org.jatin.Digital_Library.Request;

import jakarta.validation.constraints.NotNull;
import org.jatin.Digital_Library.model.Address;

public class StudentCreationRequest {

    @NotNull
    String name;
    @NotNull
    String email;
    @NotNull
    String mobileNo;
    @NotNull
    Address address;
    @ValidAge
    String dob;
}
