package ca.seao.data_api.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Repository;

import ca.seao.data_api.Config.ApplicationConfig;
import ca.seao.data_api.Dao.Supplier;
import ca.seao.data_api.DataSource.SeaoDataSource;

@Repository
public class SupplierRepository 
{	
	private final SeaoDataSource src;
	
	private final ApplicationConfig conf;

	public SupplierRepository(SeaoDataSource src, ApplicationConfig conf)
	{
		this.src = src;
		this.conf = conf;
	}
	
	public List<Supplier> selectMultipleWithAmount(int minAmount, int limit)
	{
		try (PreparedStatement stmt = src.getConnection().prepareCall(conf.getSupplierMultiSelectWithAmount()))
		{
			stmt.setInt(1, minAmount);
			stmt.setInt(2, limit);
			
			try (ResultSet rs = stmt.executeQuery())
			{
				List<Supplier> suppliers = new LinkedList<>();
						
				while (rs.next())
				{
					Long amountCents = Long.parseLong(rs.getString("amount_cents"));
					suppliers.add(new Supplier(null, rs.getString("supplier_name"), null, amountCents));
				}
				return suppliers;
			}
		}
		catch (SQLException e)
		{
			// TODO: error in Error repo
			e.printStackTrace();
		}
		return null;
	}
}
