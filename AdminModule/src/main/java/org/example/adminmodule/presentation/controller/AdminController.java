package org.example.adminmodule.presentation.controller;

import org.example.adminmodule.presentation.model.AdminPageInfo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;


@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminPageInfo adminPageInfo;

    public AdminController(AdminPageInfo adminPageInfo) {
        this.adminPageInfo = adminPageInfo;
    }

    @GetMapping
    public String dashboard(Model model) {
        return showPage(model, "dashboard");
    }

    @GetMapping("/devices")
    public String devices(Model model) {
        return showPage(model, "devices");
    }

    @GetMapping("/users")
    public String users(Model model) {
        return showPage(model, "users");
    }

    @GetMapping("/receivers")
    public String receivers(Model model) {
        return showPage(model, "receivers");
    }

    @GetMapping("/transmitters")
    public String transmitters(Model model) {
        return showPage(model, "transmitters");
    }

    @GetMapping("/settings")
    public String settings(Model model) {
        return showPage(model, "settings");
    }

    private String showPage(Model model, String pageKey) {
        AdminPageInfo.PageMetadata metadata =
                adminPageInfo.getPageMetadata(pageKey);

        model.addAttribute("currentPage", pageKey);
        model.addAttribute("pagePath", metadata.pagePath());
        model.addAttribute("pageTitle", metadata.pageTitle());

        return pageKey.equals("dashboard") ? "dashboard" : pageKey;
    }
}

