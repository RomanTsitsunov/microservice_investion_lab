package ssau.investition.eurekacurrencyclient.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ssau.investition.eurekacurrencyclient.models.Currency;
import ssau.investition.eurekacurrencyclient.models.UserCurrency;
import ssau.investition.eurekacurrencyclient.services.CurrencyService;

import java.util.List;

@RestController
public class CurrencyController {
    private final CurrencyService currencyService;

    @Autowired
    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/currencies")
    public List<Currency> getCurrencies() {
        return currencyService.getAllCurrencies();
    }

    @GetMapping("/userCurrencies/{userPacketId}")
    public List<UserCurrency> getUserPacketCurrencies(@PathVariable("userPacketId") long userPacketId) {
        return currencyService.getAllUserCurrenciesByUserPacketId(userPacketId);
    }

    @DeleteMapping("/delete-by-packet-id/{idPacket}")
    public double delete(@PathVariable("idPacket") int idPacket) {
        return currencyService.deleteByPacketId(idPacket);
    }

    @PostMapping("create-default/{userPacketId}")
    public void createDefault(@PathVariable("userPacketId") long userPacketId) {
        currencyService.createDefault(userPacketId);
    }

    @PostMapping("update-currency")
    public void updateCurrency(@RequestBody UserCurrency currency) {
        currencyService.save(currency);
    }
}
