# Number Guessing Game

## Table of Contents

1. [Project Overview](#project-overview)
2. [Application Output Screenshots](#application-output-screenshots)
3. [Main Features](#main-features)
4. [Technology Stack](#technology-stack)
5. [Project Structure](#project-structure)
6. [How to Run the Project](#how-to-run-the-project)
7. [How the Application Starts](#how-the-application-starts)
8. [Screen-by-Screen Explanation](#screen-by-screen-explanation)
9. [Complete Code Structure](#complete-code-structure)
10. [Detailed Method Explanation](#detailed-method-explanation)
11. [Game Logic Explanation](#game-logic-explanation)
12. [Score System Explanation](#score-system-explanation)
13. [JavaFX Layout Explanation](#javafx-layout-explanation)
14. [Resource and Image Handling](#resource-and-image-handling)
15. [Files Used for Saved Scores](#files-used-for-saved-scores)
16. [Important Current Behavior](#important-current-behavior)
17. [Possible Improvements](#possible-improvements)
18. [Conclusion](#conclusion)

## Project Overview

This project is a JavaFX desktop application called **Number Guessing Game**. The game asks the player to guess a randomly generated hidden number. The player can choose between two modes:

- **Easy mode**, where the hidden number is between `0` and `50`.
- **Hard mode**, where the hidden number is between `0` and `100`.

The player has **10 attempts** to find the secret number. After every submitted guess, the application gives feedback:

- `Too High` if the guess is greater than the hidden number.
- `Too Low` if the guess is less than the hidden number.
- `Invalid entry` if the input is not a valid integer.
- `Number out of range` if the number is outside the allowed range for the selected mode.
- A win/loss dialog when the round ends.

The project is implemented mainly in one Java class:

```text
src/main/java/org/example/Game.java
```

The project also contains image resources used as backgrounds for the main menu, instructions screen, easy mode, hard mode, best score screen, and match summary dialog.

The application is structured around JavaFX scenes. Every major screen is built as a method inside the `Game` class. When the user clicks buttons, the program switches the current scene on the same primary stage.

## Application Output Screenshots

The following images are generated screenshots of the running JavaFX application. They show the actual output created by the current code, not the raw background images from `src/main/resources`.

### Home Screen Output

The home screen is the first screen shown when the application starts.

![Home screen output](screenshots/home.png)

Home screen controls:

| Control | What it does |
| --- | --- |
| `Instructions` button | Opens the instructions screen by calling `showInstructions(stage)`. |
| `Best Score` button | Opens the score screen by calling `bestScore(stage)`. |
| `Easy` button | Starts easy mode by calling `easyGame(stage)`. |
| `Hard` button | Starts hard mode by calling `hardGame(stage)`. |
| `Exit` button | Closes the JavaFX window by calling `stage.close()`. |

### Instructions Screen Output

The instructions screen displays the rules inside a read-only text area.

![Instructions screen output](screenshots/instructions.png)

Instructions screen controls:

| Control | What it does |
| --- | --- |
| Instructions `TextArea` | Shows the rules of the game. It is read-only because `instruction.setEditable(false)` is used. |
| `Back` button | Returns to the home screen by calling `homeScreen(stage)`. |

### Easy Mode Output

The easy mode screen appears after clicking the `Easy` button.

![Easy mode output](screenshots/easy.png)

Easy mode controls:

| Control | What it does |
| --- | --- |
| Guess input field | Accepts the player's number guess from `0` to `50`. |
| `Submit` button | Calls `checkGuess(...)` and compares the entered guess with the hidden random number. |
| Enter key inside input field | Triggers the same action as clicking `Submit` because the code calls `submit.fire()`. |
| `Current Attempts` label | Shows how many valid numeric guesses have been submitted. |
| `Remaining Attempts` label | Shows how many attempts are left out of 10. |
| `Back` button | Stops the current screen and returns to the home screen. |

### Hard Mode Output

The hard mode screen appears after clicking the `Hard` button.

![Hard mode output](screenshots/hard.png)

Hard mode controls:

| Control | What it does |
| --- | --- |
| Guess input field | Accepts the player's number guess from `0` to `100`. |
| `Submit` button | Calls `checkGuess(...)` with `100` as the maximum allowed number. |
| Enter key inside input field | Triggers the same action as clicking `Submit`. |
| `Current Attempts` label | Shows how many valid numeric guesses have been submitted. |
| `Remaining Attempts` label | Shows how many attempts are left before the player loses. |
| `Back` button | Returns to the home screen. |

### Best Score Screen Output

The best score screen appears after clicking the `Best Score` button.

![Best score output](screenshots/bestscore.png)

Best score screen controls:

| Control | What it does |
| --- | --- |
| Easy score text area | Displays saved records from `bestscore.txt`. |
| Hard score text area | Displays saved records from `bestscorehard.txt`. |
| `Display Top 5` radio button | Calls `showTop5(easyBest, hardBest)`, sorts score values, and displays the best five scores. |
| `All` radio button | Calls `showAll(easyBest, hardBest)` and displays every saved score in file order. |
| `Delete easy record` button | Clears `bestscore.txt` and refreshes the selected score view. |
| `Delete hard record` button | Clears `bestscorehard.txt` and refreshes the selected score view. |
| `Back` button | Returns to the home screen. |

### Top 5 Score Output

This screenshot shows the result after selecting the `Display Top 5` radio button.

![Top 5 score output](screenshots/top5.png)

The `Display Top 5` radio button uses `showTop5(...)`. The method reads scores from both score files, converts each line to an integer, sorts the scores, and displays only the first five values. Since lower attempt counts are better, sorting places the best scores at the top.

### All Scores Output

This screenshot shows the result after selecting the `All` radio button.

![All scores output](screenshots/all.png)

The `All` radio button uses `showAll(...)`. This method reads every line from both score files and shows all saved records without sorting them.

### Win Dialog Output

The win dialog appears when the player guesses the hidden number correctly.

![Win dialog output](screenshots/win.png)

Win dialog controls:

| Control | What it does |
| --- | --- |
| Result message | Shows how many attempts were used to win. |
| `Yes` button | Closes the dialog and starts a new game in the same difficulty mode. |
| `No` button | Closes the dialog and returns to the home screen. |
| Window close button | Also returns the main stage to the home screen through `infoBox.setOnCloseRequest(...)`. |

### Loss Dialog Output

The loss dialog appears when the player uses all 10 attempts without guessing correctly.

![Loss dialog output](screenshots/lost.png)

Loss dialog controls:

| Control | What it does |
| --- | --- |
| Result message | Tells the player they lost and reveals the hidden number. |
| `Yes` button | Closes the dialog and starts a new game in the same difficulty mode. |
| `No` button | Closes the dialog and returns to the home screen. |
| Window close button | Returns the main stage to the home screen. |

## Main Features

The application includes these features:

- JavaFX graphical user interface.
- Home menu with navigation buttons.
- Instructions screen with game rules.
- Easy difficulty mode.
- Hard difficulty mode.
- Random hidden number generation.
- Input validation for empty input and non-numeric input.
- Range validation for each difficulty mode.
- Attempt counting.
- Remaining attempt display.
- Win detection.
- Loss detection after 10 attempts.
- Modal result dialog after the game ends.
- Play-again option.
- Navigation back to the home screen.
- Persistent score saving using text files.
- Best score display for easy and hard records.
- Option to show all saved scores.
- Option to show top 5 scores.
- Option to delete saved records.
- Shared button styling.
- Shared label styling.
- Image-based backgrounds for screens.

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java | Main programming language |
| JavaFX | GUI framework |
| Maven | Build and dependency management |
| JavaFX Controls | Buttons, labels, text fields, text areas, radio buttons |
| JavaFX FXML dependency | Included in the Maven configuration, although the current UI is created directly in Java code |
| JUnit | Test dependency included in `pom.xml`, although no test files are currently present |
| Text files | Simple local storage for best score data |

The project is configured as a Maven project. The Maven file is:

```text
pom.xml
```

The Maven configuration defines the project as:

```xml
<groupId>org.example</groupId>
<artifactId>number-guessing-game</artifactId>
<version>1.0-SNAPSHOT</version>
```

The Java compiler source and target versions are set to `25`:

```xml
<maven.compiler.source>25</maven.compiler.source>
<maven.compiler.target>25</maven.compiler.target>
```

The JavaFX version used by the dependencies is:

```xml
<javafx.version>21.0.6</javafx.version>
```

The JavaFX Maven plugin runs the main class:

```xml
<mainClass>org.example/org.example.Game</mainClass>
```

This means the application entry point is the `Game` class in the `org.example` package and inside the `org.example` Java module.

## Project Structure

The important files and folders are:

```text
.
|-- pom.xml
|-- README.md
|-- bestscore.txt
|-- bestscorehard.txt
|-- src
|   `-- main
|       |-- java
|       |   |-- module-info.java
|       |   `-- org
|       |       `-- example
|       |           `-- Game.java
|       `-- resources
|           |-- bestscore.png
|           |-- easy.png
|           |-- floatingNumbers.png
|           |-- hard.png
|           |-- instruction.png
|           `-- lightimage.png
`-- target
```

### `pom.xml`

This is the Maven configuration file. It tells Maven the project name, Java version, JavaFX version, dependencies, plugins, and main class.

### `README.md`

This file explains the complete project. It contains the application overview, project structure, screen explanation, code explanation, and implementation notes.

### `bestscore.txt`

This file stores easy-mode score records. A score record is stored as a number on its own line. The number represents the number of attempts used in a completed game.

Example:

```text
3
7
10
```

Lower numbers are better because they mean the player guessed the number in fewer attempts.

### `bestscorehard.txt`

This file stores hard-mode score records. It uses the same format as `bestscore.txt`: one attempt count per line.

### `module-info.java`

This file defines the Java module.

```java
module org.example {
    requires javafx.controls;
    requires javafx.fxml;

    exports org.example;
}
```

It names the module `org.example`, requires JavaFX controls and FXML, and exports the `org.example` package.

### `Game.java`

This is the main application file. It contains startup logic, screen creation, navigation, score reading, score writing, guess checking, result dialogs, and shared styling.

### `src/main/resources`

This folder contains image resources. JavaFX loads these images using:

```java
getClass().getResource("/imageName.png").toExternalForm()
```

The leading `/` means the image is searched from the root of the runtime classpath.

## How to Run the Project

Make sure Java and Maven are available. Because this project is configured with Java compiler version `25`, the local JDK should support Java 25 or the `pom.xml` should be adjusted to match the installed JDK.

To run the application with Maven:

```bash
./mvnw javafx:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd javafx:run
```

If Maven is installed globally, this can also work:

```bash
mvn javafx:run
```

The JavaFX Maven plugin reads this configuration:

```xml
<mainClass>org.example/org.example.Game</mainClass>
```

Then it starts the `Game` class.

## How the Application Starts

The `Game` class extends JavaFX `Application`:

```java
public class Game extends Application
```

JavaFX applications normally start from the `start(Stage stage)` method:

```java
@Override
public void start(Stage stage)
{
    homeScreen(stage);
}
```

This means the first screen shown to the user is the home screen.

The class also has a `main` method:

```java
static void main(String[] args)
{
    Application.launch(args);
}
```

`Application.launch(args)` starts the JavaFX runtime. After JavaFX is ready, it calls the `start` method and passes the primary `Stage`.

In JavaFX:

- A `Stage` is a window.
- A `Scene` is the content placed inside the window.
- Layout containers such as `VBox`, `HBox`, `StackPane`, and `BorderPane` organize controls inside the scene.
- Controls such as `Button`, `Label`, `TextField`, `TextArea`, and `RadioButton` allow interaction.

The project uses one main stage and changes its scene when moving between screens.

## Screen-by-Screen Explanation

### Home Screen

The home screen is created by:

```java
public void homeScreen(Stage stage)
```

This method builds the main menu. It creates a vertical layout using:

```java
VBox main = new VBox(35);
```

The number `35` means there is 35 pixels of vertical spacing between child elements.

The screen title is created with:

```java
Label label = new Label("Number guessing game");
setLabel(label);
```

The call to `setLabel(label)` applies shared styling to the label. This keeps the title design consistent with other labels in the app.

The background image is loaded like this:

```java
ImageView bg = new ImageView(new Image(getClass().getResource("/floatingNumbers.png").toExternalForm()));
```

Then the program creates five buttons:

```java
Button instructions = new Button("Instructions");
Button easy = new Button("Easy");
Button hard = new Button("Hard");
Button bestScore = new Button("Best Score");
Button exit = new Button("Exit");
```

Each button receives shared button styling:

```java
setButton(instructions);
setButton(easy);
setButton(hard);
setButton(bestScore);
setButton(exit);
```

The buttons are connected to actions:

```java
instructions.setOnAction(e -> showInstructions(stage));
easy.setOnAction(e -> easyGame(stage));
hard.setOnAction(e -> hardGame(stage));
bestScore.setOnAction(e -> bestScore(stage));
exit.setOnAction(e -> stage.close());
```

This is event-driven programming. The code does not run all screens at once. Instead, it waits for the player to click a button, then runs the matching method.

The home screen uses two horizontal boxes:

```java
HBox hBox1 = new HBox(30);
HBox hBox2 = new HBox(30);
```

The first row contains the `Instructions` and `Best Score` buttons. The second row contains the `Easy` and `Hard` buttons.

The main menu is placed on top of the background image using `StackPane`:

```java
StackPane paneForImage = new StackPane();
paneForImage.getChildren().addAll(bg, main);
```

In a `StackPane`, children are layered. The first child is placed behind later children. Because `bg` is added first and `main` is added second, the background appears behind the menu.

Finally, the scene is created and shown:

```java
Scene scene = new Scene(paneForImage, 700, 600);
stage.setTitle("Number guessing game");
stage.setScene(scene);
stage.show();
```

### Instructions Screen

The instructions screen is created by:

```java
public void showInstructions(Stage stage)
```

This screen contains a `TextArea`:

```java
TextArea instruction = new TextArea();
instruction.setEditable(false);
instruction.setMinHeight(480);
```

The text area is not editable because it is only used to display rules. The actual instructions are assigned with `instruction.setText(...)`.

The screen also has a `Back` button:

```java
Button back = new Button("Back");
back.setOnAction(e -> homeScreen(stage));
```

Clicking `Back` replaces the instructions scene with the home screen scene.

### Easy Game Screen

The easy game screen is created by:

```java
public void easyGame(Stage stage)
```

The first important line resets the attempt counter:

```java
attempt = 0;
```

Then the hidden number is generated:

```java
Random random = new Random();
int hidden = random.nextInt(0, 51);
```

The upper bound in `nextInt(0, 51)` is exclusive, so this generates numbers from `0` through `50`.

The label says:

```java
Label guessNumber = new Label("Guess Number 0-50");
```

The input field is:

```java
TextField enter = new TextField();
enter.setPromptText("Guess...");
```

The submit button is:

```java
Button submit = new Button("Submit");
```

The message label displays feedback:

```java
Label message = new Label();
```

The attempt labels are:

```java
Label currentAttempts = new Label("Current Attempts: 0");
Label remainingAttempts = new Label("Remaining Attempts: 10");
```

The text field supports pressing Enter:

```java
enter.setOnAction(e -> submit.fire());
```

This means pressing Enter inside the text field programmatically triggers the submit button.

The submit button checks the guess:

```java
submit.setOnAction(e -> checkGuess(stage, hidden, enter, message, 50, currentAttempts, remainingAttempts, submit));
```

The value `50` tells `checkGuess` that this is easy mode and that guesses must be in the range `0` to `50`.

### Hard Game Screen

The hard game screen is created by:

```java
public void hardGame(Stage stage)
```

It is very similar to easy mode, but the hidden number range is larger:

```java
int hidden = random.nextInt(0, 101);
```

Because the upper bound is exclusive, this generates numbers from `0` through `100`.

The submit action passes `100` into `checkGuess`:

```java
submit.setOnAction(e -> checkGuess(stage, hidden, enter, message, 100, currentAttempts, remainingAttempts, submit));
```

This tells the shared checking method to validate guesses against the hard-mode maximum.

### Best Score Screen

The best score screen is created by:

```java
public void bestScore(Stage stage)
```

This screen uses two title labels, two text areas, radio buttons for display mode, delete buttons, and a back button.

The two labels are:

```java
Label label1 = new Label("Easy Score");
Label label2 = new Label("Hard Score");
```

The two text areas are:

```java
TextArea easyBest = new TextArea();
TextArea hardBest = new TextArea();
```

The radio buttons are:

```java
RadioButton top5 = new RadioButton("Display Top 5");
RadioButton all = new RadioButton("All");
```

The radio buttons call:

```java
top5.setOnAction(e -> showTop5(easyBest, hardBest));
all.setOnAction(e -> showAll(easyBest, hardBest));
```

The `ToggleGroup` ensures that only one radio button can be selected at a time:

```java
ToggleGroup group = new ToggleGroup();
top5.setToggleGroup(group);
all.setToggleGroup(group);
```

The delete buttons clear the files:

```java
new PrintWriter("bestscore.txt").close();
new PrintWriter("bestscorehard.txt").close();
```

Opening a `PrintWriter` like this with no append mode overwrites the file. Closing it immediately leaves the file empty.

## Complete Code Structure

The code inside `Game.java` can be divided into the following sections:

| Section | Main Methods | Responsibility |
| --- | --- | --- |
| Application startup | `main`, `start` | Launch JavaFX and show the home screen |
| Shared styling | `setLabel`, `setButton` | Apply repeated visual styles |
| Main navigation | `homeScreen` | Show menu and route to other screens |
| Instructions | `showInstructions` | Show game rules |
| Gameplay screens | `easyGame`, `hardGame` | Build the easy and hard game screens |
| Score screen | `bestScore` | Show and manage score records |
| Score reading | `showTop5`, `showAll` | Read score files and display scores |
| Guess checking | `checkGuess` | Validate input, compare guesses, update attempts, save scores, show result dialogs |

The whole project follows a simple event-driven design:

1. JavaFX starts the app.
2. The home screen appears.
3. The player chooses a button.
4. The selected method builds a new scene.
5. JavaFX displays that scene.
6. The player interacts with controls.
7. Button click handlers run the relevant logic.

## Detailed Method Explanation

### `start(Stage stage)`

This method is called by JavaFX after the application launches. It receives the primary window as a `Stage`. The project immediately passes that stage to `homeScreen`, so the first visible screen is the main menu.

Why it is needed:

- JavaFX requires the `start` method in every class that extends `Application`.
- This method is the bridge between the JavaFX runtime and the application UI.

### `homeScreen(Stage stage)`

This method builds and displays the main menu.

Important objects created:

- `VBox main` for vertical menu layout.
- `Label label` for the game title.
- `ImageView bg` for the background image.
- Buttons for navigation.
- Two `HBox` containers for button rows.
- `StackPane paneForImage` for layering the background and menu.
- `Scene scene` for showing everything inside the stage.

How it works:

1. A `VBox` is created and centered.
2. A title label is styled.
3. A background image is loaded.
4. Buttons are created and styled.
5. Each button receives an action handler.
6. Buttons are arranged into horizontal rows.
7. The title and buttons are placed into the main vertical layout.
8. The background and layout are stacked.
9. A `700 x 600` scene is created.
10. The scene is placed inside the stage.

### `setLabel(Label label)`

This method applies a common style to labels.

Important settings:

- Font: Arial, bold, size 24.
- Text color: white.
- Alignment: center.
- Preferred width and height.
- Gradient background.
- Rounded background corners.
- Border color and radius.
- Padding.

Code idea:

```java
label.setFont(Font.font("Arial", FontWeight.BOLD, 24));
label.setTextFill(Color.WHITE);
label.setAlignment(Pos.CENTER);
label.setStyle(...);
```

This method avoids repeating the same label styling code many times. It keeps the design consistent and makes future label design changes easier.

### `setButton(Button button)`

This method applies a common style to buttons.

Important settings:

- Font: Arial, bold, size 12.
- Preferred width: `200`.
- Preferred height: `60`.
- Text color: white.
- Gradient background.
- Rounded button shape.
- White border.
- Hand cursor.
- Padding.

The method is called for almost every button:

```java
setButton(instructions);
setButton(easy);
setButton(hard);
setButton(bestScore);
setButton(exit);
```

It gives the application a consistent button style and keeps the UI code cleaner.

### `showInstructions(Stage stage)`

This method displays the game rules.

Important controls:

- `VBox vBox`
- `TextArea instruction`
- `Button back`
- `ImageView bg`
- `StackPane paneForImage`

The text area is made read-only:

```java
instruction.setEditable(false);
```

The `Back` button returns to the home screen:

```java
back.setOnAction(e -> homeScreen(stage));
```

The scene uses the instruction background image:

```java
ImageView bg = new ImageView(new Image(getClass().getResource("/instruction.png").toExternalForm()));
```

### `easyGame(Stage stage)`

This method builds the easy mode game screen.

The attempt counter is reset:

```java
attempt = 0;
```

The hidden number is generated:

```java
int hidden = random.nextInt(0, 51);
```

This is the main game value. It is passed into `checkGuess`, but it is not shown to the user.

The method builds a label, text field, submit button, message label, attempt labels, back button, and background image.

The submit button passes all important objects into `checkGuess`:

```java
checkGuess(stage, hidden, enter, message, 50, currentAttempts, remainingAttempts, submit)
```

The method needs these arguments because it must read the text field, update labels, compare the hidden number, validate the range, disable the button after the game ends, and show dialogs using the stage.

### `hardGame(Stage stage)`

This method builds the hard mode game screen.

It is almost the same as `easyGame`, but uses a larger range:

```java
int hidden = random.nextInt(0, 101);
```

The submit button passes `100` as the allowed maximum:

```java
checkGuess(stage, hidden, enter, message, 100, currentAttempts, remainingAttempts, submit)
```

This method is separate from `easyGame` because the two screens have different text, background image, and hidden number range. Both modes share the same checking logic through `checkGuess`.

### `bestScore(Stage stage)`

This method displays saved scores and allows the user to manage records.

The screen uses a `BorderPane`, which is useful when a screen has natural regions:

- Top area for labels.
- Center area for score display.
- Bottom area for buttons.

The score display uses two non-editable `TextArea` controls:

```java
easyBest.setEditable(false);
hardBest.setEditable(false);
```

The display mode is controlled by two radio buttons:

```java
RadioButton top5 = new RadioButton("Display Top 5");
RadioButton all = new RadioButton("All");
```

The delete buttons clear the score files by opening a writer and closing it immediately.

### `showTop5(TextArea easy, TextArea hard)`

This method reads saved scores, sorts them, and displays only the best five records.

The method uses:

```java
ArrayList<Integer> arrayList = new ArrayList<>();
```

It reads easy scores first:

```java
Scanner file = new Scanner(new File("bestscore.txt"));
```

Each line is parsed into an integer:

```java
arrayList.add(Integer.parseInt(line));
```

Then scores are sorted:

```java
Collections.sort(arrayList);
```

Sorting puts lower attempt counts first. This makes sense because a lower attempt count is a better score.

The method then loops over the first five values:

```java
for (int i = 0; i < 5 && i < arrayList.size(); i++)
```

The condition has two parts:

- `i < 5` prevents showing more than five scores.
- `i < arrayList.size()` prevents reading beyond the number of saved scores.

If no records exist, the text area displays `No record.`. The same process is repeated for hard scores using `bestscorehard.txt`.

### `showAll(TextArea easy, TextArea hard)`

This method reads and displays every saved score.

Unlike `showTop5`, this method does not sort scores. It displays the records in the order they appear in the text file.

For easy mode:

```java
Scanner file = new Scanner(new File("bestscore.txt"));
```

For hard mode:

```java
Scanner file = new Scanner(new File("bestscorehard.txt"));
```

Each line is added to a display string:

```java
line += file.nextLine() + "\n";
```

Then the final text is assigned to the text area. If a file is empty, the text area shows `No record.`.

### `checkGuess(...)`

This is the central method of the game. It handles almost all gameplay behavior.

Method signature:

```java
public void checkGuess(
    Stage stage,
    int hidden,
    TextField enter,
    Label message,
    int easyOrhard,
    Label current,
    Label remaining,
    Button submit
)
```

Parameter meaning:

| Parameter | Meaning |
| --- | --- |
| `stage` | Main application window |
| `hidden` | Secret number generated for the current round |
| `enter` | Text field where the player typed a guess |
| `message` | Label used to show feedback |
| `easyOrhard` | Maximum allowed number, either `50` or `100` |
| `current` | Label showing current attempts |
| `remaining` | Label showing remaining attempts |
| `submit` | Submit button, disabled after win/loss |

The method starts by ignoring blank input:

```java
if (enter.getText().isBlank())
{
    return;
}
```

Then it creates flags:

```java
boolean won = false;
boolean lost = false;
```

These flags track the result of the current guess.

The input is parsed:

```java
guess = Integer.parseInt(enter.getText());
```

If the input is not a number, the method catches the error, displays `Invalid entry`, clears the field, and returns.

After a valid number is entered, the attempt count increases:

```java
attempt += 1;
```

The labels are updated:

```java
current.setText("Current Attempts: " + attempt);
remaining.setText("Remaining Attempts: " + (10 - attempt));
```

The input field is cleared:

```java
enter.setText("");
```

Then the method checks whether the guess is outside the valid range:

```java
if (guess < 0 || guess > easyOrhard)
```

If the guess is correct, the `won` flag becomes true:

```java
else if (guess == hidden)
{
    won = true;
}
```

If the guess is greater than the hidden number, the message becomes `Too High`. If the guess is less than the hidden number, the message becomes `Too Low`.

The method also checks whether the player has used all 10 attempts:

```java
if (attempt == 10 && !won)
{
    lost = true;
}
```

When the game ends, the submit button is disabled:

```java
if (won || lost)
{
    submit.setDisable(true);
}
```

Then a modal result dialog is shown for either the win case or the loss case.

## Game Logic Explanation

The game follows this algorithm:

1. The player chooses easy or hard mode.
2. The app resets the attempt count to `0`.
3. The app generates a random hidden number.
4. The player enters a guess.
5. The app validates that the input is not blank.
6. The app validates that the input is a number.
7. The app increases the attempt count.
8. The app checks whether the number is in range.
9. The app compares the guess to the hidden number.
10. The app displays a hint.
11. If the guess is correct, the player wins.
12. If the attempt count reaches 10 without a correct guess, the player loses.
13. The app saves a score record.
14. The app shows a result dialog.
15. The player can play again or return to the menu.

### Random Number Generation

Easy mode:

```java
int hidden = random.nextInt(0, 51);
```

Hard mode:

```java
int hidden = random.nextInt(0, 101);
```

The second value is exclusive. That is why easy mode uses `51` to include `50`, and hard mode uses `101` to include `100`.

### Attempt Tracking

The field:

```java
int attempt = 0;
```

belongs to the `Game` class. It tracks the number of guesses used in the current round.

It is reset at the beginning of each new game screen:

```java
attempt = 0;
```

It increases after each valid numeric guess:

```java
attempt += 1;
```

The app allows 10 attempts:

```java
if (attempt == 10 && !won)
```

### Win Condition

The player wins when:

```java
guess == hidden
```

When this happens:

- `won` becomes true.
- The score is written to a score file.
- The submit button is disabled.
- A match summary dialog appears.
- The player can choose `Yes` to play again.
- The player can choose `No` to return to the home screen.

### Loss Condition

The player loses when:

```java
attempt == 10 && !won
```

When this happens:

- `lost` becomes true.
- The secret number is shown in the dialog.
- The score is written to a score file.
- The submit button is disabled.
- The player can choose whether to play again.

### Input Validation

The first validation checks blank input:

```java
if (enter.getText().isBlank())
{
    return;
}
```

This means empty guesses do not count as attempts.

The second validation checks non-numeric input:

```java
try
{
    guess = Integer.parseInt(enter.getText());
}
catch (NumberFormatException e)
{
    message.setText("Invalid entry");
    enter.setText("");
    return;
}
```

This also does not count as an attempt because the method returns before `attempt += 1`.

The third validation checks range:

```java
if (guess < 0 || guess > easyOrhard)
```

This input does count as an attempt because it is a valid number, even though it is outside the selected mode range.

## Score System Explanation

The score system is simple text-file storage.

Easy scores are stored in:

```text
bestscore.txt
```

Hard scores are stored in:

```text
bestscorehard.txt
```

Each saved score is just the number of attempts used in one completed game.

Example:

```text
1
4
8
10
```

The best score is the smallest number because it means the player guessed the hidden number quickly.

### Saving Scores

Scores are saved with `FileWriter` and `PrintWriter`.

The append mode is enabled by passing `true`:

```java
new FileWriter("bestscore.txt", true)
```

This means a new score is added to the end of the file instead of replacing old scores.

The score is written like this:

```java
file.write(attempt + "\n");
```

The loss path also writes `10`, because the game ends after 10 attempts.

### Reading Scores

Scores are read with:

```java
Scanner file = new Scanner(new File("bestscore.txt"));
```

The code loops while the file has another line:

```java
while (file.hasNext()) {
    line = file.nextLine();
    arrayList.add(Integer.parseInt(line));
}
```

For `showTop5`, the scores are parsed into integers and sorted.

For `showAll`, the file lines are simply joined into display text.

### Deleting Scores

The delete buttons clear score files by opening a `PrintWriter` and immediately closing it:

```java
new PrintWriter("bestscore.txt").close();
```

This overwrites the file with empty content.

## JavaFX Layout Explanation

The project uses several JavaFX layout panes.

### `VBox`

`VBox` arranges controls vertically. It is used for the main menu layout, instruction screen content, game screen content, attempt label grouping, and best score controls.

Example:

```java
VBox main = new VBox(35);
main.setAlignment(Pos.CENTER);
```

### `HBox`

`HBox` arranges controls horizontally. It is used for home screen button rows, score text areas, delete buttons, and yes/no buttons in result dialogs.

Example:

```java
HBox hBox1 = new HBox(30);
hBox1.setAlignment(Pos.CENTER);
```

### `StackPane`

`StackPane` layers nodes on top of each other. It is used for placing controls over background images and placing labels over rectangles.

Example:

```java
StackPane paneForImage = new StackPane();
paneForImage.getChildren().addAll(bg, main);
```

The background is added first, so it stays behind the UI controls.

### `BorderPane`

`BorderPane` divides a layout into top, bottom, left, right, and center areas. It is used for game screen attempt labels, best score screen sections, and result dialog layout.

Example:

```java
borderPane.setCenter(vBox);
borderPane.setBottom(vBox1);
borderPane.setTop(hboxForLabel);
```

### `Rectangle`

`Rectangle` is used as a simple background shape behind labels.

Example:

```java
Rectangle rectangle = new Rectangle(173.5, 40);
rectangle.setFill(Color.WHITE);
```

This gives the attempt labels a visible background.

## Resource and Image Handling

All image files are stored in:

```text
src/main/resources
```

The current images are:

| Image | Used By |
| --- | --- |
| `floatingNumbers.png` | Home screen |
| `instruction.png` | Instructions screen |
| `easy.png` | Easy mode screen |
| `hard.png` | Hard mode screen |
| `bestscore.png` | Best score screen |
| `lightimage.png` | Win/loss dialog |

Images are loaded using:

```java
new Image(getClass().getResource("/floatingNumbers.png").toExternalForm())
```

This works because files inside `src/main/resources` are copied to the classpath when Maven builds or runs the project.

The code uses:

```java
bg.setPreserveRatio(true);
bg.setSmooth(true);
```

`setPreserveRatio(true)` keeps the original image ratio instead of stretching it unevenly. `setSmooth(true)` improves visual quality when the image is scaled.

## Files Used for Saved Scores

The project has two score files in the project root:

```text
bestscore.txt
bestscorehard.txt
```

These files are not inside `src/main/resources` because they are runtime data, not static application resources.

Text files are simple and easy to understand. For a small desktop game, they are enough because the saved data is only a list of attempt counts.

Advantages:

- Easy to read manually.
- Easy to write from Java.
- No database setup required.
- Good for small local projects.

Limitations:

- No player names are stored.
- No dates are stored.
- No protection against invalid manual edits.
- File paths are relative to the working directory.

The code uses file names like:

```java
new File("bestscore.txt")
```

This means the file is read from the current working directory. When running from the project root, this works because the files are located there.

## Important Current Behavior

### Blank input does not count as an attempt

If the input field is blank, `checkGuess` returns immediately:

```java
if (enter.getText().isBlank())
{
    return;
}
```

### Non-numeric input does not count as an attempt

If the user enters text such as `abc`, the code catches `NumberFormatException`, displays `Invalid entry`, clears the field, and returns.

### Out-of-range numeric input does count as an attempt

If the user enters `90` in easy mode, the input is numeric but outside `0-50`. The program displays `Number out of range`, but the attempt has already increased.

### The game disables Submit after win or loss

After the game ends:

```java
submit.setDisable(true);
```

This prevents the player from submitting more guesses after the result has already been decided.

### Hard-mode win score path should be checked

In the current `checkGuess` method, the hard-mode loss path writes to:

```text
bestscorehard.txt
```

However, the hard-mode win branch currently writes to:

```text
bestscore.txt
```

That means hard-mode wins may be saved in the easy score file, while hard-mode losses are saved in the hard score file. If the desired behavior is to store all hard-mode results in `bestscorehard.txt`, the hard-mode win branch should be adjusted.

## Possible Improvements

The current project is functional and easy to follow. These improvements could make it stronger.

### 1. Separate duplicated easy and hard screen code

`easyGame` and `hardGame` are very similar. They could be combined into one method:

```java
createGameScreen(Stage stage, int maxNumber, String title, String backgroundImage)
```

This would reduce repeated code.

### 2. Create constants for repeated values

Values like `10`, `50`, `100`, `700`, and `600` appear directly in the code. Constants would make the meaning clearer:

```java
private static final int MAX_ATTEMPTS = 10;
private static final int EASY_MAX = 50;
private static final int HARD_MAX = 100;
```

### 3. Use separate score helper methods

Score reading and writing could be moved into helper methods such as:

```java
saveScore(String fileName, int attempts)
readScores(String fileName)
clearScores(String fileName)
```

This would make `checkGuess` and `bestScore` shorter.

### 4. Store score metadata

The score files could store more information:

```text
mode,attempts,date
easy,4,2026-07-14
hard,7,2026-07-14
```

This would make the best score screen more informative.

### 5. Add unit tests for score logic

The project includes JUnit dependencies, but no tests are currently present. Tests could verify score sorting, top 5 selection, file reading behavior, file clearing behavior, and guess comparison behavior.

### 6. Improve file location for saved data

Instead of writing score files to the working directory, the app could save data under a user-specific application folder.

### 7. Add reset/play-again handling without duplicated dialog code

The win and loss dialogs share similar code. A helper method could build the result dialog and accept the result message as a parameter.

## Conclusion

This project is a complete JavaFX number guessing game. It demonstrates the main parts of a desktop GUI program:

- Creating windows and scenes.
- Building screens with JavaFX layouts.
- Styling controls.
- Loading images from resources.
- Handling button events.
- Reading user input.
- Validating input.
- Running game logic.
- Saving and reading local files.
- Showing modal dialogs.

The main class, `Game.java`, contains the full application flow. The code starts at `main`, launches JavaFX, opens the home screen, lets the user choose a mode, generates a hidden number, checks guesses, tracks attempts, saves scores, and displays records.

Overall, the application is a strong small JavaFX project because it includes UI design, user interaction, random number generation, file handling, and persistent data storage in one understandable program.
