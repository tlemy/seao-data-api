package ca.seao.data_api.DataSource;

import java.sql.Connection;

public interface DataSource
{
    public Connection getConnection();
}
