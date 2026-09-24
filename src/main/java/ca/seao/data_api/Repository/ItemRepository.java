package ca.seao.data_api.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Repository;

import ca.seao.data_api.Config.ApplicationConfig;
import ca.seao.data_api.Dao.Item;
import ca.seao.data_api.DataSource.SeaoDataSource;

@Repository
public class ItemRepository
{
	private final SeaoDataSource src;
	
	private final ApplicationConfig conf;
    
    public ItemRepository(SeaoDataSource src, ApplicationConfig conf)
    {
        this.src = src;
        this.conf = conf;
    }
    
    public List<Item> selectItemsForSupplier(String supName)
    {
    	List<Item> items = new LinkedList<>();
    	
    	try (PreparedStatement stmt = src.getConnection().prepareStatement(conf.getItemsForSupplier()))
    	{
    		stmt.setString(1, supName);
    		
    		try (ResultSet rs = stmt.executeQuery())
    		{
    			while (rs.next())
    			{
    				items.add(new Item(
    						rs.getString("class_id"),
    						rs.getString("class_desc"),
    						rs.getString("title"),
    						rs.getString("procurement_method"),
    						rs.getString("procurement_category"),
    						rs.getString("seao_status"),
    						rs.getString("buyer"),
    						rs.getString("seller"),
    						rs.getInt("amount"),
    						rs.getDate("start_date")));
    			}
    		}
    	}
    	catch (SQLException e)
		{
			// TODO: error in Error repo
			e.printStackTrace();
		}
    	return items;
    }
}
