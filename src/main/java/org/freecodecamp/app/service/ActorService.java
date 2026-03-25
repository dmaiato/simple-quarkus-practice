package org.freecodecamp.app.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.freecodecamp.app.controller.dto.CreateActorDTO;
import org.freecodecamp.app.controller.dto.UpdateActorDTO;
import org.freecodecamp.app.exception.ActorNotFoundException;
import org.freecodecamp.app.model.Actor;

import java.util.List;

@ApplicationScoped
public class ActorService {

    @Transactional
    public long createActor(CreateActorDTO dto) {
        var newActor = Actor.create(dto.firstName(), dto.lastName());
        newActor.persist();
        return newActor.getId();
    }

    @Transactional
    public Actor updateActor(long id, UpdateActorDTO dto) {
        var actor = getActor(id);
        actor.changeName(dto.firstName(), dto.lastName());
        actor.persist();
        return actor;
    }

    @Transactional
    public void deleteActor(long id) {
        var actor = getActor(id);
        actor.delete();
    }

    public Actor getActor(Long id) {
        return (Actor) Actor.findByIdOptional(id).orElseThrow(ActorNotFoundException::new);
    }

    public List<Actor> getAllActors(int page, int pageSize) {
        return Actor.findAll().page(page, pageSize).list();
    }
}
