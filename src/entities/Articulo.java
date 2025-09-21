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


public class Articulo {
    protected Long id;
    protected Double precioVenta;
    protected String denominacion;

    @Builder.Default

    protected Set<ImagenArticulo> imagenes = new HashSet<>();
    protected UnidadMedida unidadMedida;
    private Categoria categoria;


}
