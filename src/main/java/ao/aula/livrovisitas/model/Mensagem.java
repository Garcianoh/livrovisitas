package ao.aula.livrovisitas.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "mensagens")
public class Mensagem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Escreve o teu nome")
    @Size(max = 60, message = "Máximo de 60 caracteres")
    @Column(nullable = false, length = 60)
    private String nome;

    @NotBlank(message = "Escreve uma mensagem")
    @Size(max = 255, message = "Máximo de 255 caracteres")
    @Column(nullable = false)
    private String texto;

    @Column(nullable = false)
    private LocalDateTime data;

    @PrePersist
    void aoGravar() {
        data = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public LocalDateTime getData() { return data; }
}
