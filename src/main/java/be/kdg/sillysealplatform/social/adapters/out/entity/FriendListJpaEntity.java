package be.kdg.sillysealplatform.social.adapters.out.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "friend_lists", schema = "social")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class FriendListJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID ownerId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(schema = "social", name = "friend_list_friends", joinColumns = @JoinColumn(name = "friend_list_id"))
    @Column(name = "friend_id")
    private Set<UUID> friendIds = new HashSet<>();
}
