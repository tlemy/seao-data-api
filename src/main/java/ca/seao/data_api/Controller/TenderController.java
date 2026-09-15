package ca.seao.data_api.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ca.seao.data_api.Dao.TenderPerMonth;
import ca.seao.data_api.Enum.Industry;
import ca.seao.data_api.Service.TenderService;

@CrossOrigin
@RestController
@RequestMapping("/tender")
public class TenderController
{
	private final TenderService tenderService;

	TenderController(TenderService tenderService)
	{
		this.tenderService = tenderService;
	}
	
	@GetMapping("tenders-per-month")
	public List<TenderPerMonth> getMultipleWithAmount(@RequestParam int industry)
	{
		return tenderService.getTendersPerMonth(Industry.valueOf(industry));
	}
}
