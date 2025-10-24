package com.neurocom.cardapp.service;

import com.neurocom.cardapp.model.Card;
import com.neurocom.cardapp.repository.CardRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CardService {

    private final CardRepository cardRepository;
    private final CryptoService cryptoService;

    public CardService(CardRepository cardRepository, CryptoService cryptoService) {
        this.cardRepository = cardRepository;
        this.cryptoService = cryptoService;
    }

    //Add a new card (encrypt PAN before saving)
    public Card addCard(String name, String plainPan) {
        String encryptedPan = cryptoService.encrypt(plainPan);
        String last4 = plainPan.substring(plainPan.length() - 4);
        LocalDateTime now = LocalDateTime.now();

        Card card = new Card(name, encryptedPan, last4, now);
        return cardRepository.save(card);
    }

    //Search cards by last4 and mask PAN before returning
    public List<Card> searchByLast4(String last4) {
        return cardRepository.findByLast4(last4)
                .stream()
                .map(card -> {
                    card.setEncryptedPan(maskPan(card.getLast4()));
                    return card;
                })
                .collect(Collectors.toList());
    }

    //Returns a masked representation of PAN
    private String maskPan(String last4) {
        return "**** **** " + last4;
    }
}
