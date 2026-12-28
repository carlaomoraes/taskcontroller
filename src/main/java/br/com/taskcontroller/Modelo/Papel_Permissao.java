package br.com.taskcontroller.Modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(
        name = "papel_permissao",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"idpapel", "idpermissao"}
                )
        }
)
public class Papel_Permissao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpapel_permissao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpapel", nullable = false)
    private Papel papel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idpermissao", nullable = false)
    private Permissao permissao;
}