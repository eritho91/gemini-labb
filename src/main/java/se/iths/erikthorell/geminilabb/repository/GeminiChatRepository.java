package se.iths.erikthorell.geminilabb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.erikthorell.geminilabb.model.GeminiChat;

public interface GeminiChatRepository extends JpaRepository<GeminiChat, Long> {}
