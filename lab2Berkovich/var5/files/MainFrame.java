package bsu.rfe.java.group9.lab2Berkovich.var5.files;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static java.lang.Math.*;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class MainFrame extends JFrame {

    // Размеры главного окна
    private static final int WIDTH = 600;
    private static final int HEIGHT = 480;

    // Текстовые поля ввода переменных X, Y, Z и результата
    private JTextField textFieldX;
    private JTextField textFieldY;
    private JTextField textFieldZ;
    private JTextField textFieldResult;

    // Выбор активной формулы
    private ButtonGroup radioButtonsFormula = new ButtonGroup();
    private Box hboxFormulaType = Box.createHorizontalBox();
    private int formulaId = 1;

    // Вариант B: три переменные памяти
    private Double mem1 = 0.0;
    private Double mem2 = 0.0;
    private Double mem3 = 0.0;
    private int activeMemoryId = 1;

    // Радиокнопки выбора памяти
    private ButtonGroup radioButtonsMemory = new ButtonGroup();
    private Box hboxMemoryType = Box.createHorizontalBox();

    // Текстовые метки для отображения текущего состояния ячеек памяти
    private JLabel labelMem1Val = new JLabel("0.0");
    private JLabel labelMem2Val = new JLabel("0.0");
    private JLabel labelMem3Val = new JLabel("0.0");

    // Формула №1 (трех переменных)
    public Double calculate1(Double x, Double y, Double z) {
        return (sin(y) + y * y + exp(cos(y))) * pow(log(pow(1 + z, 2) + cos(PI * pow(x, 3))), 0.25);
    }

    // Формула №2 (трех переменных)
    public Double calculate2(Double x, Double y, Double z) {
        return pow(cos(exp(x)) + log(pow(1 + y, 2)) + sqrt(exp(cos(x)) + pow(sin(PI * z),
                2)) + sqrt(1 / x) + cos(y * y), sin(z));
    }

    // Вспомогательный метод добавления радиокнопки для формул
    private void addRadioButtonFormula(String buttonName, final int formulaId) {
        JRadioButton button = new JRadioButton(buttonName);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                MainFrame.this.formulaId = formulaId;
            }
        });
        radioButtonsFormula.add(button);
        hboxFormulaType.add(button);
    }

    // Вспомогательный метод добавления радиокнопки для выбора памяти
    private void addRadioButtonMemory(String buttonName, final int memoryId) {
        JRadioButton button = new JRadioButton(buttonName);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                MainFrame.this.activeMemoryId = memoryId;
            }
        });
        radioButtonsMemory.add(button);
        hboxMemoryType.add(button);
    }

    // Обновление отображения значений памяти на панели
    private void updateMemoryLabels() {
        labelMem1Val.setText(String.format("%.4f", mem1));
        labelMem2Val.setText(String.format("%.4f", mem2));
        labelMem3Val.setText(String.format("%.4f", mem3));
    }

    public MainFrame() {
        super("Вычисление формул — Вариант B");
        this.setSize(WIDTH, HEIGHT);

        // Центрирование окна
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        this.setLocation((screenSize.width - WIDTH) / 2, (screenSize.height - HEIGHT) / 2);

        // 1. Блок выбора формулы
        hboxFormulaType.add(Box.createHorizontalGlue());
        addRadioButtonFormula("Формула 1", 1);
        hboxFormulaType.add(Box.createHorizontalStrut(10));
        addRadioButtonFormula("Формула 2", 2);
        radioButtonsFormula.getElements().nextElement().setSelected(true);
        hboxFormulaType.add(Box.createHorizontalGlue());

        // 2. Блок ввода переменных X, Y, Z
        textFieldX = new JTextField("0", 8);
        textFieldX.setMaximumSize(textFieldX.getPreferredSize());
        textFieldY = new JTextField("0", 8);
        textFieldY.setMaximumSize(textFieldY.getPreferredSize());
        textFieldZ = new JTextField("0", 8);
        textFieldZ.setMaximumSize(textFieldZ.getPreferredSize());

        Box hboxVariables = Box.createHorizontalBox();
        hboxVariables.add(Box.createHorizontalGlue());
        hboxVariables.add(new JLabel("X:"));
        hboxVariables.add(Box.createHorizontalStrut(5));
        hboxVariables.add(textFieldX);
        hboxVariables.add(Box.createHorizontalStrut(15));
        hboxVariables.add(new JLabel("Y:"));
        hboxVariables.add(Box.createHorizontalStrut(5));
        hboxVariables.add(textFieldY);
        hboxVariables.add(Box.createHorizontalStrut(15));
        hboxVariables.add(new JLabel("Z:"));
        hboxVariables.add(Box.createHorizontalStrut(5));
        hboxVariables.add(textFieldZ);
        hboxVariables.add(Box.createHorizontalGlue());

        // 3. Блок вывода результата
        textFieldResult = new JTextField("0", 15);
        textFieldResult.setMaximumSize(textFieldResult.getPreferredSize());
        textFieldResult.setEditable(false);

        Box hboxResult = Box.createHorizontalBox();
        hboxResult.add(Box.createHorizontalGlue());
        hboxResult.add(new JLabel("Результат:"));
        hboxResult.add(Box.createHorizontalStrut(10));
        hboxResult.add(textFieldResult);
        hboxResult.add(Box.createHorizontalGlue());

        // 4. Блок выбора активной ячейки памяти (Вариант B)
        hboxMemoryType.add(Box.createHorizontalGlue());
        addRadioButtonMemory("Переменная 1", 1);
        hboxMemoryType.add(Box.createHorizontalStrut(10));
        addRadioButtonMemory("Переменная 2", 2);
        hboxMemoryType.add(Box.createHorizontalStrut(10));
        addRadioButtonMemory("Переменная 3", 3);
        radioButtonsMemory.getElements().nextElement().setSelected(true);
        hboxMemoryType.add(Box.createHorizontalGlue());

        // 5. Блок отображения текущих значений памяти
        Box hboxMemoryStatus = Box.createHorizontalBox();
        hboxMemoryStatus.add(Box.createHorizontalGlue());
        hboxMemoryStatus.add(new JLabel("Память: [ mem1: "));
        hboxMemoryStatus.add(labelMem1Val);
        hboxMemoryStatus.add(new JLabel(" | mem2: "));
        hboxMemoryStatus.add(labelMem2Val);
        hboxMemoryStatus.add(new JLabel(" | mem3: "));
        hboxMemoryStatus.add(labelMem3Val);
        hboxMemoryStatus.add(new JLabel(" ]"));
        hboxMemoryStatus.add(Box.createHorizontalGlue());

        // 6. Кнопки основных вычислений
        JButton buttonCalc = new JButton("Вычислить");
        buttonCalc.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                try {
                    Double x = Double.parseDouble(textFieldX.getText());
                    Double y = Double.parseDouble(textFieldY.getText());
                    Double z = Double.parseDouble(textFieldZ.getText());
                    Double result;

                    if (formulaId == 1) {
                        result = calculate1(x, y, z);
                    } else {
                        result = calculate2(x, y, z);
                    }

                    if (Double.isNaN(result) || Double.isInfinite(result)) {
                        JOptionPane.showMessageDialog(MainFrame.this,
                                "Результат не определен (деление на ноль или логарифм <= 0)!",
                                "Ошибка вычислений", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    textFieldResult.setText(String.format("%.6f", result));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(MainFrame.this,
                            "Ошибка в формате чисел!", "Ошибочный ввод",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        JButton buttonReset = new JButton("Очистить поля");
        buttonReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                textFieldX.setText("0");
                textFieldY.setText("0");
                textFieldZ.setText("0");
                textFieldResult.setText("0");
            }
        });

        // 7. Кнопки MC и M+ (Вариант B)
        JButton buttonMC = new JButton("MC");
        buttonMC.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                switch (activeMemoryId) {
                    case 1: mem1 = 0.0; break;
                    case 2: mem2 = 0.0; break;
                    case 3: mem3 = 0.0; break;
                }
                updateMemoryLabels();
            }
        });

        JButton buttonMPlus = new JButton("M+");
        buttonMPlus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                try {
                    Double currentValue = Double.parseDouble(textFieldResult.getText().replace(',', '.'));
                    switch (activeMemoryId) {
                        case 1:
                            mem1 += currentValue;
                            textFieldResult.setText(String.format("%.6f", mem1));
                            break;
                        case 2:
                            mem2 += currentValue;
                            textFieldResult.setText(String.format("%.6f", mem2));
                            break;
                        case 3:
                            mem3 += currentValue;
                            textFieldResult.setText(String.format("%.6f", mem3));
                            break;
                    }
                    updateMemoryLabels();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(MainFrame.this,
                            "В поле результата нет корректного числа!", "Ошибка",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        // Горизонтальный контейнер для кнопок управления
        Box hboxButtons = Box.createHorizontalBox();
        hboxButtons.add(Box.createHorizontalGlue());
        hboxButtons.add(buttonCalc);
        hboxButtons.add(Box.createHorizontalStrut(10));
        hboxButtons.add(buttonReset);
        hboxButtons.add(Box.createHorizontalStrut(20));
        hboxButtons.add(buttonMC);
        hboxButtons.add(Box.createHorizontalStrut(10));
        hboxButtons.add(buttonMPlus);
        hboxButtons.add(Box.createHorizontalGlue());

        // Общая вертикальная укладка
        Box contentBox = Box.createVerticalBox();
        contentBox.add(Box.createVerticalGlue());
        contentBox.add(hboxFormulaType);
        contentBox.add(Box.createVerticalStrut(15));
        contentBox.add(hboxVariables);
        contentBox.add(Box.createVerticalStrut(15));
        contentBox.add(hboxResult);
        contentBox.add(Box.createVerticalStrut(15));
        contentBox.add(hboxMemoryType);
        contentBox.add(Box.createVerticalStrut(10));
        contentBox.add(hboxMemoryStatus);
        contentBox.add(Box.createVerticalStrut(20));
        contentBox.add(hboxButtons);
        contentBox.add(Box.createVerticalGlue());

        getContentPane().add(contentBox, BorderLayout.CENTER);
    }
}