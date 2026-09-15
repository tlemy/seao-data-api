package ca.seao.data_api.Dao;

import java.util.Date;

public class TenderPerMonth
{
	private int num;
	
	private Date yearMonth;
	
	public TenderPerMonth(int num, Date yearMonth)
	{
		this.num = num;
		this.yearMonth = yearMonth;
	}
	
	public int getNum()
	{
		return num;
	}

	public void setNum(int num)
	{
		this.num = num;
	}

	public Date getYearMonth()
	{
		return yearMonth;
	}

	public void setYearMonth(Date yearMonth)
	{
		this.yearMonth = yearMonth;
	}
}
