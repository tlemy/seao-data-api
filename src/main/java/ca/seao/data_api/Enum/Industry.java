package ca.seao.data_api.Enum;

public enum Industry
{
	ALL("all", 0),
	LOGISTICS("logistics", 1);
	
	private String label;
	
	private int value;
	
	private Industry(String label, int value)
	{
		this.label = label;
		this.value = value;
	}
	
	public static Industry valueOf(int value)
	{
		switch (value)
		{
			case 0:
				return ALL;
			default:
				return ALL;
		}
	}
	
	public String getLabel()
	{
		return this.label;
	}
	
	public int getValue()
	{
		return this.value;
	}
}
