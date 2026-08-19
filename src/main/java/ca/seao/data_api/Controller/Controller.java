package ca.seao.data_api.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class Controller
{
		
	@GetMapping("health")
	public String getHealth()
	{
		return "Up";
	}
	
	@GetMapping("awards")
	public String getAllAwards()
	{
		return "";
	}
}
