package com.ashokit.Service;

import com.ashokit.entity.CitizenPlan;
import com.ashokit.request.SearchRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;


public interface ReportService {
    public List<String> getPlanNames();

    public List<String> getPlanStatus();

    public List<CitizenPlan> search(SearchRequest request);

    public Boolean exportExcel(HttpServletResponse response) throws Exception;

    public Boolean exportPdf(HttpServletResponse response, SearchRequest request) throws Exception;

}
