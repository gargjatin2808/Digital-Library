package org.jatin.Digital_Library.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student
{
    private int id;
    private String name;
    private String email;
    private Address address;
    private String mobileNo;
    private String dob;
    private StudentStatus studentStatus;
    Date createdOn;
    Date updatedOn;
}
