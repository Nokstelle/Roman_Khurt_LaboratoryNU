
package com.roman.nuorderingsystem;

import android.content.Context;
import android.content.SharedPreferences;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class AccountStorage {

    private static final String PREF_NAME = "NU_ACCOUNT";
    private static final String SALT = "salt";
    private static final String HASH = "password_hash";
    private static final int ITERATIONS = 120000;

    private static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(
                PREF_NAME, Context.MODE_PRIVATE);
    }

    private static String hashPassword(String password, byte[] salt)
            throws Exception {

        KeySpec spec = new PBEKeySpec(
                password.toCharArray(), salt, ITERATIONS, 256);

        SecretKeyFactory factory = SecretKeyFactory.getInstance(
                "PBKDF2WithHmacSHA256");

        byte[] result = factory.generateSecret(spec).getEncoded();

        StringBuilder hex = new StringBuilder();
        for (byte b : result) {
            hex.append(String.format("%02x", b));
        }

        return hex.toString();
    }

    public static void saveAccount(
            Context context,
            String name,
            String address,
            String email,
            String contact,
            String password) throws Exception {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        String passwordHash = hashPassword(password, salt);

        StringBuilder saltHex = new StringBuilder();
        for (byte b : salt) {
            saltHex.append(String.format("%02x", b));
        }

        prefs(context).edit()
                .putString("name", name)
                .putString("address", address)
                .putString("email", email.trim().toLowerCase())
                .putString("contact", contact)
                .putString(SALT, saltHex.toString())
                .putString(HASH, passwordHash)
                .putBoolean("registered", true)
                .apply();
    }

    public static boolean login(
            Context context,
            String email,
            String password) {

        SharedPreferences p = prefs(context);

        if (!p.getBoolean("registered", false)) {
            return false;
        }

        String savedEmail = p.getString("email", "");
        String saltHex = p.getString(SALT, "");
        String savedHash = p.getString(HASH, "");

        if (!savedEmail.equalsIgnoreCase(email.trim())) {
            return false;
        }

        try {
            byte[] salt = new byte[saltHex.length() / 2];

            for (int i = 0; i < salt.length; i++) {
                salt[i] = (byte) Integer.parseInt(
                        saltHex.substring(i * 2, i * 2 + 2), 16);
            }

            String enteredHash = hashPassword(password, salt);

            return MessageDigest.isEqual(
                    enteredHash.getBytes("UTF-8"),
                    savedHash.getBytes("UTF-8"));

        } catch (Exception e) {
            return false;
        }
    }

    public static String getAccount(
            Context context, String key) {

        return prefs(context).getString(key, "");
    }
}
