package ca.seao.data_api.Controller;

import org.springframework.web.bind.annotation.RestController;

import ca.seao.data_api.Dao.Supplier;
import ca.seao.data_api.Service.SupplierService;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@CrossOrigin
@RestController
@RequestMapping("/supplier")
public class SupplierController
{
	private final SupplierService supplierService;

	SupplierController(SupplierService supplierService)
	{
		this.supplierService = supplierService;
	}
	
	@GetMapping("multi-with-amount")
	public List<Supplier> getMultipleWithAmount(@RequestParam Long maxAmount, @RequestParam int limit)
	{
		return supplierService.getMultipleWithAmount(maxAmount, limit);
	}
}
