package it.dalpra.acme.hubrix.core.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "portal", uniqueConstraints = {
        @UniqueConstraint(columnNames = "acronym")
})
public class Portal extends PanacheEntityBase {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false)
    public UUID id;

    @NotBlank
    @Size(min = 5, max = 5)
    @Column(name = "acronym", length = 5, nullable = false, unique = true)
    public String acronym;

    @NotBlank
    @Size(max = 50)
    @Column(name = "title", length = 50, nullable = false)
    public String title;

    @Size(max = 250)
    @Column(name = "description", length = 250)
    public String description;

    @Size(max = 250)
    @Column(name = "image", length = 250)
    public String image;

    @NotNull
    @Column(name = "active", nullable = false)
    public boolean active = true;
}