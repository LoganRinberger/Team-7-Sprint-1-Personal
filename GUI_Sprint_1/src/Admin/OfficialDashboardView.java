package Admin;

import application.SessionManager;
import application.User;
import application.Roles;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

public class OfficialDashboardView {
    private final BorderPane root = new BorderPane();
    private final SessionManager session;

    public OfficialDashboardView(SessionManager session) 
    {
        this.session = session;
        build();
    }

    public Node getRoot() { return root; }

    
    //AI Generated (ChatGPT), Modified Somewhat
    private void build() 
    {
        HBox header = new HBox();
        header.setPadding(new Insets(14));
        header.setSpacing(12);
        header.setAlignment(Pos.CENTER_LEFT);
        Label title = new Label("League Official Dashboard");
        title.setFont(Font.font(22));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label userInfo = new Label(userLine());
        header.getChildren().addAll(title, spacer, userInfo);

        //Sidebar
        VBox side = new VBox(8);
        side.setPadding(new Insets(14));
        side.setPrefWidth(260);
        side.setStyle("-fx-background-color: #f6f7f9; -fx-border-color: #e3e5e8; -fx-border-width: 0 1 0 0;");

        Label nav = new Label("Official Actions");
        nav.setStyle("-fx-font-weight: bold;");

        Button btnViewSchedule  = new Button("View Schedule (stub)");
        Button btnRecordResult  = new Button("Record Game Result (stub)");
        Button btnEligibility   = new Button("Player Eligibility Check (stub)");
        Button btnIncidents     = new Button("File Incident/Report (stub)");
        Button btnLogout        = new Button("Log Out");

        for (Button b : new Button[]{btnViewSchedule, btnRecordResult, btnEligibility, btnIncidents, btnLogout}) 
        {
            b.setMaxWidth(Double.MAX_VALUE);
        }

        side.getChildren().addAll(nav, btnViewSchedule, btnRecordResult, btnEligibility, btnIncidents,
                                  new Separator(), btnLogout);

        VBox content = new VBox(10);
        content.setPadding(new Insets(18));
        Label welcome = new Label("Welcome, League Official. Choose an action on the left to continue.");
        content.getChildren().add(welcome);

        btnViewSchedule.setOnAction(e -> setContent(content,
            "Schedule view placeholder: list of upcoming games, locations, and assigned officials."));
        btnRecordResult.setOnAction(e -> setContent(content,
            "Record Game Result placeholder: select game, enter final score, basic validation."));
        btnEligibility.setOnAction(e -> setContent(content,
            "Player Eligibility placeholder: view roster status, mark approvals/flags."));
        btnIncidents.setOnAction(e -> setContent(content,
            "Incident Report placeholder: capture notes, team/game reference, submit."));

        btnLogout.setOnAction(e -> 
        {
            session.logout();
            Alert a = new Alert(Alert.AlertType.INFORMATION, "You have been logged out.");
            a.setHeaderText("Logout");
            a.showAndWait();
        });

        root.setTop(header);
        root.setLeft(side);
        root.setCenter(content);
    }
    //End of AI Generation
    
    
    private void setContent(VBox content, String msg) 
    {
        content.getChildren().setAll(new Label(msg));
    }

    private String userLine() 
    {
        User u = session.getCurrentUser();
        if (u == null) return "Not signed in";
        return String.format("%s %s  •  %s (%s)", u.getFirstName(), u.getLastName(), u.getUserId(), Roles.LO);
    }
}
