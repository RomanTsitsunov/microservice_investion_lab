package ssau.investition.eurekametallclient.models;

import jakarta.persistence.*;

@Entity
@Table(name = "metall", schema = "public")
public class Metall {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "metall_id")
    private Long metallId;

    @Column
    private String name;

    @Column
    private double value;

    public Long getMetallId() {
        return metallId;
    }

    public void setMetallId(Long metallId) {
        this.metallId = metallId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }
}
