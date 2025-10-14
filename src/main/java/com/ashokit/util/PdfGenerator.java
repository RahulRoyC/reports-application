package com.ashokit.util;

import com.ashokit.entity.CitizenPlan;
import com.ashokit.repository.CitizenPlanRepo;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

@Component
public class PdfGenerator {

    @Autowired
    private CitizenPlanRepo citizenPlanRepo;

    public void generate(HttpServletResponse response, List<CitizenPlan> allData, File f) throws IOException {
    Document document = new Document(PageSize.A4);

//    PdfWriter.getInstance(document, response.getOutputStream()); //download the file through browser
    PdfWriter.getInstance(document, new FileOutputStream(f));

        document.open();
        Paragraph p = new Paragraph("Citizen Plans Info");
        p.setAlignment(Element.ALIGN_CENTER);
        document.add(p);
        document.add(new Paragraph(" "));
        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100);
        table.setSpacingBefore(10f);
        table.setWidths(new float[]{1.5f, 3f, 3f, 3f, 3f, 3f, 3f});

        Stream.of("Id", "Citizen Name", "Plan Name", "Plan Status", "Plan Start Date", "Plan End Date", "Benefit Amount")
                .forEach(headerTitle -> {
        PdfPCell header = new PdfPCell();
        header.setBackgroundColor(Color.LIGHT_GRAY);
        header.setBorderWidth(1);
        header.setPhrase(new Phrase(headerTitle));
        header.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(header);
    });

    List<CitizenPlan> dataByEx =citizenPlanRepo.findAll();

        for(CitizenPlan plan : dataByEx){
        table.addCell(String.valueOf(plan.getCitizenId()));
        table.addCell(plan.getCitizenName());
        table.addCell(plan.getPlanName());
        table.addCell(plan.getPlanStatus());
        table.addCell(plan.getPlanStartDate() != null ? plan.getPlanStartDate().toString() : "N/A");
        table.addCell(plan.getPlanEndDate() != null ? plan.getPlanEndDate().toString() : "N/A");
        table.addCell(plan.getBenefitAmt() != null ? plan.getBenefitAmt().toString() : "N/A");
    }

        document.add(table);
        document.close();
    }
}
