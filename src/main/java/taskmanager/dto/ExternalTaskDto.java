package taskmanager.dto;

import lombok.Data;

@Data
public class ExternalTaskDto {
    private Long id;
    private Long userId;
    private String title;
    private boolean completed;
}