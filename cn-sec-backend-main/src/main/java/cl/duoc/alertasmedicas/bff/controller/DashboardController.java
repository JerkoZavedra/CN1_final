package cl.duoc.alertasmedicas.bff.controller;

import cl.duoc.alertasmedicas.bff.dto.DashboardDTO;
import cl.duoc.alertasmedicas.bff.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

	private final DashboardService dashboardService;

	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}

	@GetMapping
	public DashboardDTO resumen() {
		return dashboardService.resumen();
	}
}
