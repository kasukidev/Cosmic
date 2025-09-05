package cc.insidious.cosmic.api.profile.tpa;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter @Setter
public class TeleportRequest {
    private final UUID sender;
    private final UUID receiver;
    private final boolean here;

    public TeleportRequest(UUID sender, UUID receiver, boolean here) {
        this.sender = sender;
        this.receiver = receiver;
        this.here = here;
    }
}
