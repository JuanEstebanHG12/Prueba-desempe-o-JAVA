package org.example.view;

import javax.swing.JOptionPane;

public class BaseView implements View {

    protected static final String TITLE = "HotelNova";

    protected String input(String message) {
        return JOptionPane.showInputDialog(null, message, TITLE, JOptionPane.PLAIN_MESSAGE);
    }

    protected void info(String message) {
        JOptionPane.showMessageDialog(null, message, TITLE, JOptionPane.INFORMATION_MESSAGE);
    }

    protected void error(String message) {
        JOptionPane.showMessageDialog(null,message, TITLE, JOptionPane.ERROR_MESSAGE);
    }

    protected void success(String message) {
        JOptionPane.showMessageDialog(null, message, TITLE, JOptionPane.INFORMATION_MESSAGE);
    }

    protected int showOptionMenu(String message, String[] options) {
        return JOptionPane.showOptionDialog(null, message, TITLE,
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, options, options[0]);
    }

    protected boolean confirm(String message) {
        int result = JOptionPane.showConfirmDialog(null, message, TITLE,
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return result == JOptionPane.YES_OPTION;
    }

    protected int parseIntOrDefault(String value, int defaultVal) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException | NullPointerException e) {
            return defaultVal;
        }
    }
}