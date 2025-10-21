package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import java.util.function.Consumer;

public class LoginView 
{
    private final BorderPane root = new BorderPane();
    private final LoginController controller;
    private final Consumer<Boolean> onLoginResult;

    public LoginView(LoginController controller, Consumer<Boolean> onLoginResult) 
    {
        this.controller = controller;
        this.onLoginResult = onLoginResult;
        build();
    }

    public Node getRoot() { return root; }

    private void build() 
    {
        Label title = new Label("LMS Login");
        title.setFont(Font.font(24));

        TextField tfFirst = new TextField(); tfFirst.setPromptText("First name");
        TextField tfLast  = new TextField(); tfLast.setPromptText("Last name");
        HBox nameRow = row(tfFirst, tfLast);

        TextField tfUserId = new TextField(); tfUserId.setPromptText("User ID (e.g., la001)");

        PasswordField pf = new PasswordField(); pf.setPromptText("Password");
        TextField tfShow = new TextField();
        tfShow.setManaged(false); tfShow.setVisible(false);
        tfShow.managedProperty().bind(tfShow.visibleProperty());
        tfShow.textProperty().bindBidirectional(pf.textProperty());
        CheckBox show = new CheckBox("Show password");
        show.selectedProperty().addListener((o,w,is) -> 
        {
            pf.setVisible(!is); pf.setManaged(!is);
            tfShow.setVisible(is);
        });
        
        VBox pwdBox = new VBox(6, pf, tfShow, show);

        ToggleGroup roles = new ToggleGroup();
        RadioButton rbLA = rb("League Admin (LA)", Roles.LA, roles);
        RadioButton rbLO = rb("League Official (LO)", Roles.LO, roles);
        RadioButton rbTO = rb("Team Official (TO)", Roles.TO, roles);
        rbTO.setSelected(true);
        VBox roleBox = new VBox(6, new Label("I am logging in as:"), rbLA, rbLO, rbTO);

        Label help = new Label(PasswordPolicy.description());
        help.setStyle("-fx-text-fill: #666;");

        Button login = new Button("Login");
        Button clear = new Button("Clear");
        HBox actions = new HBox(10, login, clear);
        actions.setAlignment(Pos.CENTER_RIGHT);

        GridPane form = new GridPane();
        form.setHgap(12); form.setVgap(12);
        form.add(new Label("First / Last:"), 0, 0); form.add(nameRow, 1, 0);
        form.add(new Label("User ID:"),      0, 1); form.add(tfUserId, 1, 1);
        form.add(new Label("Password:"),     0, 2); form.add(pwdBox, 1, 2);
        form.add(new Label("Role:"),         0, 3); form.add(roleBox, 1, 3);
        form.add(help, 1, 4);
        form.add(actions, 1, 5);

        root.setTop(wrap(title));
        root.setCenter(form);
        root.setPadding(new Insets(18));

        clear.setOnAction(e -> 
        {
            tfFirst.clear(); tfLast.clear(); tfUserId.clear(); pf.clear(); rbTO.setSelected(true);
        });

        login.setOnAction(e -> 
        {
            String role = roles.getSelectedToggle() == null
                    ? null
                    : roles.getSelectedToggle().getUserData().toString();
            boolean ok = controller.tryLogin(
                tfFirst.getText().trim(),
                tfLast.getText().trim(),
                tfUserId.getText().trim(),
                pf.getText(),
                role
            );
            if (onLoginResult != null) 
            {
                onLoginResult.accept(ok);
            }
        });
    }

    private static RadioButton rb(String label, String value, ToggleGroup g) 
    {
        RadioButton rb = new RadioButton(label);
        rb.setUserData(value);
        rb.setToggleGroup(g);
        return rb;
    }

    private static HBox row(Node... nodes) 
    {
        HBox hb = new HBox(10, nodes);
        hb.setAlignment(Pos.CENTER_LEFT);
        return hb;
    }

    private static VBox wrap(Node n) 
    {
        VBox vb = new VBox(n);
        vb.setAlignment(Pos.CENTER);
        vb.setPadding(new Insets(12, 12, 18, 12));
        return vb;
    }
}
