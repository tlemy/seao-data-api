package ca.seao.data_api.DataSource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.context.annotation.Configuration;

import ca.seao.data_api.Config.ApplicationConfig;

@Configuration
public class SeaoDataSource implements DataSource
{
    private Connection conn;

    public SeaoDataSource(ApplicationConfig config)
    {
    	String url = String.format("%s?user=%s&password=%s&ssl=false", config.getDbUrl(), config.getDbUser(), config.getDbPass());
    	
    	try 
    	{
			conn = DriverManager.getConnection(url);
		} 
    	catch (SQLException e)
    	{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

    public Connection getConnection()
    {
        return this.conn;
    }
}
