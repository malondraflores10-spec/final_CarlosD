package com.alondra.proyectofinalcarlosd.data;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class PasswordHasherTest {
    @Test
    public void verifiesMatchingPassword() {
        String hash = PasswordHasher.hashPassword("admin123");

        assertTrue(PasswordHasher.verifyPassword("admin123", hash));
    }

    @Test
    public void rejectsWrongPassword() {
        String hash = PasswordHasher.hashPassword("admin123");

        assertFalse(PasswordHasher.verifyPassword("wrong-password", hash));
    }
}
