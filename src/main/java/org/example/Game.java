package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;

import java.io.*;

import java.util.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Random;


public class Game extends Application
{
    int attempt=0;

    @Override
    public void start(Stage stage)
    {
        homeScreen(stage);
    }

    public void homeScreen(Stage stage)
    {
        VBox main = new VBox(35);
        main.setAlignment(Pos.CENTER);
        main.setPadding(new Insets(10,15,15,15));

        Label label = new Label("Number guessing game");
        setLabel(label);
        label.setPrefWidth(640);
        label.setPrefHeight(105);


        ImageView bg = new ImageView(new Image(getClass().getResource("/floatingNumbers.png").toExternalForm()));
        bg.setPreserveRatio(true);
        bg.setSmooth(true);


        Button instructions = new Button("Instructions");
        Button easy = new Button("Easy");
        Button hard = new Button("Hard");
        Button bestScore = new Button("Best Score");
        Button exit = new Button("Exit");

        setButton(instructions);
        setButton(easy);
        setButton(hard);
        setButton(bestScore);
        setButton(exit);

        instructions.setOnAction(e->showInstructions(stage));
        easy.setOnAction(e->easyGame(stage));
        hard.setOnAction(e->hardGame(stage));
        bestScore.setOnAction(e->bestScore(stage));
        exit.setOnAction(e->stage.close());



        HBox hBox1 = new HBox(30);
        hBox1.setAlignment(Pos.CENTER);

        HBox hBox2 = new HBox(30);
        hBox2.setAlignment(Pos.CENTER);

        hBox1.getChildren().addAll(instructions,bestScore);
        hBox2.getChildren().addAll(easy,hard);


        main.getChildren().addAll(label,hBox1,hBox2,exit);

        StackPane paneForImage = new StackPane();
        paneForImage.getChildren().addAll(bg,main);

        Scene scene = new Scene(paneForImage,700,600);
        stage.setTitle("Number guessing game");
        stage.setScene(scene);
        stage.show();
    }

    public void setLabel(Label label)
    {

        label.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        label.setTextFill(Color.WHITE);
        label.setAlignment(Pos.CENTER);
        label.setPrefWidth(400);
        label.setPrefHeight(100);

        label.setStyle(
                "-fx-background-color: linear-gradient(to right, #a59224, #d08d96);" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-color: rgba(195,61,175,0.53);" +
                        "-fx-border-width: 3;" +
                        "-fx-border-radius: 20;" +
                        "-fx-padding: 10;"
        );
    }

    public void setButton(Button button) {
        button.setFont(Font.font("Arial", FontWeight.BOLD, 12));


        button.setPrefWidth(200);
        button.setPrefHeight(60);

        button.setTextFill(Color.WHITE);


        button.setStyle(
                "-fx-background-color: linear-gradient(to right, #914545, #c61111);" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-color: rgba(255,255,255,0.86);" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 25;" +
                        "-fx-cursor: hand;" +
                        "-fx-padding: 10;"
        );
    }

    public void showInstructions(Stage stage)
    {
        VBox vBox = new VBox(15);

        TextArea instruction = new TextArea();
        instruction.setEditable(false);
        instruction.setMinHeight(480);

        instruction.setStyle("-fx-background-color: #d61499;"+
                "-fx-border-color: pink;" +
                "-fx-text-fill: black;"+
                "-fx-font-size: 18px;" +
                "-fx-border-width: 2;" +
                "-fx-padding: 4;"+
                "-fx-control-inner-background: lightyellow;");

        instruction.setText("How to Play\n\n" +
                "Choose Easy or Hard mode.\n\n" +
                "Easy: guess a number from 0 to 50.\n" +
                "Hard: guess a number from 0 to 100.\n\n" +
                "You have 10 attempts to find the secret number.\n" +
                "Enter your guess and click Submit.\n\n" +
                "After each guess, the game will show:\n" +
                "Too High - your guess is above the secret number.\n" +
                "Too Low - your guess is below the secret number.\n" +
                "Correct - you found the secret number.\n\n" +
                "Use the hints to narrow your next guess.\n" +
                "Your best scores are saved based on the number of attempts.");

        Button back = new Button("Back");
        back.setOnAction(e->homeScreen(stage));

        back.setAlignment(Pos.BASELINE_CENTER);
        setButton(back);
        ImageView bg = new ImageView(new Image(getClass().getResource("/instruction.png").toExternalForm()));
        bg.setPreserveRatio(true);
        bg.setSmooth(true);

        StackPane paneForImage = new StackPane();
        paneForImage.getChildren().addAll(bg,vBox);

        vBox.setPadding(new Insets(15,15,15,15));
        stage.setScene(new Scene(paneForImage,700,600));

        vBox.getChildren().addAll(instruction,back);

        instruction.setWrapText(true);
    }


