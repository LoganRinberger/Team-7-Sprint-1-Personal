package application;

import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import Admin.AdminDashboardView;
import Admin.OfficialDashboardView;
import Admin.TeamOfficialDashboardView;

public class Main extends Application 
{
    @Override
    public void start(Stage stage) 
    {
        stage.setTitle("League Management System – Login");

        AuthService authService = AuthService.demo();
        SessionManager session = new SessionManager();
        LoginController controller = new LoginController(authService, session);

        LoginView loginView = new LoginView(controller, ok -> 
        {
            if (!ok) return;
            User u = session.getCurrentUser();
            if (u == null) return;

            if (Roles.LA.equals(u.getRole())) 
            {
                AdminDashboardView adminView = new AdminDashboardView(session);
                stage.setScene(new Scene((Parent) adminView.getRoot(), 880, 560));
                stage.setTitle("LMS – League Admin");
            } 
            else if (Roles.LO.equals(u.getRole())) 
            {
                OfficialDashboardView offView = new OfficialDashboardView(session);
                stage.setScene(new Scene((Parent) offView.getRoot(), 880, 560));
                stage.setTitle("LMS – League Official");
            } 
            else if (Roles.TO.equals(u.getRole())) 
            {
                TeamOfficialDashboardView teamView = new TeamOfficialDashboardView(session);
                stage.setScene(new Scene((Parent) teamView.getRoot(), 880, 560));
                stage.setTitle("LMS – Team Official");
            }
        });

        stage.setScene(new Scene((Parent) loginView.getRoot(), 600, 440));
        stage.show();
    }

    public static void main(String[] args) 
    { launch(args); }
}
