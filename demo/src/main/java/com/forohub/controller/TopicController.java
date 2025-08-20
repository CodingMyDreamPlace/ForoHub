package com.forohub.controller;
import com.forohub.dto.TopicDto;
import com.forohub.dto.TopicResponseDto;
import com.forohub.entity.Topic;
import com.forohub.repository.TopicRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicController {
    private final TopicRepository repository;

    public TopicController(TopicRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<TopicResponseDto> createTopic(
            @RequestBody @Valid TopicDto dto) {
        
        // Validar duplicados
        if (repository.existsByTitleAndMessage(dto.title(), dto.message())) {
            throw new IllegalArgumentException("Tópico duplicado");
        }
        
        Topic topic = new Topic();
        topic.setTitle(dto.title());
        topic.setMessage(dto.message());
        topic.setAuthor(dto.author());
        topic.setCourse(dto.course());
        
        Topic saved = repository.save(topic);
        return ResponseEntity.ok(new TopicResponseDto(
            saved.getId(),
            saved.getTitle(),
            saved.getMessage(),
            saved.getCreatedAt(),
            saved.getStatus(),
            saved.getAuthor(),
            saved.getCourse()
        ));
    }

    @GetMapping
    public ResponseEntity<Page<TopicResponseDto>> getTopics(
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable) {
        
        return ResponseEntity.ok(repository.findAll(pageable)
            .map(t -> new TopicResponseDto(
                t.getId(),
                t.getTitle(),
                t.getMessage(),
                t.getCreatedAt(),
                t.getStatus(),
                t.getAuthor(),
                t.getCourse()
            )));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicResponseDto> getTopic(@PathVariable Long id) {
        Topic topic = repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));
        
        return ResponseEntity.ok(new TopicResponseDto(
            topic.getId(),
            topic.getTitle(),
            topic.getMessage(),
            topic.getCreatedAt(),
            topic.getStatus(),
            topic.getAuthor(),
            topic.getCourse()
        ));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicResponseDto> updateTopic(
            @PathVariable Long id,
            @RequestBody @Valid TopicDto dto) {
        
        Topic topic = repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));
        
        // Validar duplicados excluyendo el actual
        if (repository.existsByTitleAndMessageAndIdNot(dto.title(), dto.message(), id)) {
            throw new IllegalArgumentException("Tópico duplicado");
        }
        
        topic.setTitle(dto.title());
        topic.setMessage(dto.message());
        topic.setAuthor(dto.author());
        topic.setCourse(dto.course());
        
        Topic updated = repository.save(topic);
        return ResponseEntity.ok(new TopicResponseDto(
            updated.getId(),
            updated.getTitle(),
            updated.getMessage(),
            updated.getCreatedAt(),
            updated.getStatus(),
            updated.getAuthor(),
            updated.getCourse()
        ));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> deleteTopic(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Tópico no encontrado");
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
