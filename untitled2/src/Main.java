import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();

        // Создаем вкладки для каждого задания
        Tab tab1 = new Tab("№1 - Перекидыватель слов", createWordSwitcher());
        Tab tab2 = new Tab("№2 - Показать/скрыть", createWidgetHider());
        Tab tab3 = new Tab("№3 - Ресторан", createRestaurantOrder());
        Tab tab4 = new Tab("№4 - Калькулятор", createCalculator());
        Tab tab5 = new Tab("№5 - Флаг", createTextFlag());

        // Делаем вкладки не закрываемыми
        for (Tab tab : new Tab[]{tab1, tab2, tab3, tab4, tab5}) {
            tab.setClosable(false);
        }

        tabPane.getTabs().addAll(tab1, tab2, tab3, tab4, tab5);

        Scene scene = new Scene(tabPane, 600, 500);
        primaryStage.setTitle("JavaFX Задания");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    // Задание 1: Перекидыватель слов
    private VBox createWordSwitcher() {
        TextField field1 = new TextField();
        TextField field2 = new TextField();
        Button switchButton = new Button("→");
        switchButton.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        switchButton.setOnAction(e -> {
            if (switchButton.getText().equals("→")) {
                field2.setText(field1.getText());
                field1.clear();
                switchButton.setText("←");
            } else {
                field1.setText(field2.getText());
                field2.clear();
                switchButton.setText("→");
            }
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(
                new Label("Поле 1:"), field1,
                switchButton,
                new Label("Поле 2:"), field2
        );

        return layout;
    }

    // Задание 2: Показать/скрыть виджеты
    private VBox createWidgetHider() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        // Создаем виджеты
        TextArea textArea = new TextArea("Это текстовое поле");
        textArea.setPrefHeight(100);

        Slider slider = new Slider(0, 100, 50);

        ProgressBar progressBar = new ProgressBar(0.7);

        DatePicker datePicker = new DatePicker();

        // Создаем чекбоксы
        CheckBox checkBox1 = new CheckBox("Текстовое поле");
        checkBox1.setSelected(true);
        checkBox1.setOnAction(e -> textArea.setVisible(checkBox1.isSelected()));

        CheckBox checkBox2 = new CheckBox("Слайдер");
        checkBox2.setSelected(true);
        checkBox2.setOnAction(e -> slider.setVisible(checkBox2.isSelected()));

        CheckBox checkBox3 = new CheckBox("Прогресс-бар");
        checkBox3.setSelected(true);
        checkBox3.setOnAction(e -> progressBar.setVisible(checkBox3.isSelected()));

        CheckBox checkBox4 = new CheckBox("Выбор даты");
        checkBox4.setSelected(true);
        checkBox4.setOnAction(e -> datePicker.setVisible(checkBox4.isSelected()));

        HBox checkBoxPanel = new HBox(15);
        checkBoxPanel.getChildren().addAll(checkBox1, checkBox2, checkBox3, checkBox4);

        VBox widgetPanel = new VBox(10);
        widgetPanel.getChildren().addAll(textArea, slider, progressBar, datePicker);

        layout.getChildren().addAll(
                new Label("Выберите виджеты для отображения:"),
                checkBoxPanel,
                new Separator(),
                widgetPanel
        );

        return layout;
    }

    // Задание 3: Заказ в ресторане
    private VBox createRestaurantOrder() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        // Данные о блюдах
        String[] dishes = {"Пицца", "Паста", "Салат", "Суп", "Десерт"};
        double[] prices = {12.50, 8.75, 6.25, 4.50, 5.00};

        // Создаем чекбоксы и спиннеры для блюд
        VBox menuPanel = new VBox(10);
        CheckBox[] dishCheckboxes = new CheckBox[dishes.length];
        Spinner<Integer>[] quantitySpinners = new Spinner[dishes.length];

        for (int i = 0; i < dishes.length; i++) {
            HBox dishRow = new HBox(10);
            dishRow.setAlignment(Pos.CENTER_LEFT);

            CheckBox checkBox = new CheckBox(dishes[i] + " - $" + prices[i]);
            dishCheckboxes[i] = checkBox;

            Spinner<Integer> spinner = new Spinner<>(0, 10, 0);
            spinner.setDisable(true);
            quantitySpinners[i] = spinner;

            // Обработчик для чекбокса
            final int index = i;
            checkBox.setOnAction(e -> {
                spinner.setDisable(!checkBox.isSelected());
                if (checkBox.isSelected() && spinner.getValue() == 0) {
                    spinner.getValueFactory().setValue(1);
                }
            });

            dishRow.getChildren().addAll(checkBox, new Label("Количество:"), spinner);
            menuPanel.getChildren().add(dishRow);
        }

        // Кнопка расчета и текстовое поле для чека
        Button calculateButton = new Button("Рассчитать заказ");
        TextArea receiptArea = new TextArea();
        receiptArea.setPrefHeight(150);
        receiptArea.setEditable(false);

        calculateButton.setOnAction(e -> {
            StringBuilder receipt = new StringBuilder("=== ЧЕК ===\n");
            double total = 0;

            for (int i = 0; i < dishes.length; i++) {
                if (dishCheckboxes[i].isSelected()) {
                    int quantity = quantitySpinners[i].getValue();
                    double dishTotal = prices[i] * quantity;
                    receipt.append(String.format("%s: %d x $%.2f = $%.2f\n",
                            dishes[i], quantity, prices[i], dishTotal));
                    total += dishTotal;
                }
            }

            receipt.append(String.format("\nИТОГО: $%.2f", total));
            receiptArea.setText(receipt.toString());
        });

        layout.getChildren().addAll(
                new Label("Меню ресторана:"),
                menuPanel,
                calculateButton,
                new Label("Чек:"),
                receiptArea
        );

        return layout;
    }

    // Задание 4: Калькулятор
    private GridPane createCalculator() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        TextField display = new TextField();
        display.setEditable(false);
        display.setStyle("-fx-font-size: 18px; -fx-alignment: center-right;");
        GridPane.setColumnSpan(display, 4);

        // Переменные для хранения состояния калькулятора
        double[] firstNumber = {0};
        String[] operator = {""};
        boolean[] startNewNumber = {true};

        // Создаем кнопки
        String[][] buttons = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"0", ".", "=", "+"},
                {"C", "±"}
        };

        for (int row = 0; row < buttons.length; row++) {
            for (int col = 0; col < buttons[row].length; col++) {
                Button button = new Button(buttons[row][col]);
                button.setPrefSize(60, 60);
                button.setStyle("-fx-font-size: 16px;");

                final String buttonText = buttons[row][col];
                button.setOnAction(e -> {
                    switch (buttonText) {
                        case "C":
                            display.clear();
                            firstNumber[0] = 0;
                            operator[0] = "";
                            startNewNumber[0] = true;
                            break;
                        case "±":
                            if (!display.getText().isEmpty()) {
                                double value = Double.parseDouble(display.getText());
                                display.setText(String.valueOf(-value));
                            }
                            break;
                        case "=":
                            if (!operator[0].isEmpty() && !startNewNumber[0]) {
                                double secondNumber = Double.parseDouble(display.getText());
                                double result = 0;

                                switch (operator[0]) {
                                    case "+": result = firstNumber[0] + secondNumber; break;
                                    case "-": result = firstNumber[0] - secondNumber; break;
                                    case "*": result = firstNumber[0] * secondNumber; break;
                                    case "/":
                                        if (secondNumber == 0) {
                                            display.setText("Ошибка: деление на 0");
                                            return;
                                        }
                                        result = firstNumber[0] / secondNumber;
                                        break;
                                }

                                display.setText(String.valueOf(result));
                                operator[0] = "";
                                startNewNumber[0] = true;
                            }
                            break;
                        case "+": case "-": case "*": case "/":
                            if (!display.getText().isEmpty()) {
                                firstNumber[0] = Double.parseDouble(display.getText());
                                operator[0] = buttonText;
                                startNewNumber[0] = true;
                            }
                            break;
                        default:
                            if (startNewNumber[0]) {
                                display.clear();
                                startNewNumber[0] = false;
                            }
                            if (buttonText.equals(".") && display.getText().contains(".")) {
                                break; // Не добавляем вторую точку
                            }
                            display.appendText(buttonText);
                            break;
                    }
                });

                grid.add(button, col, row + 1);
            }
        }

        grid.add(display, 0, 0);
        return grid;
    }

    // Задание 5: Текстовый флаг
    private VBox createTextFlag() {
        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        // Цвета для полос флага
        String[] colors = {"Красный", "Синий", "Зеленый", "Желтый", "Белый", "Черный"};

        // Создаем группы RadioButton для каждой полосы
        ToggleGroup group1 = new ToggleGroup();
        ToggleGroup group2 = new ToggleGroup();
        ToggleGroup group3 = new ToggleGroup();

        VBox stripe1 = createColorSelection("Верхняя полоса:", colors, group1);
        VBox stripe2 = createColorSelection("Средняя полоса:", colors, group2);
        VBox stripe3 = createColorSelection("Нижняя полоса:", colors, group3);

        // Кнопка и поле результата
        Button drawButton = new Button("Нарисовать флаг");
        TextField resultField = new TextField();
        resultField.setEditable(false);
        resultField.setStyle("-fx-font-size: 14px; -fx-alignment: center;");

        drawButton.setOnAction(e -> {
            String color1 = getSelectedColor(group1);
            String color2 = getSelectedColor(group2);
            String color3 = getSelectedColor(group3);

            if (color1 != null && color2 != null && color3 != null) {
                resultField.setText(color1 + ", " + color2 + ", " + color3);
            } else {
                resultField.setText("Выберите цвета для всех полос!");
            }
        });

        layout.getChildren().addAll(stripe1, stripe2, stripe3, drawButton, resultField);
        return layout;
    }

    private VBox createColorSelection(String label, String[] colors, ToggleGroup group) {
        VBox box = new VBox(5);
        Label title = new Label(label);

        HBox colorBox = new HBox(10);
        for (String color : colors) {
            RadioButton rb = new RadioButton(color);
            rb.setToggleGroup(group);
            colorBox.getChildren().add(rb);
        }

        box.getChildren().addAll(title, colorBox);
        return box;
    }

    private String getSelectedColor(ToggleGroup group) {
        RadioButton selected = (RadioButton) group.getSelectedToggle();
        return selected != null ? selected.getText() : null;
    }

    public static void main(String[] args) {
        launch(args);
    }
}