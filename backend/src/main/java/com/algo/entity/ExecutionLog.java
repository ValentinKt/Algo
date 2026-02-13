package com.algo.entity;



import jakarta.persistence.*;
import java.time.LocalDateTime;

/// # ExecutionLog
///
/// Représente un log d'exécution d'un algorithme.
@Entity
@Table(name = "execution_logs")
public class ExecutionLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String algorithmId;
    private String algorithmName;
    
    @Column(columnDefinition = "TEXT")
    private String inputData;
    
    @Column(columnDefinition = "TEXT")
    private String outputLogs;
    
    private LocalDateTime executionTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAlgorithmId() { return algorithmId; }
    public void setAlgorithmId(String algorithmId) { this.algorithmId = algorithmId; }

    public String getAlgorithmName() { return algorithmName; }
    public void setAlgorithmName(String algorithmName) { this.algorithmName = algorithmName; }

    public String getInputData() { return inputData; }
    public void setInputData(String inputData) { this.inputData = inputData; }

    public String getOutputLogs() { return outputLogs; }
    public void setOutputLogs(String outputLogs) { this.outputLogs = outputLogs; }

    public LocalDateTime getExecutionTime() { return executionTime; }
    public void setExecutionTime(LocalDateTime executionTime) { this.executionTime = executionTime; }

    @PrePersist
    protected void onCreate() {
        executionTime = LocalDateTime.now();
    }
}
