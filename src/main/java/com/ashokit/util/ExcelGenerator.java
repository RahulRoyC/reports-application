package com.ashokit.util;

import com.ashokit.entity.CitizenPlan;
import com.ashokit.repository.CitizenPlanRepo;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@Component
public class ExcelGenerator{

    @Autowired
    public CitizenPlanRepo citizenPlanRepo;

    public void generate(HttpServletResponse response, List<CitizenPlan> allData, File file)throws Exception{

        Workbook workbook = new HSSFWorkbook();
        Sheet sheet =workbook.createSheet("plans-data");
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("Citizen Name");
        headerRow.createCell(2).setCellValue("Plan Name");
        headerRow.createCell(3).setCellValue("Plan Status");
        headerRow.createCell(4).setCellValue("Plan Start Date");
        headerRow.createCell(5).setCellValue("Plan End Date");
        headerRow.createCell(6).setCellValue("Benefit Amount");

        List<CitizenPlan> alldata =citizenPlanRepo.findAll();

        int dataRowIndex = 1;

        for(CitizenPlan plan: alldata){
            Row dataRecords = sheet.createRow(dataRowIndex);
            dataRecords.createCell(0).setCellValue(plan.getCitizenId());
            dataRecords.createCell(1).setCellValue(plan.getCitizenName());
            dataRecords.createCell(2).setCellValue(plan.getPlanName());
            dataRecords.createCell(3).setCellValue(plan.getPlanStatus());
            if(null != plan.getPlanStartDate()) {
                dataRecords.createCell(4).setCellValue(plan.getPlanStartDate()+"");
            }else{
                dataRecords.createCell(4).setCellValue("N/A");
            }
            if(null != plan.getPlanEndDate()) {
                dataRecords.createCell(5).setCellValue(plan.getPlanEndDate()+"");
            }else{
                dataRecords.createCell(5).setCellValue("N/A");
            }
            if(null !=plan.getBenefitAmt()) {
                dataRecords.createCell(6).setCellValue(plan.getBenefitAmt());
            }else{
                dataRecords.createCell(6).setCellValue("N/A");
            }
            dataRowIndex++;
        }

        FileOutputStream fos = new FileOutputStream(file);
        workbook.write(fos);
        fos.close();

        ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
    }
}
