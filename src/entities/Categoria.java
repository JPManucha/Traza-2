package entities;


import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@SuperBuilder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@NonNull
@ToString
@Builder

public class Categoria {
    @NonNull private Long id;
    private String denominacion;
    private boolean esInsumo;


    @Builder.Default
    private Set<Articulo> articulos = new HashSet<>();


    @Builder.Default
    private Set<Categoria> subCategorias = new HashSet<>();

    private Categoria categoriaPadre;

}
