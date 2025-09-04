import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;

public class FirstJavaFX extends Application {

    public void start(Stage stage) {
	stage.setTitle("CS400");
	Label quote = new Label(
	    "The key to making programs fast\n"+
	    "is to make them do practically nothing.\n"+
	    ".. Mike Haertel "

	);
	quote.setLayoutX(10);
	quote.setLayoutY(10);

	Circle circle = new Circle(160,120,50);

	Polygon polygon  = new Polygon();
	polygon.getPoints().addAll( 160.0, 120.0, 210.0, 280.0, 110.0, 280.0);
	Group group = new Group(quote, circle, polygon);
	Scene scene = new Scene(group, 480, 320);
	stage.setScene(scene);
	stage.show();
   	
    }
    
    public static void main(String[] args) {
	Application.launch(args);
	System.out.println("Goodbye.");
    }
  
}

