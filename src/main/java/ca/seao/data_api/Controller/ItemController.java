package ca.seao.data_api.Controller;

import org.springframework.web.bind.annotation.RestController;

import ca.seao.data_api.Dao.Item;
import ca.seao.data_api.Service.ItemService;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@CrossOrigin
@RestController
@RequestMapping("/item")
public class ItemController
{
	private final ItemService itemService;

	ItemController(ItemService itemService)
	{
		this.itemService = itemService;
	}
	
	@GetMapping("items-for-supplier")
	public List<Item> getMultipleWithAmount(@RequestParam String supplier)
	{
		return itemService.getItemsForSupplier(supplier);
	}
}
