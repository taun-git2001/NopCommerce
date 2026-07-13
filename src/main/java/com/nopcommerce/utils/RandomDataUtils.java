package com.nopcommerce.utils;

import java.util.UUID;

/**
 * Generates random test data.
 */
public final class RandomDataUtils {

  private RandomDataUtils() {
  }

  /**
   * Generates a unique email address for registration tests.
   *
   * @return unique email
   */
  public static String generateUniqueEmail() {
    return "automation_" + UUID.randomUUID().toString().substring(0, 8) + "@mailinator.com";
  }

  /**
   * Generates a random alphabetic string.
   *
   * @param length desired length
   * @return random string
   */
  public static String generateRandomString(int length) {
    String source = UUID.randomUUID().toString().replace("-", "");
    return source.substring(0, Math.min(length, source.length()));
  }

  /**
   * Generates a random first name.
   *
   * @return first name
   */
  public static String generateFirstName() {
    return "Auto" + generateRandomString(5);
  }

  /**
   * Generates a random last name.
   *
   * @return last name
   */
  public static String generateLastName() {
    return "User" + generateRandomString(5);
  }
}
