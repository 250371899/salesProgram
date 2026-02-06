module NewJavaFXwithSceneTemplate {
	requires javafx.controls;
	requires  javafx.fxml;
	requires transitive javafx.graphics;
	requires javafx.base;
	requires junit;
	

	exports gui;
	opens gui to  javafx.fxml;
	opens sales to javafx.base, junit; 
}
