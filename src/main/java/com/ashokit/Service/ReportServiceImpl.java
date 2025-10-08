package com.ashokit.Service;

import com.ashokit.entity.CitizenPlan;
import com.ashokit.repository.CitizenPlanRepo;
import com.ashokit.request.SearchRequest;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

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
    public Boolean exportExcel(HttpServletResponse response) {
        List<CitizenPlan> allData =citizenPlanRepo.findAll();
        Workbook workbook = new HSSFWorkbook();
        Sheet sheet =workbook.createSheet("plans-data");
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Citizen Name");
        headerRow.createCell(2).setCellValue("Plan Name");
        headerRow.createCell(3).setCellValue("Plan Status");
        headerRow.createCell(4).setCellValue("Plan Start Date");
        headerRow.createCell(5).setCellValue("Plan Start EndDate");
        headerRow.createCell(6).setCellValue("Benefit Amount");

        List<CitizenPlan> alldata =citizenPlanRepo.findAll();

        int dataRowIndex = 1;

        for(CitizenPlan plan: alldata){
            Row dataRecords = sheet.createRow(dataRowIndex);
            dataRecords.createCell(0).setCellValue(plan.getCitizenId());
            dataRecords.createCell(1).setCellValue(plan.getCitizenName());
            dataRecords.createCell(2).setCellValue(plan.getPlanName());
            dataRecords.createCell(3).setCellValue(plan.getPlanStatus());
            dataRecords.createCell(4).setCellValue(plan.getPlanStartDate());
            dataRecords.createCell(5).setCellValue(plan.getPlanEndDate());
            if(null !=plan.getBenefitAmt()) {
                dataRecords.createCell(6).setCellValue(plan.getBenefitAmt());
            }
            dataRowIndex++;
        }

        try( ServletOutputStream outputStream = response.getOutputStream();){
            workbook.write(outputStream);
            workbook.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return true;
    }

    @Override
    public Boolean exportPdf() {
        return null;
    }
}
