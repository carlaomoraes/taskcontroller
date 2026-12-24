package br.com.taskcontroller.Modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "prioriedades")
public class Prioridades {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idprioridade;
    private String descprioridade;
    private String corprioridade;
}
