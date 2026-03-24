package org.freecodecamp.app.infra;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.transaction.Transactional;
import org.freecodecamp.app.model.Actor;

@ApplicationScoped
public class DataSeeder {

    @Transactional
    void onStart(@Observes StartupEvent ev) {

        if (Actor.count() == 0) {
            Actor actor = new Actor();
            actor.setFirstName("John");
            actor.setLastName("Doe");
            actor.persist();
        }
    }
}
