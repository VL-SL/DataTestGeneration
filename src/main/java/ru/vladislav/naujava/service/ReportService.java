package ru.vladislav.naujava.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import ru.vladislav.naujava.entity.Report;
import ru.vladislav.naujava.entity.ReportStatus;
import ru.vladislav.naujava.repository.ReportRepository;
import ru.vladislav.naujava.repository.UserRepository;
import ru.vladislav.naujava.repository.GeneratedPersonRepository;

import java.util.concurrent.CompletableFuture;

@Service
public class ReportService {

    private final ReportRepository reportRepository;
    private final UserRepository userRepository;
    private final GeneratedPersonRepository generatedPersonRepository;

    @Autowired
    public ReportService(ReportRepository reportRepository,
                         UserRepository userRepository,
                         GeneratedPersonRepository generatedPersonRepository) {
        this.reportRepository = reportRepository;
        this.userRepository = userRepository;
        this.generatedPersonRepository = generatedPersonRepository;
    }

    public String getReportContent(Long reportId) {
        return reportRepository.findById(reportId)
                .map(Report::getContent)
                .orElse(null);
    }

    public Long createReport() {
        Report report = new Report();
        report.setStatus(ReportStatus.CREATED);
        report.setContent("");
        Report savedReport = reportRepository.save(report);
        return savedReport.getId();
    }

    @Async
    public CompletableFuture<Void> generateReport(Long reportId) {
        try {
            long totalStartTime = System.currentTimeMillis();

            CompletableFuture<Long> userCountFuture = CompletableFuture.supplyAsync(() -> {
                long startTime = System.currentTimeMillis();
                long count = userRepository.count();
                long elapsed = System.currentTimeMillis() - startTime;
                return elapsed;
            });

            CompletableFuture<Long> personsListFuture = CompletableFuture.supplyAsync(() -> {
                long startTime = System.currentTimeMillis();
                long count = generatedPersonRepository.count();
                long elapsed = System.currentTimeMillis() - startTime;
                return elapsed;
            });

            Long userCountTime = userCountFuture.join();
            Long personsListTime = personsListFuture.join();

            long userCount = userRepository.count();
            long personsCount = generatedPersonRepository.count();

            long totalTime = System.currentTimeMillis() - totalStartTime;

            String reportContent = generateHtmlReport(userCount, personsCount, userCountTime, personsListTime, totalTime);

            Report report = reportRepository.findById(reportId).orElseThrow();
            report.setContent(reportContent);
            report.setStatus(ReportStatus.COMPLETED);
            reportRepository.save(report);

        } catch (Exception e) {
            Report report = reportRepository.findById(reportId).orElseThrow();
            report.setStatus(ReportStatus.ERROR);
            report.setContent("Ошибка при формировании отчета: " + e.getMessage());
            reportRepository.save(report);
        }

        return CompletableFuture.completedFuture(null);
    }

    private String generateHtmlReport(long userCount, long personsCount,
                                      long userCountTime, long personsListTime,
                                      long totalTime) {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <title>Статистика приложения</title>\n" +
                "    <style>\n" +
                "        table { border-collapse: collapse; width: 100%; }\n" +
                "        th, td { border: 1px solid black; padding: 8px; text-align: left; }\n" +
                "        th { background-color: #f2f2f2; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <h1>Отчет по статистике приложения</h1>\n" +
                "    \n" +
                "    <h2>Общая статистика</h2>\n" +
                "    <table>\n" +
                "        <tr><th>Показатель</th><th>Значение</th></tr>\n" +
                "        <tr><td>Количество зарегистрированных пользователей</td><td>" + userCount + "</td></tr>\n" +
                "        <tr><td>Количество сгенерированных персонажей</td><td>" + personsCount + "</td></tr>\n" +
                "    </table>\n" +
                "    \n" +
                "    <h2>Время выполнения</h2>\n" +
                "    <table>\n" +
                "        <tr><th>Операция</th><th>Время (мс)</th></tr>\n" +
                "        <tr><td>Подсчет пользователей</td><td>" + userCountTime + "</td></tr>\n" +
                "        <tr><td>Получение списка персонажей</td><td>" + personsListTime + "</td></tr>\n" +
                "        <tr><td>Общее время формирования отчета</td><td>" + totalTime + "</td></tr>\n" +
                "    </table>\n" +
                "</body>\n" +
                "</html>";
    }
}