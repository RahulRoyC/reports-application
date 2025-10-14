package com.ashokit.Controller;

import com.ashokit.Service.ReportService;
import com.ashokit.entity.CitizenPlan;
import com.ashokit.request.SearchRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CitizenController {

    @Autowired
    private ReportService reportService;

    @PostMapping("/search")
    public String handleSearch(@ModelAttribute("search") SearchRequest searchRequest, Model model){
        List<CitizenPlan>plans = reportService.search(searchRequest);
        model.addAttribute("plans", plans);
        extracted(model);
        return "index";
    }
    /**
     * this method is used for load index page
     * */
    @GetMapping("/")
    public String indexPage(Model model){
        model.addAttribute("search", new SearchRequest());
        extracted(model);
        return "index";
    }

    @GetMapping("/excel")
    public void excelExport(HttpServletResponse response){
        response.setContentType("application/octet-stream");
        response.addHeader("Content-Disposition", "attachment;filename=Plans.xls");
        try {
            reportService.exportExcel(response);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    @GetMapping("/pdf")
    public void pdfExport(HttpServletResponse response, SearchRequest request) throws Exception {
        response.setContentType("application/pdf");
        response.addHeader("Content-Disposition", "attachment;filename=Plans.pdf");
        reportService.exportPdf(response, request);
    }

    private void extracted(Model model) {
        model.addAttribute("names", reportService.getPlanNames());
        model.addAttribute("status", reportService.getPlanStatus());
    }
}