    public void easyGame(Stage stage)
    {
        attempt=0;
        Random random = new Random();

        int hidden= random.nextInt(0,51);

        Label guessNumber = new Label("Guess Number 0-50");
        setLabel(guessNumber);

        TextField enter = new TextField();
        enter.setPromptText("Guess...");
        enter.setStyle("-fx-background-radius: 25;" +
                "-fx-border-color: rgba(189,186,153,0.86);" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 25;" +
                "-fx-padding: 10;" +
                "-fx-control-inner-background: lightyellow;");
        enter.setAlignment(Pos.CENTER);
        enter.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        enter.setMaxWidth(320);
        enter.setPrefHeight(55);



        Button submit = new Button("Submit");
        setButton(submit);

        Label message = new Label();
        message.setTextFill(Color.WHITE);
        message.setAlignment(Pos.CENTER);
        message.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        message.setPrefWidth(200);
        message.setPrefHeight(65);


        VBox vboxForAttempLabel = new VBox(5);
        Label currentAttempts = new Label("Current Attempts: 0");
        currentAttempts.setTextFill(Color.GREEN);
        currentAttempts.setAlignment(Pos.TOP_LEFT);
        currentAttempts.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, 14));


        StackPane stack = new StackPane();
        Rectangle rectangle = new Rectangle(173.5, 40);
        rectangle.setFill(Color.WHITE);
        rectangle.setStroke(Color.WHITE);
        rectangle.setStrokeWidth(2);

        stack.setAlignment(Pos.CENTER_LEFT);

        Label remainingAttempts = new Label("Remaining Attempts: 10");
        remainingAttempts.setTextFill(Color.RED);
        remainingAttempts.setAlignment(Pos.TOP_LEFT);
        remainingAttempts.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, 14));


        vboxForAttempLabel.getChildren().addAll(currentAttempts,remainingAttempts);
        stack.getChildren().addAll(rectangle,vboxForAttempLabel);

        enter.setOnAction(e->submit.fire());
        submit.setOnAction(e->checkGuess(stage,hidden,enter,message,50,currentAttempts,remainingAttempts,submit));

        BorderPane borderPane = new BorderPane();
        Button back = new Button("Back");
        setButton(back);
        back.setOnAction(e->homeScreen(stage));

        borderPane.setBottom(back);
        borderPane.setLeft(stack);

        VBox vBox = new VBox(18);
        vBox.setAlignment(Pos.CENTER);
        vBox.getChildren().addAll(guessNumber,enter,submit,message,borderPane);


        ImageView bg = new ImageView(new Image(getClass().getResource("/easy.png").toExternalForm()));
        bg.setPreserveRatio(true);
        bg.setSmooth(true);

        StackPane paneForImage = new StackPane();
        paneForImage.getChildren().addAll(bg,vBox);
        stage.setScene(new Scene(paneForImage,700,600));
        stage.show();


    }


    public void hardGame(Stage stage)
    {
        attempt=0;
        Random random = new Random();

        int hidden= random.nextInt(0,101);

        Label guessNumber = new Label("Guess Number 0-100");
        setLabel(guessNumber);

        TextField enter = new TextField();
        enter.setPromptText("Guess...");
        enter.setStyle("-fx-background-radius: 25;" +
                "-fx-border-color: rgba(189,186,153,0.86);" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 25;" +
                "-fx-padding: 10;" +
                "-fx-control-inner-background: lightyellow;");
        enter.setAlignment(Pos.CENTER);
        enter.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        enter.setMaxWidth(320);
        enter.setPrefHeight(55);



        Button submit = new Button("Submit");
        setButton(submit);

        Label message = new Label();
        message.setTextFill(Color.WHITE);
        message.setAlignment(Pos.CENTER);
        message.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        message.setPrefWidth(200);
        message.setPrefHeight(65);


        StackPane stack = new StackPane();
        Rectangle rectangle = new Rectangle(173.5, 40);
        rectangle.setFill(Color.WHITE);
        rectangle.setStroke(Color.WHITE);
        rectangle.setStrokeWidth(2);



        stack.setAlignment(Pos.CENTER_LEFT);

        VBox vboxForAttempLabel = new VBox(5);
        Label currentAttempts = new Label("Current Attempts: 0");
        currentAttempts.setTextFill(Color.DARKGREEN);
        currentAttempts.setAlignment(Pos.TOP_LEFT);
        currentAttempts.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, 14));


        Label remainingAttempts = new Label("Remaining Attempts: 10");
        remainingAttempts.setTextFill(Color.RED);
        remainingAttempts.setAlignment(Pos.TOP_LEFT);
        remainingAttempts.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, 14));




        vboxForAttempLabel.getChildren().addAll(currentAttempts,remainingAttempts);
        stack.getChildren().addAll(rectangle,vboxForAttempLabel);

        enter.setOnAction(e->submit.fire());
        submit.setOnAction(e->checkGuess(stage,hidden,enter,message,100,currentAttempts,remainingAttempts,submit));



        BorderPane borderPane = new BorderPane();
        Button back = new Button("Back");
        setButton(back);
        back.setOnAction(e->homeScreen(stage));

        borderPane.setBottom(back);
        borderPane.setLeft(stack);

        VBox vBox = new VBox(18);
        vBox.setAlignment(Pos.CENTER);
        vBox.getChildren().addAll(guessNumber,enter,submit,message,borderPane);

        ImageView bg = new ImageView(new Image(getClass().getResource("/hard.png").toExternalForm()));
        bg.setPreserveRatio(true);
        bg.setSmooth(true);

        StackPane paneForImage = new StackPane();
        paneForImage.getChildren().addAll(bg,vBox);
        stage.setScene(new Scene(paneForImage,700,600));
        stage.show();
    }


    public void bestScore(Stage stage)
    {
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(25,25,25,25));


        Label label1 = new Label("Easy Score");
        setLabel(label1);
        Label label2 = new Label("Hard Score");
        setLabel(label2);


        HBox hboxForLabel = new HBox(15);
        hboxForLabel.getChildren().addAll(label1,label2);

        TextArea easyBest = new TextArea();
        easyBest.setStyle("-fx-background-color: #d61499;"+
                "-fx-border-color: pink;" +
                "-fx-text-fill: black;"+
                "-fx-font-size: 18px;" +
                "-fx-border-width: 2;" +
                        "-fx-padding: 4;" +
                "-fx-control-inner-background: lightyellow;");


        TextArea hardBest =  new TextArea();
        hardBest.setStyle("-fx-background-color: #d61499;"+
                "-fx-border-color: pink;" +
                "-fx-text-fill: black;"+
                "-fx-font-size: 18px;" +
                "-fx-border-width: 2;" +
                "-fx-padding: 4;" +
                "-fx-control-inner-background: lightyellow;");



        easyBest.setEditable(false);
        easyBest.setWrapText(true);
        easyBest.setMaxHeight(350);

        hardBest.setEditable(false);
        hardBest.setWrapText(true);
        hardBest.setMaxHeight(350);

        HBox hBox = new HBox(25);
        hBox.setPadding(new Insets(25,25,25,25));
        hBox.getChildren().addAll(easyBest,hardBest);


        RadioButton top5 = new RadioButton("Display Top 5");
        RadioButton all = new RadioButton("All");


        top5.setOnAction(e->showTop5(easyBest,hardBest));
        all.setOnAction(e-> showAll(easyBest,hardBest));


        ToggleGroup group = new ToggleGroup();

        top5.setToggleGroup(group);
        all.setToggleGroup(group);

        VBox vBox = new VBox(20);

        VBox paneForRadioButton = new VBox(5);
        paneForRadioButton.getChildren().addAll(top5,all);


        StackPane stack = new StackPane();
        Rectangle rectangle = new Rectangle(93.5, 36);
        rectangle.setFill(Color.ORANGE);
        rectangle.setStroke(Color.PURPLE);
        rectangle.setStrokeWidth(2);

        stack.getChildren().addAll(rectangle, paneForRadioButton);
        stack.setAlignment(Pos.CENTER_LEFT);

        vBox.getChildren().addAll(hBox,stack);


        Button back = new Button("Back");
        setButton(back);
        back.setOnAction(e-> homeScreen(stage));


        Button deleteEasy = new Button("Delete easy record");
        setButton(deleteEasy);
        Button deleteHard = new Button("Delete hard record");
        setButton(deleteHard);

        deleteEasy.setOnAction(e -> {
            try {
                new PrintWriter("bestscore.txt").close();
            } catch (FileNotFoundException ex) {
                System.out.println("File not found");
            }
            if(top5.isSelected())
            {
                showTop5(easyBest,hardBest);
            }
            if(all.isSelected())
            {
                showAll(easyBest,hardBest);
            }

        });
        deleteHard.setOnAction(e -> {


            try {
                new PrintWriter("bestscorehard.txt").close();
            } catch (FileNotFoundException ex) {
                System.out.println("File not found");
            }

            if(top5.isSelected())
            {
                showTop5(easyBest,hardBest);
            }
            if(all.isSelected())
            {
                showAll(easyBest,hardBest);
            }
        });

        HBox forDeletingRecord = new HBox(20);
        forDeletingRecord.getChildren().addAll(deleteEasy,deleteHard);
        forDeletingRecord.setAlignment(Pos.CENTER);


        VBox vBox1 = new VBox(15);
        vBox1.setAlignment(Pos.CENTER);
        vBox1.getChildren().addAll(forDeletingRecord,back);


        borderPane.setCenter(vBox);
        borderPane.setBottom(vBox1);
        borderPane.setTop(hboxForLabel);

        ImageView bg = new ImageView(new Image(getClass().getResource("/bestscore.png").toExternalForm()));
        bg.setPreserveRatio(true);
        bg.setSmooth(true);
        StackPane paneForImage = new StackPane();
        paneForImage.getChildren().addAll(bg,borderPane);
        stage.setScene(new Scene(paneForImage,700,600));
        stage.show();
    }


    public void showTop5(TextArea easy, TextArea hard)
    {
        ArrayList<Integer> arrayList = new ArrayList<>();

        try {
            Scanner file = new Scanner(new File("bestscore.txt"));
            String line = "";
            while (file.hasNext()) {
                line = file.nextLine();
             arrayList.add(Integer.parseInt(line));
            }
            line="";

            Collections.sort(arrayList);
            for(int i = 0; i<5 && i<arrayList.size();i++)
            {
                line += arrayList.get(i) + "\n";
            }

            if(line.trim().isEmpty())
            {
                easy.setText("No record.");

            }
            else
            {
            easy.setText(line);
            }


        }catch (Exception e)
        {
            System.out.println("File not found");
        }

        arrayList.clear();

        try {
            Scanner file = new Scanner(new File("bestscorehard.txt"));
            String line = "";
            while (file.hasNext()) {
                line = file.nextLine();
                arrayList.add(Integer.parseInt(line));
            }

            line="";
            Collections.sort(arrayList);
            for(int i = 0; i<5 && i<arrayList.size();i++)
            {
                line+= arrayList.get(i) + "\n";
            }

            if(line.trim().isEmpty())
            {
                hard.setText("No record.");

            }
            else
            {
                hard.setText(line);
            }

        }catch (Exception e)
        {
            System.out.println("File not found");
        }

    }


    public void showAll( TextArea easy, TextArea hard)
    {

        try {
            Scanner file = new Scanner(new File("bestscore.txt"));
            String line = "";
            while (file.hasNext()) {
                line += file.nextLine() + "\n";
            }


            if(line.trim().isEmpty())
            {
                easy.setText("No record.");

            }
            else {
                easy.setText(line);
            }

        }catch (Exception e)
        {
            System.out.println("File not found");
        }

        try {
            Scanner file = new Scanner(new File("bestscorehard.txt"));
            String line = "";
            while (file.hasNext()) {
                line += file.nextLine() + "\n";
            }

            if(line.trim().isEmpty())
            {
                hard.setText("No record.");

            }
            else
            {
                hard.setText(line);
            }
        }
        catch (Exception e)
        {
            System.out.println("File not found");
        }

    }

    public void checkGuess(Stage stage, int hidden, TextField enter, Label message, int easyOrhard, Label current, Label remaining, Button submit)
    {
        if(enter.getText().isBlank())
        {
            return;
        }


        boolean won= false;
        boolean lost = false;
        int guess;

        try
        {
            guess = Integer.parseInt(enter.getText());
        }
        catch (NumberFormatException e)
        {
            message.setText("Invalid entry");
            enter.setText("");
            message.setStyle("-fx-text-fill: rgb(255,255,255);");
            message.setFont(new Font(24));
            return;
        }

        attempt+=1;

        current.setText("Current Attempts: "+attempt);
        remaining.setText("Remaining Attempts: "+(10-attempt));

        enter.setText("");
        if(guess<0 || guess> easyOrhard)
        {
            message.setText("Number out of range");
            message.setStyle("-fx-text-fill: rgba(255,0,0,0.69);");
            message.setFont(new Font(20));
        }
        else if(guess==hidden)
        {
            won = true;

            if(easyOrhard==50) {

                try(PrintWriter file = new PrintWriter(new FileWriter("bestscore.txt", true))) {
                    file.write(attempt + "\n");

                } catch (IOException e) {
                    System.out.println("File Error");
                }
            }
            else
            {
                try (PrintWriter file = new PrintWriter(new FileWriter("bestscore.txt", true)))
                {
                    file.write(attempt + "\n");
                }
                catch (IOException e)
                {
                    System.out.println("File Error");
                }
            }


        }
        else if(guess>hidden)
        {
            message.setText("Too High");
            message.setStyle("-fx-text-fill: rgba(178,223,15,0.69);");

            message.setFont(new Font(24));
        }
        else if(guess<hidden)
        {
            message.setText("Too Low");
            message.setStyle("-fx-text-fill: rgba(255,0,0,0.69);");
            message.setFont(new Font(24));
        }
        else
        {
            message.setText("");
        }

        if(attempt==10 && !won)
        {

            lost = true;

            if(easyOrhard==50) {

                try {
                    PrintWriter file = new PrintWriter(new FileWriter("bestscore.txt", true));
                    file.write(attempt + "\n");
                    file.close();

                } catch (IOException e) {
                    System.out.println("File Error");
                }
            }
            else
            {
                try {
                    PrintWriter file = new PrintWriter(new FileWriter("bestscorehard.txt", true));
                    file.write(attempt + "\n");
                    file.close();

                } catch (IOException e) {
                    System.out.println("File Error");
                }
            }
        }

        if(won || lost)
        {

            submit.setDisable(true);
        }

        if(won) {
            Stage infoBox = new Stage();
            Label label;
            if (attempt == 1) {
                label = new Label("Congratulations! You won in " + attempt + " attempt.");
            } else {
                label = new Label("Congratulations! You won in " + attempt + " attempts.");
            }

            infoBox.setOnCloseRequest(e-> homeScreen(stage));


            //setLabel(label);
            label.setPrefSize(320, 50);
            label.setWrapText(true);
            //label.setStyle("-fx-background-color: cyan");
            label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            label.setAlignment(Pos.CENTER);


            Label again = new Label("Do you want to play again?");
            setLabel(again);
            again.setPrefSize(180,30);
            again.setStyle("-fx-background-color: cyan");
            again.setWrapText(true);
            again.setFont(Font.font("Arial", FontWeight.THIN, 12));

            Button yes = new Button("Yes");
            Button no  = new Button("No");
            setButton(yes);
            setButton(no);

            yes.setOnAction(actionEvent -> {
                    infoBox.close();
                    if(easyOrhard==50) {
                        easyGame(stage);
                    }
                    else
                    {
                        hardGame(stage);
                    }
            });

            no.setOnAction(actionEvent->{
                infoBox.close();
                homeScreen(stage);
        });

            HBox hbox = new HBox(10);
            hbox.setAlignment(Pos.CENTER);
            hbox.getChildren().addAll(yes,no);

            StackPane stack = new StackPane();
            Rectangle rectangle = new Rectangle(stage.getWidth(), 36);
            rectangle.setFill(Color.CYAN);
            rectangle.setStroke(Color.CYAN);
            rectangle.setStrokeWidth(2);

            stack.setAlignment(Pos.CENTER);
            stack.getChildren().addAll(rectangle,label);

            BorderPane pane = new BorderPane();

            pane.setAlignment(label, Pos.CENTER);
            pane.setAlignment(again, Pos.CENTER);
            pane.setAlignment(hbox, Pos.CENTER);
            pane.setTop(stack);
            pane.setCenter(again);
            pane.setBottom(hbox);

            ImageView bg = new ImageView(new Image(getClass().getResource("/lightimage.png").toExternalForm()));
            bg.setPreserveRatio(true);
            bg.setSmooth(true);

            StackPane paneForImage = new StackPane();
            paneForImage.getChildren().addAll(bg,pane);

            infoBox.setTitle("Match summary");
            infoBox.setScene(new Scene(paneForImage,450,230));
            infoBox.setResizable(false);
            infoBox.initOwner(stage);
            infoBox.initModality(Modality.APPLICATION_MODAL);
            infoBox.showAndWait();

            attempt=0;

        }
        if(lost)
        {
            Stage infoBox = new Stage();
            Label label = new Label("You lost! the secret number was "+hidden);

            //setLabel(label);
            label.setPrefSize(320, 50);
            label.setWrapText(true);

            //label.setStyle("-fx-background-color: cyan");
            label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            label.setAlignment(Pos.CENTER);


            Label again = new Label("Do you want to play again?");
            setLabel(again);
            again.setPrefSize(180,30);
            again.setStyle("-fx-background-color: cyan");
            again.setFont(Font.font("Arial", FontWeight.THIN, 12));
            again.setWrapText(true);



            Button yes = new Button("Yes");
            Button no  = new Button("No");
            setButton(yes);
            setButton(no);

            yes.setOnAction(actionEvent -> {
                infoBox.close();
                if(easyOrhard==50) {
                    easyGame(stage);
                }
                else
                {
                    hardGame(stage);
                }
            });

            no.setOnAction(actionEvent->{
                infoBox.close();
                homeScreen(stage);
            });

            infoBox.setOnCloseRequest(e-> homeScreen(stage));


            HBox hbox = new HBox(10);
            hbox.setAlignment(Pos.CENTER);
            hbox.getChildren().addAll(yes,no);

            StackPane stack = new StackPane();
            Rectangle rectangle = new Rectangle(stage.getWidth(), 36);
            rectangle.setFill(Color.CYAN);
            rectangle.setStroke(Color.CYAN);
            rectangle.setStrokeWidth(2);

            stack.setAlignment(Pos.CENTER);
            stack.getChildren().addAll(rectangle,label);

            BorderPane pane = new BorderPane();
            pane.setAlignment(label, Pos.CENTER);
            pane.setAlignment(again, Pos.CENTER);
            pane.setAlignment(hbox, Pos.CENTER);
            pane.setTop(stack);
            pane.setCenter(again);
            pane.setBottom(hbox);



            ImageView bg = new ImageView(new Image(getClass().getResource("/lightimage.png").toExternalForm()));
            bg.setPreserveRatio(true);
            bg.setSmooth(true);

            StackPane paneForImage = new StackPane();
            paneForImage.getChildren().addAll(bg,pane);

            infoBox.setTitle("Match summary");
            infoBox.setScene(new Scene(paneForImage,450,230));
            infoBox.setResizable(false);
            infoBox.initOwner(stage);
            infoBox.initModality(Modality.APPLICATION_MODAL);
            infoBox.showAndWait();

            attempt=0;
        }

    }


    static void main(String[] args)
    {
        Application.launch(args);
    }
}
