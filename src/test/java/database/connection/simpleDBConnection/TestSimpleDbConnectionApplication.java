package database.connection.simpleDBConnection;

import app.Application;
import org.springframework.boot.SpringApplication;

public class TestSimpleDbConnectionApplication {

	public static void main(String[] args) {
		SpringApplication.from(Application::main).with(TestcontainersConfiguration.class).run(args);
	}

}
