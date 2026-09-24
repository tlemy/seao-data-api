package ca.seao.data_api.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ConfigurationProperties
@PropertySource("classpath:application.properties")
public class ApplicationConfig
{
	@Value("${data.seao.db}")
    private String dbUrl;

	@Value("${data.seao.user}")
	private String dbUser;

	@Value("${data.seao.pass}")
    private String dbPass;
	
	@Value("${data.sql.supplier.multi.select.with.amount}")
	private String supplierMultiSelectWithAmount;
	
	@Value("${data.sql.tender.month.count.all}")
	private String tenderPerMonthAll;
	
	@Value("${data.sql.item.select.by.supplier}")
	private String itemsForSupplier;

	public String getDbUrl()
    {
        return dbUrl;
    }

    public String getDbUser()
    {
        return dbUser;
    }

    public String getDbPass()
    {
        return dbPass;
    }
    
    public String getSupplierMultiSelectWithAmount()
    {
		return supplierMultiSelectWithAmount;
	}
    
    public String getTenderPerMonthAll()
    {
		return tenderPerMonthAll;
	}
    
    public String getItemsForSupplier()
    {
    	return itemsForSupplier;
    }
}
