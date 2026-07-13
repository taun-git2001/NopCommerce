package com.nopcommerce.utils;

import com.nopcommerce.constants.FrameworkConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Reads configuration values from {@code config.properties}.
 */
public final class ConfigReader {

  private static final Logger LOGGER = LogManager.getLogger(ConfigReader.class);
  private static final Properties PROPERTIES = new Properties();

  static {
    try (InputStream inputStream = ConfigReader.class.getClassLoader()
        .getResourceAsStream(FrameworkConstants.CONFIG_FILE)) {
      if (inputStream == null) {
        throw new IllegalStateException("Unable to find " + FrameworkConstants.CONFIG_FILE);
      }
      PROPERTIES.load(inputStream);
      LOGGER.info("Loaded configuration from {}", FrameworkConstants.CONFIG_FILE);
    } catch (IOException exception) {
      throw new IllegalStateException("Failed to load configuration file", exception);
    }
  }

  private ConfigReader() {
  }

  /**
   * Returns a configuration value by key.
   *
   * @param key property key
   * @return property value
   */
  public static String get(String key) {
    return PROPERTIES.getProperty(key);
  }

  /**
   * Returns a configuration value or a default when missing.
   *
   * @param key          property key
   * @param defaultValue fallback value
   * @return property value
   */
  public static String get(String key, String defaultValue) {
    return PROPERTIES.getProperty(key, defaultValue);
  }

  /**
   * Returns a boolean configuration value.
   *
   * @param key property key
   * @return parsed boolean
   */
  public static boolean getBoolean(String key) {
    return Boolean.parseBoolean(get(key));
  }

  /**
   * Returns an integer configuration value.
   *
   * @param key property key
   * @return parsed integer
   */
  public static int getInt(String key) {
    return Integer.parseInt(get(key));
  }
}
