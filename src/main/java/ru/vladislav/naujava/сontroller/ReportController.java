package ru.vladislav.naujava.сontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vladislav.naujava.entity.Report;
import ru.vladislav.naujava.entity.ReportStatus;
import ru.vladislav.naujava.repository.ReportRepository;
import ru.vladislav.naujava.service.ReportService;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;
    private final ReportRepository reportRepository;

    @Autowired
    public ReportController(ReportService reportService, ReportRepository reportRepository) {
        this.reportService = reportService;
        this.reportRepository = reportRepository;
    }

    @GetMapping
    public ResponseEntity<Iterable<Report>> getAllReports() {
        return ResponseEntity.ok(reportRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Map<String, Long>> generateReport() {
        Long reportId = reportService.createReport();
        reportService.generateReport(reportId);

        Map<String, Long> response = new HashMap<>();
        response.put("reportId", reportId);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getReportContent(@PathVariable Long id) {
        Optional<Report> reportOpt = reportRepository.findById(id);

        if (reportOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Report report = reportOpt.get();

        if (report.getStatus() == ReportStatus.CREATED) {
            Map<String, String> response = new HashMap<>();
            response.put("status", "CREATED");
            response.put("message", "Отчет еще формируется");
            return ResponseEntity.ok(response);
        }

        if (report.getStatus() == ReportStatus.ERROR) {
            Map<String, String> response = new HashMap<>();
            response.put("status", "ERROR");
            response.put("message", "Ошибка при формировании отчета");
            response.put("content", report.getContent());
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.ok(report.getContent());
    }
}