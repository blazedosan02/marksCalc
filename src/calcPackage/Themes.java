package calcPackage;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.UIManager;

public class Themes {

    private final calcMainFrame calFrame;

    public Themes(calcMainFrame frame) {
        this.calFrame = frame;
    }

    private Font loadCasioFont(float size) {
        try ( java.io.InputStream is = Themes.class.getResourceAsStream("/fonts/Seven Segment.ttf")) {
            if (is == null) {
                return new Font("Arial", Font.PLAIN, Math.round(size));
            }
            Font baseFont = Font.createFont(Font.TRUETYPE_FONT, is);
            java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(baseFont);
            return baseFont.deriveFont(size);
        } catch (Exception ex) {
            return new Font("Arial", Font.PLAIN, Math.round(size));
        }
    }

    public void changeTextFieldPropertiesUI(JTextField field, int r, int g, int b, Color clr) {
        if (field == null) {
            return;
        }
        field.setOpaque(true);
        field.setBackground(new Color(r, g, b));
        field.setForeground(clr);
    }

    public void changeButtonPropertiesUI(JButton button, int bgR, int bgG, int bgB, Color fg, boolean flatFill) {

        if (button == null) {
            return;
        }

        String lafName = UIManager.getLookAndFeel() != null ? UIManager.getLookAndFeel().getName() : "";
        boolean isWindows = "Windows".equals(lafName);
        boolean isNimbus = "Nimbus".equals(lafName);
        Color bgColor = new Color(bgR, bgG, bgB);
        boolean isDarkButton = bgR <= 70 && bgG <= 70 && bgB <= 70 && Color.WHITE.equals(fg);

        button.setOpaque(true);
        button.setBackground(bgColor);
        button.setForeground(fg);
        button.setFocusPainted(false);

        if (isDarkButton) {
            button.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(95, 95, 95), 1));
            button.setBorderPainted(true);
        } else if (isWindows) {
            button.setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8));
            button.setBorderPainted(false);
        }

        if (isWindows) {
            button.setContentAreaFilled(true);
            try {
                button.setUI((javax.swing.plaf.ButtonUI) javax.swing.plaf.basic.BasicButtonUI.createUI(button));
                button.setBackground(bgColor);
                button.setForeground(fg);
            } catch (Exception ignored) {
            }
        } else if (isNimbus && flatFill) {
            button.setContentAreaFilled(false);
        } else {
            button.setContentAreaFilled(!flatFill);
        }

    }

    public void DefaultTheme() {
        String lafName = UIManager.getLookAndFeel() != null ? UIManager.getLookAndFeel().getName() : "";
        boolean isWindows = "Windows".equals(lafName);
        boolean isNimbus = "Nimbus".equals(lafName);

        // In Windows LAF, keeping accent buttons filled with their custom color prevents
        // white button text from washing out against a light native surface.
        boolean accentFlat = isNimbus && !isWindows;
        Color accentText = Color.WHITE;
        
         //Set Fonts
        calFrame.getDisplayTextField().setFont(new java.awt.Font("Arial", 0, 36));
        calFrame.getResultDisplay().setFont(new java.awt.Font("Arial", 0, 20));

        changeTextFieldPropertiesUI(calFrame.getDisplayTextField(), 255, 255, 255, Color.BLACK);
        changeTextFieldPropertiesUI(calFrame.getResultDisplay(), 255, 255, 255, Color.BLACK);

        // Top row & division accent buttons [102, 96, 255]
        changeButtonPropertiesUI(calFrame.getClearButton(), 102, 96, 255, accentText, accentFlat);
        changeButtonPropertiesUI(calFrame.getPercentButton(), 102, 96, 255, accentText, accentFlat);
        changeButtonPropertiesUI(calFrame.getDivisionButton(), 102, 96, 255, accentText, accentFlat);
        changeButtonPropertiesUI(calFrame.getBackspaceButton(), 102, 96, 255, accentText, accentFlat);

        // Operator & equals accent buttons [255, 160, 76]
        changeButtonPropertiesUI(calFrame.getTimesButton(), 255, 160, 76, accentText, accentFlat);
        changeButtonPropertiesUI(calFrame.getMinusButton(), 255, 160, 76, accentText, accentFlat);
        changeButtonPropertiesUI(calFrame.getPlusButton(), 255, 160, 76, accentText, accentFlat);
        changeButtonPropertiesUI(calFrame.getEqualsButton(), 255, 160, 76, accentText, accentFlat);

        // Digit and decimal buttons [249, 249, 249] with dark text
        changeButtonPropertiesUI(calFrame.getButton7(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getButton8(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getButton9(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getButton4(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getButton5(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getButton6(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getButton1(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getButton2(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getButton3(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getButton0(), 249, 249, 249, Color.BLACK, false);
        changeButtonPropertiesUI(calFrame.getPeriodButton(), 249, 249, 249, Color.BLACK, false);

        if (calFrame.getMainPanelCalc() != null) {
            calFrame.getMainPanelCalc().setOpaque(true);
            calFrame.getMainPanelCalc().setBackground(Color.WHITE);
        }
    }

    public void DarkTheme() {
        String lafName = UIManager.getLookAndFeel() != null ? UIManager.getLookAndFeel().getName() : "";
        boolean isNimbus = "Nimbus".equals(lafName);

        //Set Fonts
        calFrame.getDisplayTextField().setFont(new java.awt.Font("Arial", 0, 36));
        calFrame.getResultDisplay().setFont(new java.awt.Font("Arial", 0, 20));

        changeTextFieldPropertiesUI(calFrame.getDisplayTextField(), 51, 51, 51, Color.WHITE);
        changeTextFieldPropertiesUI(calFrame.getResultDisplay(), 51, 51, 51, Color.WHITE);

        // Clear [255, 102, 0] and Equals [51, 51, 255]
        changeButtonPropertiesUI(calFrame.getClearButton(), 255, 102, 0, Color.WHITE, isNimbus);
        changeButtonPropertiesUI(calFrame.getEqualsButton(), 51, 51, 255, Color.WHITE, isNimbus);

        // Operator & top-row buttons [51, 51, 51]
        changeButtonPropertiesUI(calFrame.getPercentButton(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getDivisionButton(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getBackspaceButton(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getTimesButton(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getMinusButton(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getPlusButton(), 51, 51, 51, Color.WHITE, false);

        // Digit and decimal buttons [51, 51, 51]
        changeButtonPropertiesUI(calFrame.getButton7(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton8(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton9(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton4(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton5(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton6(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton1(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton2(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton3(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton0(), 51, 51, 51, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getPeriodButton(), 51, 51, 51, Color.WHITE, false);

        if (calFrame.getMainPanelCalc() != null) {
            calFrame.getMainPanelCalc().setOpaque(true);
            calFrame.getMainPanelCalc().setBackground(new Color(51, 51, 51));
        }
    }

    public void casioTheme() {

        String lafName = UIManager.getLookAndFeel() != null ? UIManager.getLookAndFeel().getName() : "";
        boolean isNimbus = "Nimbus".equals(lafName);

        //Set Fonts
        calFrame.getDisplayTextField().setFont(new java.awt.Font("Seven Segment", 0, 40));
        calFrame.getResultDisplay().setFont(new java.awt.Font("Seven Segment", 0, 30));

        // Display fields: light blue-gray background [218, 229, 232] with black [0, 0, 0] text
        changeTextFieldPropertiesUI(calFrame.getDisplayTextField(), 215, 228, 219, Color.BLACK);
        changeTextFieldPropertiesUI(calFrame.getResultDisplay(), 215, 228, 219, Color.BLACK);

        // Clear and Backspace buttons: rose/pink [223, 158, 166]
        changeButtonPropertiesUI(calFrame.getClearButton(), 255, 114, 166, Color.WHITE, isNimbus);
        changeButtonPropertiesUI(calFrame.getBackspaceButton(), 255, 114, 166, Color.WHITE, isNimbus);

        // All other number buttons and signs: slate gray [164, 170, 186]
        changeButtonPropertiesUI(calFrame.getButton0(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton1(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton2(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton3(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton4(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton5(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton6(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton7(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton8(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getButton9(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getPeriodButton(), 164, 170, 186, Color.WHITE, false);

        changeButtonPropertiesUI(calFrame.getPercentButton(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getDivisionButton(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getTimesButton(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getMinusButton(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getPlusButton(), 164, 170, 186, Color.WHITE, false);
        changeButtonPropertiesUI(calFrame.getEqualsButton(), 164, 170, 186, Color.WHITE, isNimbus);

        if (calFrame.getMainPanelCalc() != null) {
            calFrame.getMainPanelCalc().setOpaque(true);
            calFrame.getMainPanelCalc().setBackground(new Color(72, 104, 132));
        }

    }
}
