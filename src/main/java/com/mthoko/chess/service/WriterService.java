package com.mthoko.chess.service;

import com.mthoko.chess.enums.CrossCheck;
import com.mthoko.chess.model.OwnerParticulars;
import com.mthoko.chess.model.ProxyRepresentative;
import lombok.SneakyThrows;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.springframework.data.geo.Point;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class WriterService {

    @SneakyThrows
    public void fillOwnerParticulars(OwnerParticulars ownerParticulars, File inputFile, File outputFile, ProxyRepresentative proxyRepresentative) {

        try (PDDocument document = Loader.loadPDF(inputFile)) {
            PDPage firstPage = document.getPage(0);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, firstPage, PDPageContentStream.AppendMode.APPEND, true)) {
                setDefaultFontAndSize(contentStream);
                writeOwnerParticulars(contentStream, ownerParticulars);
                writeProxyRepresentative(contentStream, proxyRepresentative);
            }
            setBackgroundColor(document, Color.decode("#FFFFC3"));
            document.save(outputFile);
            System.out.println("Text added to PDF successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SneakyThrows
    private void setBackgroundColor(PDDocument document, Color backgroundColor) {
        // The page dimensions
        document.getPages().forEach(page -> {
            PDRectangle mediaBox = page.getMediaBox();
            float width = mediaBox.getWidth();
            float height = mediaBox.getHeight();

            // Create a new content stream in prepend mode to draw the background first
            // `true` for append, `false` for compress content
            try {

                try (PDPageContentStream contents = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.PREPEND, false)) {
                    // Set the non-stroking color (fill color) to white (or any other color)
                    contents.setNonStrokingColor(backgroundColor); // Example: Color.RED for red

                    // Draw a rectangle that covers the entire page
                    contents.addRect(0, 0, width, height);

                    // Fill the rectangle with the set color
                    contents.fill();
                }
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        });
    }

    private static void setDefaultFontAndSize(PDPageContentStream contentStream) throws IOException {
        contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.COURIER_BOLD), 10);
        contentStream.setCharacterSpacing(8);
        contentStream.setHorizontalScaling(92);
        contentStream.setNonStrokingColor(Color.BLACK);
    }

    private void writeOwnerParticulars(PDPageContentStream contentStream, OwnerParticulars ownerParticulars) {
        writeIdType(contentStream, ownerParticulars.getCrossCheck());
        writeIdNumber(contentStream, ownerParticulars.getIdNumber());
        writeIdIssueCountry(contentStream, ownerParticulars.getIssueCountry());
        writeSurname(contentStream, ownerParticulars.getSurname());
        writeInitials(contentStream, ownerParticulars.getInitials());
        writeEmail(contentStream, ownerParticulars.getEmail());
        writeTelephoneCode(contentStream, ownerParticulars.getTelephoneCode());
        writeTelephoneNumber(contentStream, ownerParticulars.getTelephoneNumber());
    }

    private void writeProxyRepresentative(PDPageContentStream contentStream, ProxyRepresentative proxyRepresentative) {
        writeIdType(contentStream, proxyRepresentative.getCrossCheck());
        writeProxyIdNumber(contentStream, proxyRepresentative.getIdNumber());
    }

    @SneakyThrows
    private void writeIdType(PDPageContentStream contentStream, CrossCheck crossCheck) {
        markWithX(contentStream, crossCheck.getPoint());
    }

    @SneakyThrows
    private void writeProxyIdNumber(PDPageContentStream contentStream, String idNumber) {
        writeLine(contentStream, idNumber, new Point(217, 288));
    }

    private void writeIdNumber(PDPageContentStream contentStream, String idNumber) {
        writeLine(contentStream, idNumber, new Point(217, 465));
    }

    private void writeIdIssueCountry(PDPageContentStream contentStream, String issueCountry) {
        writeLine(contentStream, issueCountry, new Point(128, 445));
    }

    private void writeSurname(PDPageContentStream contentStream, String surname) {
        writeLine(contentStream, surname, new Point(98, 423));
    }

    private void writeInitials(PDPageContentStream contentStream, String initials) {
        writeLine(contentStream, initials, new Point(473, 423));
    }

    private void writeEmail(PDPageContentStream contentStream, String email) {
        writeLine(contentStream, email, new Point(107, 395));
    }

    private void writeTelephoneCode(PDPageContentStream contentStream, String telephoneCode) {
        writeLine(contentStream, telephoneCode, new Point(207, 376));
    }

    private void writeTelephoneNumber(PDPageContentStream contentStream, String telephoneNumber) {
        writeLine(contentStream, telephoneNumber, new Point(285, 376));
    }

    @SneakyThrows
    private void writeLine(PDPageContentStream contentStream, String text, Point point) {
        contentStream.beginText();
        contentStream.newLineAtOffset((float) point.getX(), (float) point.getY());
        contentStream.showText(text.toUpperCase());
        contentStream.endText();
    }

    private void markWithX(PDPageContentStream contentStream, Point point) throws IOException {
        contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 22);
        contentStream.setHorizontalScaling(150);
        writeLine(contentStream, "X", point);
        setDefaultFontAndSize(contentStream);
    }
}
