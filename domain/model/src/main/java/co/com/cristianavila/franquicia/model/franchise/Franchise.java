package co.com.cristianavila.franquicia.model.franchise;
import lombok.*;
//import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Franchise {
    private UUID id;
    private String name;
}
