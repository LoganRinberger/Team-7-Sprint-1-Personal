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

public class AdminDashboardView 
{
    private final BorderPane root = new BorderPane();
    private final SessionManager session;

    public AdminDashboardView(SessionManager session) 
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
        Label title = new Label("League Admin Dashboard");
        title.setFont(Font.font(22));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label userInfo = new Label(userLine());
        header.getChildren().addAll(title, spacer, userInfo);

        //Sidebar
        VBox side = new VBox(8);
        side.setPadding(new Insets(14));
        side.setPrefWidth(240);
        side.setStyle("-fx-background-color: #f6f7f9; -fx-border-color: #e3e5e8; -fx-border-width: 0 1 0 0;");

        Label nav = new Label("Admin Actions");
        nav.setStyle("-fx-font-weight: bold;");

        Button btnManageUsers = new Button("Manage Users (stub)");
        Button btnCreateLeague = new Button("Create League (stub)");
        Button btnPolicies     = new Button("System Policies (stub)");
        Button btnLogout       = new Button("Log Out");

        btnManageUsers.setMaxWidth(Double.MAX_VALUE);
        btnCreateLeague.setMaxWidth(Double.MAX_VALUE);
        btnPolicies.setMaxWidth(Double.MAX_VALUE);
        btnLogout.setMaxWidth(Double.MAX_VALUE);

        side.getChildren().addAll(nav, btnManageUsers, btnCreateLeague, btnPolicies, new Separator(), btnLogout);

        VBox content = new VBox(10);
        content.setPadding(new Insets(18));
        Label welcome = new Label("Welcome, League Admin. Choose an action on the left to continue.");
        content.getChildren().add(welcome);

        btnManageUsers.setOnAction(e -> setContent(content, "User Management screen placeholder"));
        btnCreateLeague.setOnAction(e -> setContent(content, "Create League screen placeholder"));
        btnPolicies.setOnAction(e -> setContent(content, "Policies & Settings screen placeholder"));

        btnLogout.setOnAction(e -> {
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
        return String.format("%s %s  •  %s (%s)", u.getFirstName(), u.getLastName(), u.getUserId(), Roles.LA);
    }
}

