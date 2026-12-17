package com.example;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

public class MainController {
    @FXML
    private Button inputButton;

    @FXML
    private Button calcButton;

    @FXML
    private Button saveButton;

    @FXML
    private VBox inputContainer;

    @FXML
    private Label resultLabel;

    @FXML
    private void initialize() {
        inputButton.setOnAction(e -> addInputRow());
        calcButton.setOnAction(e -> calcTotal());
        saveButton.setOnAction(e -> saveResult());

        addInputRow();
    }

    private void addInputRow(){
        HBox row = new HBox(8);

        TextField nameField = new TextField();
        nameField.setPromptText("ステータス名称(例：攻撃力)");

        TextField valueField = new TextField();
        valueField.setPromptText("ステータス数値(例：100)");

        Button deleteButton = new Button("削除（この行を削除）");
        deleteButton.setTooltip(new Tooltip("この入力行を削除します"));
        deleteButton.setOnAction(e -> inputContainer.getChildren().remove(row));

        row.getChildren().addAll(nameField, valueField, deleteButton);
        inputContainer.getChildren().add(row);
    }

    private void calcTotal(){
        double total = 0.0;

        for(Node node : inputContainer.getChildren()){
            if(node instanceof HBox row && row.getChildren().size() >= 2){
                if(row.getChildren().get(1) instanceof TextField valueField){
                    String text = valueField.getText().trim();
                    if(!text.isEmpty()){
                        try{
                            total += Double.parseDouble(text);
                        }catch(NumberFormatException e){
                            resultLabel.setText("数値エラー");
                            return;
                        }
                    }
                }
            }
        }

        resultLabel.setText(String.valueOf(total));
    }

    private void saveResult(){
        if(inputContainer.getScene() == null){
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("計算結果の保存");
        fileChooser.setInitialFileName("ダメージ計算結果");
        fileChooser.getExtensionFilters()
        .add(new FileChooser.ExtensionFilter("テキストファイル(*.txt)", "*.txt"));

        File file = fileChooser.showSaveDialog(inputContainer.getScene().getWindow());
        if(file != null){
            List<String> lines = new ArrayList<>();
            lines.add("---計算結果---");

            for(Node node : inputContainer.getChildren()){
                if(node instanceof HBox row && row.getChildren().size() >= 2){
                    String name = (row.getChildren().get(0) instanceof TextField nf) ? nf.getText() : "";
                    String val = (row.getChildren().get(1) instanceof TextField vf) ? vf.getText() : "";
                    lines.add((name.isEmpty() ? "名称未設定" : name) + ": " + val);
                }
            }

            lines.add("------------");
            lines.add("結果： " + resultLabel.getText());

            try{
                Files.write(file.toPath(), lines);
            }catch(IOException e){
                resultLabel.setText("保存エラー");
            }
        }
    }
}