package com.indivaragroup.exception.validation.employee;

import java.math.BigDecimal;

/*
        5.  * validasi untuk karyawan baru
            * Validasi name apabila kosong Minimal char adalah 5 char
            * validasi Umur tidak boleh dibawah 20, tidak boleh lebih dari 35
            * Validasi Umur apabila role yang dilamar java dev tidak boleh dibawa 20 tahun
            * Validasi role yang dilamar tidak boleh kosong

*/

public class EmployeeException extends RuntimeException {
    public static final String MSG_NAME_SHORT = "Name must be at least 5 characters.";
    public static final String MSG_AGE_INVALID = "Age must be between 20 and 35.";
    public static final String MSG_ROLE_EMPTY = "Role cannot be empty.";
    public static final String MSG_JAVA_DEV_AGE = "Java Developer must be at least 20 years old.";
    public EmployeeException(String message) {
        super(message);
    }
}
