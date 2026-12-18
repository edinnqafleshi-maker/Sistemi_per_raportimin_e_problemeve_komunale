package com.example.komunalreport.web;

import com.example.komunalreport.domain.Report;
import com.example.komunalreport.domain.ReportCategory;
import com.example.komunalreport.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/raportet")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("reports", reportService.findAll());
        return "reports/list";
    }

    @GetMapping("/i-ri")
    public String newReport(Model model) {
        model.addAttribute("report", new Report());
        model.addAttribute("categories", ReportCategory.values());
        return "reports/new";
    }

    @PostMapping
    public String create(
            @Valid @ModelAttribute("report") Report report,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", ReportCategory.values());
            return "reports/new";
        }

        reportService.create(report);
        redirectAttributes.addFlashAttribute("successMessage", "Raporti u regjistrua me sukses.");
        return "redirect:/raportet";
    }
}
