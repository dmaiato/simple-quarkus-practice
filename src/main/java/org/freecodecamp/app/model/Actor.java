package org.freecodecamp.app.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "actor", schema = "public")
public class Actor extends PanacheEntityBase {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    public Long id;

    @Column(name = "first_name", length = 45, nullable = false)
    public String firstName;

    @Column(name = "last_name", length = 45, nullable = false)
    public String lastName;

    @UpdateTimestamp
    @Column(name = "last_update", nullable = false)
    public Timestamp lastUpdate;

    public static Actor create(String firstName, String lastName) {
        validateName(firstName, lastName);
        Actor actor = new Actor();
        actor.firstName = firstName.trim();
        actor.lastName = lastName.trim();
        return actor;
    }

    public void changeName(String firstName, String lastName) {
        validateName(firstName, lastName);
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
    }

    private static void validateName(String first, String last) {
        if (first == null || first.isBlank() || last == null || last.isBlank()) {
            throw new IllegalArgumentException("Actor name cannot be empty");
        }
    }

}
