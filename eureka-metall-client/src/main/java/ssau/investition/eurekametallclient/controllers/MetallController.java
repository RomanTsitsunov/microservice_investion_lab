package ssau.investition.eurekametallclient.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ssau.investition.eurekametallclient.models.Metall;
import ssau.investition.eurekametallclient.models.UserMetall;
import ssau.investition.eurekametallclient.services.MetallService;

import java.util.List;

@RestController
public class MetallController {
    private final MetallService metallService;

    @Autowired
    public MetallController(MetallService metallService) {
        this.metallService = metallService;
    }

    @GetMapping("/metalls")
    public List<Metall> getMetalls() {
        return metallService.getAllMetalls();
    }

    @GetMapping("/userMetalls/{userPacketId}")
    public List<UserMetall> getUserPacketMetalls(@PathVariable("userPacketId") long userPacketId) {
        return metallService.getAllUserMetallsByUserPacketId(userPacketId);
    }

    @DeleteMapping("/delete-by-packet-id/{idPacket}")
    public double delete(@PathVariable("idPacket") int idPacket) {
        return metallService.deleteByPacketId(idPacket);
    }

    @PostMapping("create-default/{userPacketId}")
    public void createDefault(@PathVariable("userPacketId") long userPacketId) {
        metallService.createDefault(userPacketId);
    }

    @PostMapping("update-metall")
    public void updateMetall(@RequestBody UserMetall metall) {
        metallService.save(metall);
    }
}
