package com.cloudharbor.onboarding_assistant.documents;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Set;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
public class DocumentService {
	
	private static final String DOCUMENTS_FOLDER = "company-documents/";
	
	private static final Set<String> ALLOWED_FILENAMES = Set.of(
			"employee-handbook.md",
            "leave-attendance-policy.md",
            "onboarding-checklist.md",
            "support-and-expenses-guide.md",
            "team-directory.md"
            );
	
	public String getDocumentContents(String filename) throws IOException{
		if(!ALLOWED_FILENAMES.contains(filename)) {
			throw new DocumentNotFoundException();
		}
		
		ClassPathResource resource = new ClassPathResource(DOCUMENTS_FOLDER + filename);
		
		if(!resource.exists()) {
			throw new DocumentNotFoundException();
		}
		
		try(InputStream inputStream = resource.getInputStream()){
			return new String(
					inputStream.readAllBytes(),
					StandardCharsets.UTF_8);
		}
	}
}
