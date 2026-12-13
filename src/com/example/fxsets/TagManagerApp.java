package com.example.fxsets;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Set;
import java.util.TreeSet;

public class TagManagerApp extends Application {

    // Используем TreeSet: он автоматически убирает дубликаты и сортирует строки по алфавиту
    private final Set<String> uniqueTags = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

    @Override
    public void start(Stage primaryStage) {
        // 1. Элементы интерфейса
        TextField inputField = new TextField();
        inputField.setPromptText("Введите слово или тег...");

        Button addButton = new Button("Добавить");
        Button clearButton = new Button("Очистить");

        Label statusLabel = new Label("Введите слово и нажмите «Добавить»");
        ListView<String> listView = new ListView<>(); // Визуальный список на экране

        // 2. Логика кнопки «Добавить»
        addButton.setOnAction(event -> {
            String text = inputField.getText().trim();

            if (text.isEmpty()) {
                statusLabel.setText("Ошибка: поле пустое!");
                return;
            }

            // Метод add() у Set возвращает true, если элемента ещё не было, и false — если это дубликат
            boolean isAdded = uniqueTags.add(text);

            if (isAdded) {
                statusLabel.setText("Добавлено: «" + text + "» (Всего: " + uniqueTags.size() + ")");
                // Обновляем визуальный список: элементы уже отсортированы благодаря TreeSet
                listView.getItems().setAll(uniqueTags);
            } else {
                statusLabel.setText("Дубликат! Слово «" + text + "» уже есть в списке.");
            }

            inputField.clear();
            inputField.requestFocus();
        });

        // Позволяем добавлять слово по нажатию Enter в текстовом поле
        inputField.setOnAction(e -> addButton.fire());

        // 3. Логика кнопки «Очистить»
        clearButton.setOnAction(event -> {
            uniqueTags.clear();
            listView.getItems().clear();
            statusLabel.setText("Список очищен.");
        });

        // 4. Компоновка элементов в окне
        HBox inputRow = new HBox(10, inputField, addButton, clearButton);
        VBox root = new VBox(12, inputRow, statusLabel, listView);
        root.setPadding(new Insets(15));

        // 5. Настройка и показ окна
        Scene scene = new Scene(root, 420, 350);
        primaryStage.setTitle("Уникальные теги (TreeSet + JavaFX)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
