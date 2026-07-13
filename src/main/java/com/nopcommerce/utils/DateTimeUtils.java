package com.nopcommerce.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Date and time helper methods.
 */
public final class DateTimeUtils {

  private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
  private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

  private DateTimeUtils() {
  }

  /**
   * Returns the current date-time as a formatted string.
   *
   * @return formatted date-time
   */
  public static String getCurrentDateTime() {
    return LocalDateTime.now().format(DATE_TIME_FORMATTER);
  }

  /**
   * Returns the current date as a formatted string.
   *
   * @return formatted date
   */
  public static String getCurrentDate() {
    return LocalDate.now().format(DATE_FORMATTER);
  }
}
