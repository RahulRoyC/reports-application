package com.ashokit.Service;

import com.ashokit.entity.CitizenPlan;
import com.ashokit.repository.CitizenPlanRepo;
import com.ashokit.request.SearchRequest;
import com.ashokit.util.EmailSender;
import com.ashokit.util.ExcelGenerator;
import com.ashokit.util.PdfGenerator;
import com.lowagie.text.*;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import java.awt.*;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmailSender emailSender;

    @Autowired
    private PdfGenerator pdfGenerator;

    @Autowired
    private ExcelGenerator excelGenerator;

    @Autowired
    private CitizenPlanRepo citizenPlanRepo;

    @Override
    public List<String> getPlanNames() {
        List <String> planNames= citizenPlanRepo.getPlanNames();
        return planNames;
    }

    @Override
    public List<String> getPlanStatus() {
        List <String> planStatus= citizenPlanRepo.getStatus();
        return planStatus;
    }

    @Override
    public List<CitizenPlan> search(SearchRequest request) {

        CitizenPlan entity = new CitizenPlan();
        if(null!=request.getPlanName() && !"".equals(request.getPlanName())){
            entity.setPlanName(request.getPlanName());
        }
        if(null!=request.getPlanStatus() && !"".equals(request.getPlanStatus())){
            entity.setPlanStatus(request.getPlanStatus());
        }
        if(null!=request.getGender() && !"".equals(request.getGender())){
            entity.setGender(request.getGender());
        }
        if(null!=request.getStartDate() && !"".equals(request.getStartDate())){
            String startDate = request.getStartDate();
            DateTimeFormatter dateTimeFormatter= DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate localDate = LocalDate.parse(startDate, dateTimeFormatter);
            entity.setPlanStartDate(localDate);
        }
        if(null!=request.getEndDate() && !"".equals(request.getEndDate())){
            String endDate = request.getEndDate();
            DateTimeFormatter dateTimeFormatter= DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate localDate = LocalDate.parse(endDate, dateTimeFormatter);
            entity.setPlanEndDate(localDate);
        }
        return citizenPlanRepo.findAll(Example.of(entity));
    }

    @Override
    public Boolean exportExcel(HttpServletResponse response) throws Exception {
        File f = new File("Plans.xls");
        List<CitizenPlan> plans = citizenPlanRepo.findAll();
        excelGenerator.generate(response, plans,f);
        String subject =" Test email subject";
        String body ="<h1>Test email body</h1>";
        String to = "rahulrycd@gmail.com";
        emailSender.sendEmail(subject,body,to,f);
        f.delete();
        return true;
    }

    @Override
    public Boolean exportPdf(HttpServletResponse response, SearchRequest request) throws Exception {
        File f = new File("Plans.pdf");
        List<CitizenPlan> plans = citizenPlanRepo.findAll();
        pdfGenerator.generate(response, plans,f);

        String subject =" Test email subject";
        String body ="<h1>Test email body</h1>";
        String to = "rahulrycd@gmail.com";
        emailSender.sendEmail(subject,body,to,f);

        f.delete();

        return true;
    }
}
