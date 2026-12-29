package com.cloudharbor.onboarding_assistant.documents;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {
	
	private final DocumentService documentService;
	
	public DocumentController(DocumentService documentService) {
		this.documentService = documentService;
	}
	
	@GetMapping
	public List<String> getDocuments(){
		return List.of(
				"employee-handbook.md",
	            "leave-attendance-policy.md",
	            "onboarding-checklist.md",
	            "support-and-expenses-guide.md",
	            "team-directory.md"
				);
	}
	
	@GetMapping("/{filename}")
	public ResponseEntity<String> getDocument (@PathVariable String filename){
		try {
			String contents = documentService.getDocumentContents(filename);
			return ResponseEntity.ok(contents);
		}
		catch(DocumentNotFoundException exception){
			return ResponseEntity.notFound().build();
		}
		catch(IOException exception) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		
	}
}
