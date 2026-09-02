package ca.seao.data_api.Service;

import java.util.List;

import org.springframework.stereotype.Repository;

import ca.seao.data_api.Dao.Supplier;
import ca.seao.data_api.Repository.SupplierRepository;

@Repository
public class SupplierService
{
	private SupplierRepository repo;
	
	public SupplierService(SupplierRepository repo)
	{
		this.repo = repo;
	}
	
	public List<Supplier> getMultipleWithAmount(Long maxAmount, int limit)
	{
		return repo.selectMultipleWithAmount(maxAmount, limit);
	}
}
