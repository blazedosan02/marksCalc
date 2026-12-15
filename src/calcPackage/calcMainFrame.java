package calcPackage;

import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultEditorKit;
import javax.swing.text.DocumentFilter;

public class calcMainFrame extends javax.swing.JFrame {

    String basiCalculationRegex = "[-]*\\d+(\\.\\d+)?+[+-\\/*]\\d+(\\.\\d+)?+";

    private String activeTheme = "Default";

    public String getBasiCalculationRegex() {
        return basiCalculationRegex;
    }

    public void setBasiCalculationRegex(String basiCalculationRegex) {
        this.basiCalculationRegex = basiCalculationRegex;
    }

    public JButton getBackspaceButton() {
        return BackspaceButton;
    }

    public void setBackspaceButton(JButton BackspaceButton) {
        this.BackspaceButton = BackspaceButton;
    }

    public JButton getButton0() {
        return Button0;
    }

    public void setButton0(JButton Button0) {
        this.Button0 = Button0;
    }

    public JButton getButton1() {
        return Button1;
    }

    public void setButton1(JButton Button1) {
        this.Button1 = Button1;
    }

    public JButton getButton2() {
        return Button2;
    }

    public void setButton2(JButton Button2) {
        this.Button2 = Button2;
    }

    public JButton getButton3() {
        return Button3;
    }

    public void setButton3(JButton Button3) {
        this.Button3 = Button3;
    }

    public JButton getButton4() {
        return Button4;
    }

    public void setButton4(JButton Button4) {
        this.Button4 = Button4;
    }

    public JButton getButton5() {
        return Button5;
    }

    public void setButton5(JButton Button5) {
        this.Button5 = Button5;
    }

    public JButton getButton6() {
        return Button6;
    }

    public void setButton6(JButton Button6) {
        this.Button6 = Button6;
    }

    public JButton getButton7() {
        return Button7;
    }

    public void setButton7(JButton Button7) {
        this.Button7 = Button7;
    }

    public JButton getButton8() {
        return Button8;
    }

    public void setButton8(JButton Button8) {
        this.Button8 = Button8;
    }

    public JButton getButton9() {
        return Button9;
    }

    public void setButton9(JButton Button9) {
        this.Button9 = Button9;
    }

    public JButton getClearButton() {
        return ClearButton;
    }

    public void setClearButton(JButton ClearButton) {
        this.ClearButton = ClearButton;
    }

    public JButton getDivisionButton() {
        return DivisionButton;
    }

    public void setDivisionButton(JButton DivisionButton) {
        this.DivisionButton = DivisionButton;
    }

    public JButton getEqualsButton() {
        return EqualsButton;
    }

    public void setEqualsButton(JButton EqualsButton) {
        this.EqualsButton = EqualsButton;
    }

    public void setMenuBar(JMenuBar MenuBar) {
        this.MenuBar = MenuBar;
    }

    public JButton getMinusButton() {
        return MinusButton;
    }

    public void setMinusButton(JButton MinusButton) {
        this.MinusButton = MinusButton;
    }

    public JButton getPercentButton() {
        return PercentButton;
    }

    public void setPercentButton(JButton PercentButton) {
        this.PercentButton = PercentButton;
    }

    public JButton getPeriodButton() {
        return PeriodButton;
    }

    public void setPeriodButton(JButton PeriodButton) {
        this.PeriodButton = PeriodButton;
    }

    public JButton getPlusButton() {
        return PlusButton;
    }

    public void setPlusButton(JButton PlusButton) {
        this.PlusButton = PlusButton;
    }

    public JMenu getThemeMenu() {
        return ThemeMenu;
    }

    public void setThemeMenu(JMenu ThemeMenu) {
        this.ThemeMenu = ThemeMenu;
    }

    public JMenuItem getThemeOneMenu() {
        return DefaultThemeButton;
    }

    public void setThemeOneMenu(JMenuItem ThemeOneMenu) {
        this.DefaultThemeButton = ThemeOneMenu;
    }

    public JButton getTimesButton() {
        return TimesButton;
    }

    public void setTimesButton(JButton TimesButton) {
        this.TimesButton = TimesButton;
    }

    public JMenuItem getAboutMenu() {
        return aboutMenu;
    }

    public void setAboutMenu(JMenuItem aboutMenu) {
        this.aboutMenu = aboutMenu;
    }

    public JTextField getDisplayTextField() {
        return displayTextField;
    }

    public void setDisplayTextField(JTextField displayTextField) {
        this.displayTextField = displayTextField;
    }

    public JMenu getEditMenu() {
        return editMenu;
    }

    public void setEditMenu(JMenu editMenu) {
        this.editMenu = editMenu;
    }

    public JMenu getFileMenu() {
        return fileMenu;
    }

    public void setFileMenu(JMenu fileMenu) {
        this.fileMenu = fileMenu;
    }

