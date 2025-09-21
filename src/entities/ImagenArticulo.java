package entities;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString
@SuperBuilder
@Builder
public class ImagenArticulo {
    private Long id;
    private String name;
    private String url;

}
