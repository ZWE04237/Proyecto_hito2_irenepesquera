/**
* Clase App.java
*
* @author Irene Pesquera García
* @version 1.0
*/

package com.mycompany.vista;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import config.StageManager;
import javafx.application.Application;
import javafx.stage.Stage;
import view.FxmlView;

@SpringBootApplication(scanBasePackages = {"com.mycompany", "config", "controller"})
public class App extends Application {

	protected ConfigurableApplicationContext springContext;
	protected StageManager stageManager;

	@Override
	public void init() throws Exception {
		springContext = springBootApplicationContext();
	}

	public static void main(final String[] args) {
		Application.launch(App.class, args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		stageManager = springContext.getBean(StageManager.class, primaryStage);
		primeraEscena();
	}

	@Override
	public void stop() throws Exception {
		springContext.close();
	}

	protected void primeraEscena() {
		stageManager.switchScene(FxmlView.LOGIN);
	}

	private ConfigurableApplicationContext springBootApplicationContext() {
		SpringApplicationBuilder builder = new SpringApplicationBuilder(App.class);
		String[] args = getParameters().getRaw().stream().toArray(String[]::new);
		return builder.run(args);
	}
}
