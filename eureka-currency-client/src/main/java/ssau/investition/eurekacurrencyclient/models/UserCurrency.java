package ssau.investition.eurekacurrencyclient.models;

import jakarta.persistence.*;

@Entity
@Table(name = "userCurrency", schema = "public")
@IdClass(UserCurrencyId.class)
public class UserCurrency {
    @Id
    @Column
    private Long userPacketId;

    @Id
    @ManyToOne
    @JoinColumn(name = "currency_id")
    private Currency currency;

    @Column
    private Long value;

    public Long getUserPacketId() {
        return userPacketId;
    }

    public void setUserPacketId(Long userPacketId) {
        this.userPacketId = userPacketId;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public Long getValue() {
        return value;
    }

    public void setValue(Long value) {
        this.value = value;
    }
}
