package ca.seao.data_api.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Repository;

import ca.seao.data_api.Config.ApplicationConfig;
import ca.seao.data_api.Dao.TenderPerMonth;
import ca.seao.data_api.DataSource.SeaoDataSource;

@Repository
public class TenderRepository 
{	
	private final SeaoDataSource src;
	
	private final ApplicationConfig conf;

	public TenderRepository(SeaoDataSource src, ApplicationConfig conf)
	{
		this.src = src;
		this.conf = conf;
	}
	
	public List<TenderPerMonth> selectTendersPerMonthForAll()
	{
		try (PreparedStatement stmt = src.getConnection().prepareCall(conf.getTenderPerMonthAll()))
		{
			try (ResultSet rs = stmt.executeQuery())
			{
				List<TenderPerMonth> tenders = new LinkedList<>();
						
				while (rs.next())
				{
					int num = rs.getInt("count");
					Date yearMonth = rs.getDate("tender_date");
					tenders.add(new TenderPerMonth(num, yearMonth));
				}
				return tenders;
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
