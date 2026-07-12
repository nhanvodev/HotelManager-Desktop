package com.example.hotelmanager;

import com.example.hotelmanager.model.HoaDon;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.ss.usermodel.*;
public class ExcelExporter {
    public static void exportToExcel(TableView<HoaDon> tableView, String fileName) {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("HoaDon Data");

        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < tableView.getColumns().size(); i++) {
            TableColumn<HoaDon, ?> column = tableView.getColumns().get(i);
            headerRow.createCell(i).setCellValue(column.getText());
        }

        for (int i = 0; i < tableView.getItems().size(); i++) {
            Row dataRow = sheet.createRow(i + 1);
            HoaDon hoaDon = tableView.getItems().get(i);
            for (int j = 0; j < tableView.getColumns().size(); j++) {
                TableColumn<HoaDon, ?> column = tableView.getColumns().get(j);
                Object cellValue = column.getCellObservableValue(hoaDon).getValue();
                Cell excelCell = dataRow.createCell(j);
                excelCell.setCellValue(cellValue == null ? "" : cellValue.toString());
            }
        }

        try (FileOutputStream fileOut = new FileOutputStream(fileName)) {
            workbook.write(fileOut);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
