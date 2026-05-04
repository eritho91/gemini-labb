package se.iths.erikthorell.geminilabb.service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import se.iths.erikthorell.geminilabb.model.GeminiChat;
import se.iths.erikthorell.geminilabb.repository.GeminiChatRepository;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
public class GeminiService {
    private final GeminiChatRepository geminiChatRepository;

    public GeminiService(GeminiChatRepository geminiChatRepository) {
        this.geminiChatRepository = geminiChatRepository;
    }

    public String ask(String prompt){
        String apiKey = System.getenv("GOOGLE_API_KEY");
        if(apiKey == null || apiKey.isBlank()){
            throw new IllegalStateException("GOOGLE_API_KEY saknas");
        }
        String requestBody = """
                {
                 "contents": [
                  {
                   "parts": [
                    {
                     "text": "%s"
                     }
                    ]
                   }
                  ]
                }
                """.formatted(prompt);
        RestClient restClient = RestClient.create();
        String answer = restClient.post()
                .uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-3-flash-preview:generateContent")
                .header("x-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .body(String.class);
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode root = objectMapper.readTree(answer);
        String text = root.get("candidates")
                .get(0)
                .get("content")
                .get("parts")
                .get(0)
                .get("text")
                .asString();
        GeminiChat chat = new GeminiChat();
        chat.setQuestion(prompt);
        chat.setAnswer(text);
        geminiChatRepository.save(chat);
        return text;
    }

    public List<GeminiChat> getAllChats(){
        return geminiChatRepository.findAll();
    }
}
