package ca.seao.data_api.Dao;

import java.sql.Date;

public class Item
{
	private String classId;
	
	private String classDesc;
	
	private String title;
	
	private String procurementMethod;
	
	private String procurementCategory;
	
	private String seaoStatus;
	
	private String buyer;
	
	private String seller;
	
	private int amount;
	
	private Date startDate;
	
	public Item(String classId, String classDesc, String title, 
				String procurementMethod, String procurementCategory,
				String seaoStatus, String buyer, String seller, int amount, Date startDate)
	{
		this.classId = classId;
		this.classDesc = classDesc;
		this.title = title;
		this.procurementMethod = procurementMethod;
		this.procurementCategory = procurementCategory;
		this.seaoStatus = seaoStatus;
		this.buyer = buyer;
		this.seller = seller;
		this.amount = amount;
		this.startDate = startDate;
	}
	
	public String getClassId()
	{
		return classId;
	}

	public String getClassDesc()
	{
		return classDesc;
	}

	public String getTitle()
	{
		return title;
	}

	public String getProcurementMethod()
	{
		return procurementMethod;
	}

	public String getProcurementCategory()
	{
		return procurementCategory;
	}

	public String getSeaoStatus()
	{
		return seaoStatus;
	}

	public String getBuyer()
	{
		return buyer;
	}

	public String getSeller()
	{
		return seller;
	}

	public int getAmount()
	{
		return amount;
	}

	public Date getStartDate()
	{
		return startDate;
	}
}
