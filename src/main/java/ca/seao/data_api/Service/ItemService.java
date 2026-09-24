package ca.seao.data_api.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import ca.seao.data_api.Dao.Item;
import ca.seao.data_api.Repository.ItemRepository;

@Service
public class ItemService
{
	private ItemRepository repo;
	
	public ItemService(ItemRepository repo)
	{
		this.repo = repo;
	}
	
	public List<Item> getItemsForSupplier(String supplierName)
	{
		return repo.selectItemsForSupplier(supplierName);
	}
}
