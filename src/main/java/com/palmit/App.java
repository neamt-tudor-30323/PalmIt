package com.palmit;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class App extends Application {

  public static void main(String[] args) {
    launch(args);
  }

  @Override
  public void start(Stage stage) {
    Label label = new Label("Hello, PalmIt!");
    Scene scene = new Scene(label, 400, 300);
    stage.setScene(scene);
    stage.setTitle("PalmIt Card Game");
    stage.show();
  }
}
