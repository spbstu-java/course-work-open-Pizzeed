import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;
import lab1.FlyStrategy;
import lab1.Hero;
import lab1.RideStrategy;
import lab1.TeleportStrategy;
import lab1.WalkStrategy;
import lab3.Translator;

public class Main {

  public static void main(String[] args) {
    JFrame f = new JFrame("Курсовой проект");
    JTabbedPane tabbedPane = new JTabbedPane();

    JPanel lab1Panel = new JPanel();
    JPanel lab2Panel = new JPanel();
    JPanel lab3Panel = new JPanel();
    JPanel lab4Panel = new JPanel();
    tabbedPane.addTab("Lab1", lab1Panel);
    tabbedPane.addTab("Lab2", lab2Panel);
    tabbedPane.addTab("Lab3", lab3Panel);
    tabbedPane.addTab("Lab4", lab4Panel);

    // Lab1
    Hero hero = new Hero();
    FlyStrategy flyStrategy = new FlyStrategy();
    TeleportStrategy teleportStrategy = new TeleportStrategy();
    RideStrategy rideStrategy = new RideStrategy();
    WalkStrategy walkStrategy = new WalkStrategy();

    lab1Panel.setLayout(new BoxLayout(lab1Panel, BoxLayout.Y_AXIS));

    JLabel modeLabel = new JLabel("");
    JLabel stateLabel = new JLabel(hero.toString());
    JSpinner xSpinner = new JSpinner();
    JSpinner ySpinner = new JSpinner();

    JPanel horPanel1 = new JPanel();
    JPanel horPanel2 = new JPanel();

    JButton btn1 = new JButton("Fly");
    JButton btn2 = new JButton("Teleport");
    JButton btn3 = new JButton("Ride");
    JButton btn4 = new JButton("Walk");
    JButton btn5 = new JButton("Move");

    horPanel1.add(btn1);
    horPanel1.add(btn2);
    horPanel1.add(btn3);
    horPanel1.add(btn4);

    horPanel2.add(xSpinner);
    horPanel2.add(ySpinner);
    horPanel2.add(btn5);

    lab1Panel.add(horPanel1);
    lab1Panel.add(horPanel2);
    lab1Panel.add(modeLabel);
    lab1Panel.add(stateLabel);

    btn1.addActionListener(
        e -> {
          hero.setMoveStrategy(flyStrategy);
          modeLabel.setText("The Hero decides to fly high above the clouds\n");
          stateLabel.setText(hero.toString());
        });
    btn2.addActionListener(
        e -> {
          hero.setMoveStrategy(teleportStrategy);
          modeLabel.setText("The Hero decides to cast a teleportation spell\n");
          stateLabel.setText(hero.toString());
        });
    btn3.addActionListener(
        e -> {
          hero.setMoveStrategy(rideStrategy);
          modeLabel.setText("The Hero decides to sit on his noble steed\n");
          stateLabel.setText(hero.toString());
        });
    btn4.addActionListener(
        e -> {
          hero.setMoveStrategy(walkStrategy);
          modeLabel.setText("The Hero decides to walk\n");
          stateLabel.setText(hero.toString());
        });
    btn5.addActionListener(
        e -> {
          hero.move(
              new Hero.Position((Integer) xSpinner.getValue(), (Integer) ySpinner.getValue()));
          stateLabel.setText(hero.toString());
        });

    // Lab2
    JTextField classField = new JTextField("lab2.TestClass");
    JButton runButton = new JButton("Run");
    JTextArea output = new JTextArea(20, 60);

    output.setEditable(false);
    JScrollPane scroll = new JScrollPane(output);

    JPanel top = new JPanel();
    top.add(new JLabel("Class:"));
    top.add(classField);
    top.add(runButton);

    runButton.addActionListener(
        e -> {
          output.setText("");

          ByteArrayOutputStream buffer = new ByteArrayOutputStream();
          PrintStream ps = new PrintStream(buffer);
          PrintStream oldOut = System.out;
          PrintStream oldErr = System.err;

          System.setOut(ps);
          System.setErr(ps);

          try {
            Class<?> clazz = Class.forName(classField.getText());
            lab2.TestClass.runTests(clazz);
          } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
          } finally {
            System.setOut(oldOut);
            System.setErr(oldErr);
          }

          output.setText(buffer.toString());
        });

