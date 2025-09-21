package entities;


import lombok.*;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@NonNull
@Builder

public class UnidadMedida {
    @NonNull private Long id;
    private String denominacion;
}
