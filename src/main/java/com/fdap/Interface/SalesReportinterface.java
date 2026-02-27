package com.fdap.Interface;

import com.fdap.model.SalesRecord;
import java.sql.SQLException;
import java.util.List;

public interface SalesReportinterface {
    List<SalesRecord> getDailySalesReport() throws SQLException;
}