    lab2Panel.setLayout(new BoxLayout(lab2Panel, BoxLayout.Y_AXIS));
    lab2Panel.add(top);
    lab2Panel.add(scroll);

    // Lab3
    lab3.Translator t = new Translator();
    JButton loadDict = new JButton("Load Dictionary");

    loadDict.addActionListener(
        e -> {
          JFileChooser fileChooser = new JFileChooser();
          int result = fileChooser.showOpenDialog(null);
          if (result == JFileChooser.APPROVE_OPTION) {
            try {
              t.loadDictionary(fileChooser.getSelectedFile().getAbsolutePath());
              JOptionPane.showMessageDialog(null, "Dictionary loaded successfully!");
            } catch (Exception ex) {
              JOptionPane.showMessageDialog(
                  null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
          }
        });

    JTextArea input = new JTextArea(5, 40);
    input.setText("My dog look forward to take off from New York.");
    JTextArea tlOutput = new JTextArea(5, 40);
    tlOutput.setEditable(false);

    JButton translate = new JButton("Translate");
    translate.addActionListener(e -> tlOutput.setText(t.translate(input.getText())));

    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

    panel.add(loadDict);
    panel.add(Box.createVerticalStrut(8));
    panel.add(new JLabel("Input:"));
    panel.add(new JScrollPane(input));
    panel.add(Box.createVerticalStrut(8));
    panel.add(translate);
    panel.add(Box.createVerticalStrut(8));
    panel.add(new JLabel("Output:"));
    panel.add(new JScrollPane(tlOutput));

    lab3Panel.add(panel);
    // Lab4

    JTextArea taskoutput = new JTextArea(12, 50);
    taskoutput.setEditable(false);

    JTextField numsInput = new JTextField(30);
    numsInput.setToolTipText("Введите числа через запятую, например: 1,2,3,4");

    JTextField stringsInput = new JTextField(30);
    stringsInput.setToolTipText("Введите строки через запятую, например: apple,banana,apricot");

    JButton run = new JButton("Run tasks");

    run.addActionListener(
        e -> {
          String numsText = numsInput.getText().trim();
          String stringsText = stringsInput.getText().trim();

          List<Integer> nums = Arrays.asList(1, 2, 3, 2, 4, 5);
          List<String> strings = Arrays.asList("apple", "banana", "apricot");

          try {
            if (numsText.isEmpty()) {
              nums = Arrays.asList();
            } else {
              nums =
                  Arrays.stream(numsText.split(","))
                      .map(String::trim)
                      .map(Integer::parseInt)
                      .toList();
            }
          } catch (NumberFormatException ex) {
            taskoutput.setText("Ошибка: некорректный формат чисел.");
            return;
          }

          if (stringsText.isEmpty()) {
            strings = Arrays.asList();
          } else {
            strings = Arrays.stream(stringsText.split(",")).map(String::trim).toList();
          }

          StringBuilder sb = new StringBuilder();
          sb.append("Среднее: ").append(lab4.Tasks.average(nums)).append('\n');
          sb.append("Строки с префиксом: ")
              .append(lab4.Tasks.toUpperWithPrefix(strings))
              .append('\n');
          sb.append("Квадраты уникальных: ").append(lab4.Tasks.uniqueSquares(nums)).append('\n');
          sb.append("Последний элемент: ").append(lab4.Tasks.lastElement(nums)).append('\n');
          sb.append("Сумма чётных: ").append(lab4.Tasks.sumEven(nums)).append('\n');
          sb.append("Map из строк: ").append(lab4.Tasks.toMap(strings)).append('\n');

          taskoutput.setText(sb.toString());
        });

    lab4Panel.setLayout(new BoxLayout(lab4Panel, BoxLayout.Y_AXIS));
    lab4Panel.add(new JLabel("Введите числа:"));
    numsInput.setText("1, 2, 3, 2, 4, 5");
    lab4Panel.add(numsInput);
    lab4Panel.add(new JLabel("Введите строки:"));
    stringsInput.setText("apple, banana, apricot");
    lab4Panel.add(stringsInput);
    lab4Panel.add(run);
    lab4Panel.add(Box.createVerticalStrut(8));
    lab4Panel.add(new JScrollPane(taskoutput));

    f.setContentPane(tabbedPane);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.pack();
    f.setVisible(true);
  }
}
