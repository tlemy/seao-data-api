package ca.seao.data_api.Service;

import java.util.List;

import org.springframework.stereotype.Repository;

import ca.seao.data_api.Dao.TenderPerMonth;
import ca.seao.data_api.Enum.Industry;
import ca.seao.data_api.Repository.TenderRepository;

@Repository
public class TenderService
{
	private TenderRepository repo;
	
	public TenderService(TenderRepository repo)
	{
		this.repo = repo;
	}
	
	public List<TenderPerMonth> getTendersPerMonth(Industry industry)
	{
		switch (industry)
		{
		case ALL:
			return repo.selectTendersPerMonthForAll();
		default:
			return repo.selectTendersPerMonthForAll();
		}
	}
}
