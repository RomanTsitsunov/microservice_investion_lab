package ssau.investition.eurekametallclient.models;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "userMetall", schema = "public")
@IdClass(UserMetallId.class)
public class UserMetall {
    @Id
    @Column
    private Long userPacketId;

    @Id
    @ManyToOne
    @JoinColumn(name = "metall_id")
    private Metall metall;

    @Column
    private Long value;

    public Long getUserPacketId() {
        return userPacketId;
    }

    public void setUserPacketId(Long userPacketId) {
        this.userPacketId = userPacketId;
    }

    public Metall getMetall() {
        return metall;
    }

    public void setMetall(Metall metall) {
        this.metall = metall;
    }

    public Long getValue() {
        return value;
    }

    public void setValue(Long value) {
        this.value = value;
    }
}
