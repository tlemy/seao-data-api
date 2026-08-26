package ca.seao.data_api.Dao;

public class Supplier
{
	private Integer awardId;

    private String seaoName;

    private String seaoId;
    
    private Long amountCents;

    public Supplier(Integer awardId, String seaoName, String seaoId, Long amountCents)
    {
        this.awardId = awardId;
        this.seaoName = seaoName;
        this.seaoId = seaoId;
        this.amountCents = amountCents;
    }

    public Integer getAwardId()
    {
        return awardId;
    }

    public String getSeaoName()
    {
        return seaoName;
    }

    public String getSeaoId()
    {
        return seaoId;
    }
    
    public Long getAmountCents()
    {
    	return amountCents;
    }
}
