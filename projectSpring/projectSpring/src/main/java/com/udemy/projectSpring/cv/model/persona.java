package com.udemy.projectSpring.cv.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
@Getter → genera getters

@Setter → genera setters

@ToString → genera toString()

@EqualsAndHashCode → genera equals() y hashCode()

@RequiredArgsConstructor → genera constructor para campos final o @NonNull
* */
@Data
@AllArgsConstructor // Genera un constructor con todos los atributos.
@NoArgsConstructor // Crea un constructor vacio
public class persona {
    private String firstName;
    private String lastName;
    private String profession;
}
