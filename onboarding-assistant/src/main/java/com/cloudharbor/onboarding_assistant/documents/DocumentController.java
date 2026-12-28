package com.cloudharbor.onboarding_assistant.documents;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DocumentController {
	
	@GetMapping("/api/documents")
	public List<String> getDocuments(){
		return List.of(
				"employee-handbook.md",
	            "leave-attendance-policy.md",
	            "onboarding-checklist.md",
	            "support-and-expenses-guide.md",
	            "team-directory.md"
				);
	}
	

}
