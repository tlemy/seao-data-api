package ca.seao.data_api.Dao;

public class Role
{
    private int partyId;

    private String tagName;

    public Role(int partyId, String tagName)
    {
        this.partyId = partyId;
        this.tagName = tagName;
    }

    public int getPartyId()
    {
        return partyId;
    }

    public String getTagName()
    {
        return tagName;
    }
}