    public JPanel getMainPanelCalc() {
        return mainPanelCalc;
    }

    public void setMainPanelCalc(JPanel mainPanelCalc) {
        this.mainPanelCalc = mainPanelCalc;
    }

    public JTextField getResultDisplay() {
        return resultDisplay;
    }

    public void setResultDisplay(JTextField resultDisplay) {
        this.resultDisplay = resultDisplay;
    }

    public calcMainFrame() {
        initComponents();

        applyLookAndFeel("Windows");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanelCalc = new javax.swing.JPanel();
        displayTextField = new javax.swing.JTextField();
        Action beep = displayTextField.getActionMap().get(DefaultEditorKit.deletePrevCharAction);
        beep.setEnabled(false);
        Button4 = new javax.swing.JButton();
        BackspaceButton = new javax.swing.JButton();
        Button7 = new javax.swing.JButton();
        Button1 = new javax.swing.JButton();
        Button0 = new javax.swing.JButton();
        ClearButton = new javax.swing.JButton();
        DivisionButton = new javax.swing.JButton();
        PercentButton = new javax.swing.JButton();
        PeriodButton = new javax.swing.JButton();
        Button5 = new javax.swing.JButton();
        Button2 = new javax.swing.JButton();
        Button8 = new javax.swing.JButton();
        TimesButton = new javax.swing.JButton();
        Button6 = new javax.swing.JButton();
        Button3 = new javax.swing.JButton();
        Button9 = new javax.swing.JButton();
        EqualsButton = new javax.swing.JButton();
        MinusButton = new javax.swing.JButton();
        PlusButton = new javax.swing.JButton();
        resultDisplay = new javax.swing.JTextField();
        MenuBar = new javax.swing.JMenuBar();
        fileMenu = new javax.swing.JMenu();
        aboutMenu = new javax.swing.JMenuItem();
        editMenu = new javax.swing.JMenu();
        ThemeMenu = new javax.swing.JMenu();
        DefaultThemeButton = new javax.swing.JMenuItem();
        DarkThemeMenu = new javax.swing.JMenuItem();
        CasioThemeMenu = new javax.swing.JMenuItem();
        LookAndFeelMenu = new javax.swing.JMenu();
        MetalMenuButton = new javax.swing.JMenuItem();
        NimbusMenuButton = new javax.swing.JMenuItem();
        WindowsMenuButton = new javax.swing.JMenuItem();
        FlatLafMenuButton = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Calc");
        setResizable(false);

        mainPanelCalc.setBackground(new java.awt.Color(66, 64, 85));

        displayTextField.setEditable(false);
        displayTextField.setBackground(new java.awt.Color(215, 228, 219));
        displayTextField.setFont(new java.awt.Font("Seven Segment", 0, 36)); // NOI18N
        displayTextField.setHorizontalAlignment(javax.swing.JTextField.TRAILING);
        displayTextField.setText("0");
        displayTextField.setBorder(null);
        displayTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                displayTextFieldKeyReleased(evt);
            }
        });

        Button4.setBackground(new java.awt.Color(164, 170, 186));
        Button4.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button4.setForeground(new java.awt.Color(255, 255, 255));
        Button4.setText("4");
        Button4.setMaximumSize(new java.awt.Dimension(60, 104));
        Button4.setMinimumSize(new java.awt.Dimension(60, 104));
        Button4.setPreferredSize(new java.awt.Dimension(60, 104));
        Button4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button4ActionPerformed(evt);
            }
        });

        BackspaceButton.setBackground(new java.awt.Color(223, 158, 166));
        BackspaceButton.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BackspaceButton.setForeground(new java.awt.Color(255, 255, 255));
        BackspaceButton.setText("←");
        BackspaceButton.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        BackspaceButton.setMaximumSize(new java.awt.Dimension(60, 104));
        BackspaceButton.setMinimumSize(new java.awt.Dimension(60, 104));
        BackspaceButton.setPreferredSize(new java.awt.Dimension(60, 104));
        BackspaceButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackspaceButtonActionPerformed(evt);
            }
        });

        Button7.setBackground(new java.awt.Color(164, 170, 186));
        Button7.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button7.setForeground(new java.awt.Color(255, 255, 255));
        Button7.setText("7");
        Button7.setMaximumSize(new java.awt.Dimension(60, 104));
        Button7.setMinimumSize(new java.awt.Dimension(60, 104));
        Button7.setPreferredSize(new java.awt.Dimension(60, 104));
        Button7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button7ActionPerformed(evt);
            }
        });

        Button1.setBackground(new java.awt.Color(51, 51, 51));
        Button1.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button1.setForeground(new java.awt.Color(255, 255, 255));
        Button1.setText("1");
        Button1.setMaximumSize(new java.awt.Dimension(60, 104));
        Button1.setMinimumSize(new java.awt.Dimension(60, 104));
        Button1.setPreferredSize(new java.awt.Dimension(60, 104));
        Button1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button1ActionPerformed(evt);
            }
        });

        Button0.setBackground(new java.awt.Color(51, 51, 51));
        Button0.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button0.setForeground(new java.awt.Color(255, 255, 255));
        Button0.setText("0");
        Button0.setMaximumSize(new java.awt.Dimension(60, 104));
        Button0.setMinimumSize(new java.awt.Dimension(60, 104));
        Button0.setPreferredSize(new java.awt.Dimension(60, 104));
        Button0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button0ActionPerformed(evt);
            }
        });

        ClearButton.setBackground(new java.awt.Color(223, 158, 166));
        ClearButton.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        ClearButton.setForeground(new java.awt.Color(255, 255, 255));
        ClearButton.setText("C");
        ClearButton.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        ClearButton.setMaximumSize(new java.awt.Dimension(60, 104));
        ClearButton.setMinimumSize(new java.awt.Dimension(60, 104));
        ClearButton.setPreferredSize(new java.awt.Dimension(60, 104));
        ClearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearButtonActionPerformed(evt);
            }
        });

        DivisionButton.setBackground(new java.awt.Color(51, 51, 51));
        DivisionButton.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        DivisionButton.setForeground(new java.awt.Color(255, 255, 255));
        DivisionButton.setText("/");
        DivisionButton.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        DivisionButton.setMaximumSize(new java.awt.Dimension(60, 104));
        DivisionButton.setMinimumSize(new java.awt.Dimension(60, 104));
        DivisionButton.setPreferredSize(new java.awt.Dimension(60, 104));
        DivisionButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DivisionButtonActionPerformed(evt);
            }
        });

        PercentButton.setBackground(new java.awt.Color(51, 51, 51));
        PercentButton.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        PercentButton.setForeground(new java.awt.Color(255, 255, 255));
        PercentButton.setText("%");
        PercentButton.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        PercentButton.setMaximumSize(new java.awt.Dimension(60, 104));
        PercentButton.setMinimumSize(new java.awt.Dimension(60, 104));
        PercentButton.setPreferredSize(new java.awt.Dimension(60, 104));
        PercentButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PercentButtonActionPerformed(evt);
            }
        });

        PeriodButton.setBackground(new java.awt.Color(51, 51, 51));
        PeriodButton.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        PeriodButton.setForeground(new java.awt.Color(255, 255, 255));
        PeriodButton.setText(".");
        PeriodButton.setMaximumSize(new java.awt.Dimension(60, 104));
        PeriodButton.setMinimumSize(new java.awt.Dimension(60, 104));
        PeriodButton.setPreferredSize(new java.awt.Dimension(60, 104));
        PeriodButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PeriodButtonActionPerformed(evt);
            }
        });

        Button5.setBackground(new java.awt.Color(51, 51, 51));
        Button5.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button5.setForeground(new java.awt.Color(255, 255, 255));
        Button5.setText("5");
        Button5.setMaximumSize(new java.awt.Dimension(60, 104));
        Button5.setMinimumSize(new java.awt.Dimension(60, 104));
        Button5.setPreferredSize(new java.awt.Dimension(60, 104));
        Button5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button5ActionPerformed(evt);
            }
        });

        Button2.setBackground(new java.awt.Color(51, 51, 51));
        Button2.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button2.setForeground(new java.awt.Color(255, 255, 255));
        Button2.setText("2");
        Button2.setMaximumSize(new java.awt.Dimension(60, 104));
        Button2.setMinimumSize(new java.awt.Dimension(60, 104));
        Button2.setPreferredSize(new java.awt.Dimension(60, 104));
        Button2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button2ActionPerformed(evt);
            }
        });

        Button8.setBackground(new java.awt.Color(164, 170, 186));
        Button8.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button8.setForeground(new java.awt.Color(255, 255, 255));
        Button8.setText("8");
        Button8.setMaximumSize(new java.awt.Dimension(60, 104));
        Button8.setMinimumSize(new java.awt.Dimension(60, 104));
        Button8.setPreferredSize(new java.awt.Dimension(60, 104));
        Button8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button8ActionPerformed(evt);
            }
        });

        TimesButton.setBackground(new java.awt.Color(51, 51, 51));
        TimesButton.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        TimesButton.setForeground(new java.awt.Color(255, 255, 255));
        TimesButton.setText("*");
        TimesButton.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        TimesButton.setMaximumSize(new java.awt.Dimension(60, 104));
        TimesButton.setMinimumSize(new java.awt.Dimension(60, 104));
        TimesButton.setPreferredSize(new java.awt.Dimension(60, 104));
        TimesButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TimesButtonActionPerformed(evt);
            }
        });

        Button6.setBackground(new java.awt.Color(51, 51, 51));
        Button6.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button6.setForeground(new java.awt.Color(255, 255, 255));
        Button6.setText("6");
        Button6.setMaximumSize(new java.awt.Dimension(60, 104));
        Button6.setMinimumSize(new java.awt.Dimension(60, 104));
        Button6.setPreferredSize(new java.awt.Dimension(60, 104));
        Button6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button6ActionPerformed(evt);
            }
        });

        Button3.setBackground(new java.awt.Color(51, 51, 51));
        Button3.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button3.setForeground(new java.awt.Color(255, 255, 255));
        Button3.setText("3");
        Button3.setMaximumSize(new java.awt.Dimension(60, 104));
        Button3.setMinimumSize(new java.awt.Dimension(60, 104));
        Button3.setPreferredSize(new java.awt.Dimension(60, 104));
        Button3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button3ActionPerformed(evt);
            }
        });

        Button9.setBackground(new java.awt.Color(164, 170, 186));
        Button9.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Button9.setForeground(new java.awt.Color(255, 255, 255));
        Button9.setText("9");
        Button9.setMaximumSize(new java.awt.Dimension(60, 104));
        Button9.setMinimumSize(new java.awt.Dimension(60, 104));
        Button9.setPreferredSize(new java.awt.Dimension(60, 104));
        Button9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Button9ActionPerformed(evt);
            }
        });

        EqualsButton.setBackground(new java.awt.Color(51, 51, 255));
        EqualsButton.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        EqualsButton.setForeground(new java.awt.Color(255, 255, 255));
        EqualsButton.setText("=");
        EqualsButton.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        EqualsButton.setBorderPainted(false);
        EqualsButton.setMaximumSize(new java.awt.Dimension(60, 104));
        EqualsButton.setMinimumSize(new java.awt.Dimension(60, 104));
        EqualsButton.setOpaque(true);
        EqualsButton.setPreferredSize(new java.awt.Dimension(60, 104));
        EqualsButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EqualsButtonActionPerformed(evt);
            }
        });

        MinusButton.setBackground(new java.awt.Color(51, 51, 51));
        MinusButton.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        MinusButton.setForeground(new java.awt.Color(255, 255, 255));
        MinusButton.setText("-");
        MinusButton.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        MinusButton.setMaximumSize(new java.awt.Dimension(60, 104));
        MinusButton.setMinimumSize(new java.awt.Dimension(60, 104));
        MinusButton.setPreferredSize(new java.awt.Dimension(60, 104));
        MinusButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MinusButtonActionPerformed(evt);
            }
        });

        PlusButton.setBackground(new java.awt.Color(51, 51, 51));
        PlusButton.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        PlusButton.setForeground(new java.awt.Color(255, 255, 255));
        PlusButton.setText("+");
        PlusButton.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        PlusButton.setMaximumSize(new java.awt.Dimension(60, 104));
        PlusButton.setMinimumSize(new java.awt.Dimension(60, 104));
        PlusButton.setPreferredSize(new java.awt.Dimension(60, 104));
        PlusButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PlusButtonActionPerformed(evt);
            }
        });

        resultDisplay.setEditable(false);
        resultDisplay.setBackground(new java.awt.Color(215, 228, 219));
        resultDisplay.setFont(new java.awt.Font("Seven Segment", 0, 20)); // NOI18N
        resultDisplay.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        resultDisplay.setBorder(null);

        javax.swing.GroupLayout mainPanelCalcLayout = new javax.swing.GroupLayout(mainPanelCalc);
        mainPanelCalc.setLayout(mainPanelCalcLayout);
        mainPanelCalcLayout.setHorizontalGroup(
            mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelCalcLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(displayTextField, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, mainPanelCalcLayout.createSequentialGroup()
                        .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(mainPanelCalcLayout.createSequentialGroup()
                                .addComponent(Button4, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Button5, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(mainPanelCalcLayout.createSequentialGroup()
                                .addComponent(Button7, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Button8, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelCalcLayout.createSequentialGroup()
                                .addComponent(ClearButton, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(PercentButton, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(mainPanelCalcLayout.createSequentialGroup()
                                .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(Button9, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(Button6, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(TimesButton, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                                    .addComponent(MinusButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(mainPanelCalcLayout.createSequentialGroup()
                                .addComponent(DivisionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(BackspaceButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, mainPanelCalcLayout.createSequentialGroup()
                        .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(mainPanelCalcLayout.createSequentialGroup()
                                .addComponent(Button0, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(PeriodButton, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(mainPanelCalcLayout.createSequentialGroup()
                                .addComponent(Button1, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Button2, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Button3, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(PlusButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(EqualsButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(resultDisplay))
                .addContainerGap())
        );
        mainPanelCalcLayout.setVerticalGroup(
            mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelCalcLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(displayTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(resultDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, 58, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BackspaceButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(PercentButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(DivisionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(ClearButton, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Button7, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Button8, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Button9, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TimesButton, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Button4, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Button5, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Button6, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(MinusButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Button2, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(Button3, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(PlusButton, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Button1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(mainPanelCalcLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Button0, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PeriodButton, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EqualsButton, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        fileMenu.setText("File");

        aboutMenu.setText("About");
        aboutMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aboutMenuActionPerformed(evt);
            }
        });
        fileMenu.add(aboutMenu);

        MenuBar.add(fileMenu);

        editMenu.setText("Edit");

        ThemeMenu.setText("Theme");

        DefaultThemeButton.setText("Homework (Default)");
        DefaultThemeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DefaultThemeButtonActionPerformed(evt);
            }
        });
        ThemeMenu.add(DefaultThemeButton);

        DarkThemeMenu.setText("Dark");
        DarkThemeMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DarkThemeMenuActionPerformed(evt);
            }
        });
        ThemeMenu.add(DarkThemeMenu);

        CasioThemeMenu.setText("Casio");
        CasioThemeMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CasioThemeMenuActionPerformed(evt);
            }
        });
        ThemeMenu.add(CasioThemeMenu);

        editMenu.add(ThemeMenu);

        LookAndFeelMenu.setText("Look And Feel");

        MetalMenuButton.setText("Metal");
        MetalMenuButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MetalMenuButtonActionPerformed(evt);
            }
        });
        LookAndFeelMenu.add(MetalMenuButton);

        NimbusMenuButton.setText("Nimbus");
        NimbusMenuButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NimbusMenuButtonActionPerformed(evt);
            }
        });
        LookAndFeelMenu.add(NimbusMenuButton);

        WindowsMenuButton.setText("Windows");
        WindowsMenuButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                WindowsMenuButtonActionPerformed(evt);
            }
        });
        LookAndFeelMenu.add(WindowsMenuButton);

        FlatLafMenuButton.setText("FlatLafLight");
        LookAndFeelMenu.add(FlatLafMenuButton);

        editMenu.add(LookAndFeelMenu);

        MenuBar.add(editMenu);

        setJMenuBar(MenuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanelCalc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanelCalc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void Button1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button1ActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "1");

        performCalculationButton("");

        displayTextField.requestFocus();

    }//GEN-LAST:event_Button1ActionPerformed


    private void Button2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button2ActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "2");

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_Button2ActionPerformed

    private void Button3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button3ActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "3");

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_Button3ActionPerformed

    private void Button4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button4ActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "4");

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_Button4ActionPerformed

    private void Button5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button5ActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "5");

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_Button5ActionPerformed

    private void Button7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button7ActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "7");

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_Button7ActionPerformed

    private void Button8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button8ActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "8");

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_Button8ActionPerformed

    private void Button9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button9ActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "9");

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_Button9ActionPerformed

    private void Button0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button0ActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "0");

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_Button0ActionPerformed

    private void PeriodButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PeriodButtonActionPerformed

        if (displayTextField.getText().replace(",", "").equals("0")) {
            setFormattedDisplay("0.");
        } else {
            setFormattedDisplay(getTextFieldEntry() + ".");
        }

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_PeriodButtonActionPerformed

    private void displayTextFieldKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_displayTextFieldKeyReleased

        createFilteredField(displayTextField);

        getKeyDisplay(evt);

        String plainText = displayTextField.getText().replace(",", "");
        if (plainText.matches(basiCalculationRegex)) {
            Calculate(false);
        }

    }//GEN-LAST:event_displayTextFieldKeyReleased

    private void Button6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Button6ActionPerformed
        setFormattedDisplay(getTextFieldEntry() + "6");

        performCalculationButton("");

        displayTextField.requestFocus();
    }//GEN-LAST:event_Button6ActionPerformed

    private void PlusButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PlusButtonActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "+");

        performCalculationButton("+");

        displayTextField.requestFocus();


    }//GEN-LAST:event_PlusButtonActionPerformed

    private void MinusButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MinusButtonActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "-");

        performCalculationButton("-");

        displayTextField.requestFocus();
    }//GEN-LAST:event_MinusButtonActionPerformed

    private void TimesButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TimesButtonActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "*");

        performCalculationButton("*");

        displayTextField.requestFocus();
    }//GEN-LAST:event_TimesButtonActionPerformed

    private void DivisionButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DivisionButtonActionPerformed

        setFormattedDisplay(getTextFieldEntry() + "/");

        performCalculationButton("/");

        displayTextField.requestFocus();
    }//GEN-LAST:event_DivisionButtonActionPerformed

    private void EqualsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EqualsButtonActionPerformed

        //The previous validation prevents the equals key from setting to blank if no operation is made
        if (!displayTextField.getText().equals("") && !resultDisplay.getText().equals("")) {
            String unformattedString = resultDisplay.getText().replace(",", "");
            setFormattedDisplay(unformattedString);
            resultDisplay.setText("");
        }
        displayTextField.requestFocus();

    }//GEN-LAST:event_EqualsButtonActionPerformed

    private void ClearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearButtonActionPerformed

        setFormattedDisplay("0");
        resultDisplay.setText("");
        displayTextField.requestFocus();

    }//GEN-LAST:event_ClearButtonActionPerformed

    private void aboutMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aboutMenuActionPerformed

        JOptionPane.showInternalMessageDialog(null, "Marco Lecona 2024-2025", "Program By", 1);

    }//GEN-LAST:event_aboutMenuActionPerformed

    private void PercentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PercentButtonActionPerformed

        createFilteredField(displayTextField);

        String plainText = displayTextField.getText().replace(",", "");
        if (plainText.matches(basiCalculationRegex)) {
            Calculate(true);
        }

    }//GEN-LAST:event_PercentButtonActionPerformed

    private void BackspaceButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackspaceButtonActionPerformed

        String currentText = getTextFieldEntry();

        if (!currentText.isEmpty()) {
            String updatedText = currentText.substring(0, currentText.length() - 1);
            setFormattedDisplay(updatedText.isEmpty() ? "0" : updatedText);
            resultDisplay.setText("");
        }

        performCalculationButton("");
        displayTextField.requestFocus();

    }//GEN-LAST:event_BackspaceButtonActionPerformed


    private void DefaultThemeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DefaultThemeButtonActionPerformed

        Themes themes = new Themes(this);
        themes.DefaultTheme();


    }//GEN-LAST:event_DefaultThemeButtonActionPerformed

    private void DarkThemeMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DarkThemeMenuActionPerformed

        Themes themes = new Themes(this);
        themes.DarkTheme();

    }//GEN-LAST:event_DarkThemeMenuActionPerformed

    private void MetalMenuButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MetalMenuButtonActionPerformed

        applyLookAndFeel("Metal");

    }//GEN-LAST:event_MetalMenuButtonActionPerformed

    private void NimbusMenuButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NimbusMenuButtonActionPerformed

        applyLookAndFeel("Nimbus");
    }//GEN-LAST:event_NimbusMenuButtonActionPerformed

    private void WindowsMenuButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_WindowsMenuButtonActionPerformed

        SwingUtilities.updateComponentTreeUI(this);
        applyLookAndFeel("Windows");

    }//GEN-LAST:event_WindowsMenuButtonActionPerformed

    private void CasioThemeMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CasioThemeMenuActionPerformed

        Themes themes = new Themes(this);
        themes.casioTheme();
    }//GEN-LAST:event_CasioThemeMenuActionPerformed

    public void Calculate(boolean isPercentage) {

        String input = displayTextField.getText().replace(",", "");
        char[] inputArray = input.toCharArray();

        BigDecimal operand1 = null;
        BigDecimal operand2 = null;
        char operator = ' ';
        StringBuilder currentNumber = new StringBuilder();

        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);

        boolean negativeNumber = true;

        for (char c : inputArray) {

            if (Character.isDigit(c) || c == '.' || (c == '-' && negativeNumber)) {

                currentNumber.append(c);

                negativeNumber = false;

            } else {

                if (operand1 == null) {

                    operand1 = processNumber(currentNumber.toString());

                } else {

                    operand2 = processNumber(currentNumber.toString());
                }

                operator = c;
                currentNumber.setLength(0); // Reset for the next number
            }
        }

        if (operand2 == null && currentNumber.length() > 0) {

            operand2 = processNumber(currentNumber.toString());
        }

        if (isPercentage) {

            //Validation if the percentage button is pressed, the operands will be procesed accordingly
            List<BigDecimal> getPercentageNumbers = percentageCalculation(operand1, operand2, operator);

            operand1 = getPercentageNumbers.get(0);
            operand2 = getPercentageNumbers.get(1);
        }

        BigDecimal result = new BigDecimal("0.0");

        switch (operator) {
            case '+' ->
                result = operand1.add(operand2);
            case '-' ->
                result = operand1.subtract(operand2);
            case '*' ->
                result = operand1.multiply(operand2);
            case '/' -> {
                //Check if there is a period after the 0
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    resultDisplay.setText("Undefined");
                    return;
                }
                result = operand1.divide(operand2, 2, RoundingMode.HALF_DOWN);
            }

        }

        resultDisplay.setText(numberFormat.format(result));

    }

    public List<BigDecimal> percentageCalculation(BigDecimal operand1, BigDecimal operand2, char operator) {

        List<BigDecimal> numberList = new ArrayList<>();

        BigDecimal oneHundred = new BigDecimal("100");
        //This method takes the two operands previosly separated and gives the values for posterior calculation of the percentage
        operand2 = operand2.divide(oneHundred);

        //Validation if the percentage is multiplied or divided, does not require the following calculation
        if (!(operator == '*' || operator == '/')) {

            operand2 = operand1.multiply(operand2);
        }

        numberList.add(operand1);

        numberList.add(operand2);

        return numberList;
    }

    public static BigDecimal processNumber(String input) {
        try {

            BigDecimal output = new BigDecimal(input);

            BigInteger outputInteger = null;

            if (input.contains(".")) {
                return output;
            } else {
                return output = new BigDecimal(outputInteger = output.toBigInteger());
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format: " + input);
        }
    }

    public String getTextFieldEntry() {

        String currentText = displayTextField.getText().replace(",", "");
        if (currentText.equals("0")) {
            return "";
        }
        return currentText;
    }

    public void getKeyDisplay(KeyEvent evt) {

        char keyChar = evt.getKeyChar();
        int keyCode = evt.getKeyCode();
        String displayText = displayTextField.getText().replace(",", "");
        String resultText = resultDisplay.getText().replace(",", "");

        // Handle Enter
        if (keyChar == KeyEvent.VK_ENTER) {
            if (!displayText.isEmpty() && !resultText.isEmpty()) {
                setFormattedDisplay(resultText);
                resultDisplay.setText("");
            }
            return;
        }

        // Handle Ctrl+V (Paste)
        if (evt.isControlDown() && keyCode == KeyEvent.VK_V) {
            handlePaste();
            return;
        }

        // Handle basic operators
        if ("+-*/".indexOf(keyChar) >= 0) {
            if (!resultText.isEmpty()) {
                setFormattedDisplay(resultText);
            }
            setFormattedDisplay(getTextFieldEntry() + keyChar);
            return;
        }

        // Handle decimal
        if (keyChar == '.' && "0".equals(displayText)) {
            setFormattedDisplay("0.");
            return;
        }

        // Handle backspace
        if (keyChar == KeyEvent.VK_BACK_SPACE) {
            handleBackspace(displayText);
            return;
        }

        // Default case (append key)
        setFormattedDisplay(getTextFieldEntry() + keyChar);
    }

    private void handlePaste() {

        setFormattedDisplay(getTextFieldEntry());
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            String data = (String) clipboard.getData(DataFlavor.stringFlavor);
            if (data != null) {
                String plainCurrent = displayTextField.getText().replace(",", "");
                setFormattedDisplay(plainCurrent + data.replace(",", "").trim());
            }
        } catch (UnsupportedFlavorException | IOException ex) {
            ex.printStackTrace();
        }
    }

    private void handleBackspace(String text) {

        String plainText = text.replace(",", "");
        if (!plainText.isEmpty() && !"0".equals(plainText)) {
            String updated = plainText.substring(0, plainText.length() - 1);
            setFormattedDisplay(updated.isEmpty() ? "0" : updated);
            resultDisplay.setText("");
        }
    }

    public void moveResultToDisplayButton(String operatorButton) {

        if ("+-*/".contains(operatorButton) && !operatorButton.equals("")) {
            if (!resultDisplay.getText().equals("")) {
                String cleanedResult = resultDisplay.getText().replace(",", "");
                setFormattedDisplay(cleanedResult + operatorButton);
            }
        }

    }

    public void createFilteredField(JTextField field) {
        AbstractDocument document = (AbstractDocument) field.getDocument();
        int maxCharacters = 50;
        document.setDocumentFilter(new DocumentFilter() {
            @Override
            public void replace(DocumentFilter.FilterBypass fb, int offs, int length, String str, AttributeSet a) throws BadLocationException {
                String currentText = fb.getDocument().getText(0, fb.getDocument().getLength());
                StringBuilder text = new StringBuilder(currentText);
                text.replace(offs, offs + length, str);  // Simulate the new text after replacement

                if (isValidExpression(text.toString())) {
                    if (text.length() <= maxCharacters) {
                        super.replace(fb, offs, length, str, a);
                    } else {
                        Toolkit.getDefaultToolkit().beep();
                    }
                } else {
                    Toolkit.getDefaultToolkit().beep();
                }
            }

            @Override
            public void insertString(DocumentFilter.FilterBypass fb, int offs, String str, AttributeSet a) throws BadLocationException {
                replace(fb, offs, 0, str, a);
            }

            private boolean isValidExpression(String text) {
                return text.matches("(([0-9,]+(\\.[0-9]*)?)|([+\\-*/]))*")
                        && !text.matches(".*[+\\-*/]{2,}.*") // No consecutive operators
                        && !text.matches(".*\\d*\\.\\d*\\..*") // No multiple periods in one number
                        && !text.matches("^[+\\*/].*") // No leading operator
                        && !text.matches(".*\\.[+\\-*/].*"); // Period must be followed by a digit
            }
        });
    }

    public void performCalculationButton(String operatorButton) {

        createFilteredField(displayTextField);

        moveResultToDisplayButton(operatorButton);

        String plainText = displayTextField.getText().replace(",", "");
        if (plainText.matches(basiCalculationRegex)) {
            Calculate(false);
        }
    }

    private String formatDisplayWithCommas(String expr) {
        if (expr == null || expr.isEmpty()) {
            return "0";
        }

        NumberFormat intFormatter = NumberFormat.getIntegerInstance(Locale.US);
        StringBuilder out = new StringBuilder();
        StringBuilder token = new StringBuilder();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            boolean unaryMinus = (c == '-') && (i == 0 || "+-*/".indexOf(expr.charAt(i - 1)) >= 0);

            if (Character.isDigit(c) || c == '.' || unaryMinus) {
                token.append(c);
            } else {
                if (token.length() > 0) {
                    out.append(formatSingleNumber(token.toString(), intFormatter));
                    token.setLength(0);
                }
                out.append(c);
            }
        }

        if (token.length() > 0) {
            out.append(formatSingleNumber(token.toString(), intFormatter));
        }

        return out.toString();
    }

    private String formatSingleNumber(String token, NumberFormat intFormatter) {
        if ("-".equals(token)) {
            return "-";
        }

        boolean neg = token.startsWith("-");
        String body = neg ? token.substring(1) : token;
        int dot = body.indexOf('.');
        String intPart = (dot >= 0) ? body.substring(0, dot) : body;
        String decPart = (dot >= 0) ? body.substring(dot + 1) : null;

        String formattedInt = intPart;
        if (!intPart.isEmpty()) {
            try {
                formattedInt = intFormatter.format(new BigInteger(intPart));
            } catch (NumberFormatException ignored) {
                formattedInt = intPart;
            }
        }

        StringBuilder sb = new StringBuilder();
        if (neg) {
            sb.append('-');
        }
        sb.append(formattedInt);
        if (dot >= 0) {
            sb.append('.').append(decPart);
        }
        return sb.toString();
    }

    private void setFormattedDisplay(String rawExpr) {
        String clean = (rawExpr == null || rawExpr.isEmpty()) ? "0" : rawExpr.replace(",", "");
        displayTextField.setText(formatDisplayWithCommas(clean));
    }

    private void applyLookAndFeel(String lafName) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if (lafName.equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    javax.swing.SwingUtilities.updateComponentTreeUI(this);

                    // Re-apply active theme after LAF change so colors/text contrast stay intact
                    Themes themes = new Themes(this);
                    if ("Dark".equals(activeTheme)) {
                        themes.DarkTheme();
                    } else {
                        themes.DefaultTheme();
                    }

                    // Keep display fields borderless/clean after LAF switch
                    displayTextField.setBorder(null);
                    resultDisplay.setBorder(null);

                    this.pack();
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException
                | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(calcMainFrame.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Metal".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(calcMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(calcMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(calcMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(calcMainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new calcMainFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BackspaceButton;
    private javax.swing.JButton Button0;
    private javax.swing.JButton Button1;
    private javax.swing.JButton Button2;
    private javax.swing.JButton Button3;
    private javax.swing.JButton Button4;
    private javax.swing.JButton Button5;
    private javax.swing.JButton Button6;
    private javax.swing.JButton Button7;
    private javax.swing.JButton Button8;
    private javax.swing.JButton Button9;
    private javax.swing.JMenuItem CasioThemeMenu;
    private javax.swing.JButton ClearButton;
    private javax.swing.JMenuItem DarkThemeMenu;
    private javax.swing.JMenuItem DefaultThemeButton;
    private javax.swing.JButton DivisionButton;
    private javax.swing.JButton EqualsButton;
    private javax.swing.JMenuItem FlatLafMenuButton;
    private javax.swing.JMenu LookAndFeelMenu;
    private javax.swing.JMenuBar MenuBar;
    private javax.swing.JMenuItem MetalMenuButton;
    private javax.swing.JButton MinusButton;
    private javax.swing.JMenuItem NimbusMenuButton;
    private javax.swing.JButton PercentButton;
    private javax.swing.JButton PeriodButton;
    private javax.swing.JButton PlusButton;
    private javax.swing.JMenu ThemeMenu;
    private javax.swing.JButton TimesButton;
    private javax.swing.JMenuItem WindowsMenuButton;
    private javax.swing.JMenuItem aboutMenu;
    private javax.swing.JTextField displayTextField;
    private javax.swing.JMenu editMenu;
    private javax.swing.JMenu fileMenu;
    private javax.swing.JPanel mainPanelCalc;
    private javax.swing.JTextField resultDisplay;
    // End of variables declaration//GEN-END:variables
}
