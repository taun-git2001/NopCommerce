package com.nopcommerce.utils;

/**
 * Lightweight assertion helpers for page-object verifications without a test-framework dependency.
 */
public final class AssertUtils {

  private AssertUtils() {
  }

  /**
   * Asserts that a condition is true.
   *
   * @param condition evaluated condition
   * @param message   failure message
   */
  public static void assertTrue(boolean condition, String message) {
    if (!condition) {
      throw new AssertionError(message);
    }
  }
}
