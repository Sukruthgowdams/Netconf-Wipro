package com.netconf.netconf_simulator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
public class HelloController {

	// Simulated interface states
	private Map<String, String> interfaces = new HashMap<>() {
		{
			put("eth0", "up");
			put("eth1", "down");
		}
	};

	// Main method to run Spring Boot
	public static void main(String[] args) {
		SpringApplication.run(HelloController.class, args);
	}

	// Root endpoint - health check
	@GetMapping("/")
	public String home() {
		return "Netconf Simulator is running!";
	}

	// Simulate NETCONF connect
	@PostMapping("/connect")
	public String connect() {
		return "Connected to NETCONF device (simulated).";
	}

	// Simulate NETCONF get-config
	@GetMapping("/get-config")
	public String getConfig() {
		StringBuilder sb = new StringBuilder();
		sb.append("<rpc-reply>\n  <data>\n    <interfaces>\n");
		interfaces.forEach((name, status) -> {
			sb.append("      <interface>\n");
			sb.append("        <name>").append(name).append("</name>\n");
			sb.append("        <status>").append(status).append("</status>\n");
			sb.append("      </interface>\n");
		});
		sb.append("    </interfaces>\n  </data>\n</rpc-reply>");
		return sb.toString();
	}

	// Simulate NETCONF edit-config
	@PostMapping("/edit-config")
	public String editConfig(@RequestBody Map<String, String> config) {
		String name = config.get("name");
		String status = config.get("status");

		if (interfaces.containsKey(name)) {
			interfaces.put(name, status); // update interface
			return "<rpc-reply>\n  <ok/>\n</rpc-reply>";
		} else {
			return "<rpc-reply>\n  <error>Interface not found</error>\n</rpc-reply>";
		}
	}

	// Simulate NETCONF disconnect
	@PostMapping("/disconnect")
	public String disconnect() {
		return "Disconnected from NETCONF device (simulated).";
	}
}
