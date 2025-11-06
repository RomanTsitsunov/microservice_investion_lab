package ssau.investition.authserver.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Entity
@Table(name = "user", schema = "public")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column
    private String login;

    @Column
    private String pass;

    @Column
    private Double balans;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", updatable = false)
    private List<UserPacket> userPacketList;

    public Integer getUserId() {
        return userId;
    }

    public String getLogin() {
        return login;
    }

    public String getPass() {
        return pass;
    }

    public Double getBalans() {
        return balans;
    }

    public List<UserPacket> getUserPacketList() {
        return userPacketList;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public void setBalans(Double balans) {
        this.balans = balans;
    }

    public void setUserPacketList(List<UserPacket> userPacketList) {
        this.userPacketList = userPacketList;
    }
}