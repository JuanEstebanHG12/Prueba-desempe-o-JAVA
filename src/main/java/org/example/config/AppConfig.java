package org.example.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Singleton que centraliza la configuración de la app.
 * Carga database.properties y app.properties del classpath.
 */
public class AppConfig {

    private static AppConfig instance;
    private final Properties dbProps  = new Properties();

    private AppConfig() {
        load("config.properties", dbProps);
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) instance = new AppConfig();
            }
        }
        return instance;
    }

    private void load(String filename, Properties target) {
        try (InputStream is = getClass().getClassLoader()
                .getResourceAsStream(filename)) {
            if (is == null) throw new RuntimeException(
                    "No se encontró: " + filename);
            target.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Error cargando " + filename, e);
        }
    }

    // ── DB getters ──
    public String getDbUrl()      { return dbProps.getProperty("db.url"); }
    public String getDbUser()     { return dbProps.getProperty("db.user"); }
    public String getDbPassword() { return dbProps.getProperty("db.password"); }
    public String getDbDriver()   { return dbProps.getProperty("db.driver"); }
    public String getCheckIn()   { return dbProps.getProperty("horaCheckIn"); }
    public String getCheckOut()   { return dbProps.getProperty("horaCheckOut"); }
    public String getIVA()   { return dbProps.getProperty("iva"); }

}