package metier;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class SingletonConnection {
	private static Connection connection;

	static {
		try {
			Properties properties = new Properties();
			InputStream inputStream = SingletonConnection.class.getResourceAsStream("db.properties");
			if (inputStream == null) {
				throw new RuntimeException("Fichier db.properties introuvable dans le package metier");
			}
			properties.load(inputStream);

			String driver = properties.getProperty("db.driver");
			String url = properties.getProperty("db.url");
			String username = properties.getProperty("db.username");
			String password = properties.getProperty("db.password");

			Class.forName(driver);
			connection = DriverManager.getConnection(url, username, password);
			System.out.println("connexion reussie");
		 } catch (Exception e) {
			System.out.println("echec de connexion");
			e.printStackTrace();
		}
	}

	public static Connection getConnection() {
		return connection;
	}
}
