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

public class TeamOfficialDashboardView 
{
    private final BorderPane root = new BorderPane();
    private final SessionManager session;

    public TeamOfficialDashboardView(SessionManager session) 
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

        Label title = new Label("Team Official Dashboard");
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

        Label nav = new Label("Team Actions");
        nav.setStyle("-fx-font-weight: bold;");

        Button btnRoster       = new Button("Manage Roster (stub)");
        Button btnSubmitRoster = new Button("Submit Roster for Approval (stub)");
        Button btnSchedule     = new Button("View Schedule (stub)");
        Button btnGameChange   = new Button("Request Game Change (stub)");
        Button btnInjury       = new Button("Report Injury/Status (stub)");
        Button btnLogout       = new Button("Log Out");

        for (Button b : new Button[]{btnRoster, btnSubmitRoster, btnSchedule, btnGameChange, btnInjury, btnLogout}) 
        {
            b.setMaxWidth(Double.MAX_VALUE);
        }

        side.getChildren().addAll(
            nav, btnRoster, btnSubmitRoster, btnSchedule, btnGameChange, btnInjury,
            new Separator(), btnLogout
        );

        VBox content = new VBox(10);
        content.setPadding(new Insets(18));
        Label welcome = new Label("Welcome, Team Official. Choose an action on the left to continue.");
        content.getChildren().add(welcome);

        btnRoster.setOnAction(e -> setContent(content, "Roster Management placeholder: add/edit players, jersey numbers."));
        btnSubmitRoster.setOnAction(e -> setContent(content, "Submit Roster placeholder: lock current roster, send to League Official for approval."));
        btnSchedule.setOnAction(e -> setContent(content, "Schedule placeholder: upcoming games with opponent, date/time, venue."));
        btnGameChange.setOnAction(e -> setContent(content, "Game Change Request placeholder: propose reschedule, supply reason and availability."));
        btnInjury.setOnAction(e -> setContent(content, "Injury/Status Report placeholder: note player status, expected return date, documentation."));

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
        return String.format("%s %s  •  %s (%s)", u.getFirstName(), u.getLastName(), u.getUserId(), Roles.TO);
    }
}
