package com.neurocom.cardapp.controller;

import com.neurocom.cardapp.dto.AddCardRequest;
import com.neurocom.cardapp.dto.CardResponse;
import com.neurocom.cardapp.model.Card;
import com.neurocom.cardapp.repository.CardRepository;
import com.neurocom.cardapp.service.CardService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
@RestController
@RequestMapping("/cards")

public class CardController {
    private final CardService cardService;

    public CardController(CardService cardService){
        this.cardService = cardService;
    }

    //POST /cards - Add a new card record
    @PostMapping
    public ResponseEntity<CardResponse> addCard(@Valid @RequestBody AddCardRequest request){
        Card saved = cardService.addCard(request.getCardholderName(), request.getPan());
        CardResponse response = new CardResponse(
                saved.getCardHolderName(),
                "**** **** " + saved.getLast4(),
                saved.getCreatedTime()
        );
        return ResponseEntity.ok(response);
    }
    // GET /cards/search?last4=xxxx - Search by last 4 digits
    @GetMapping("/search")
    public ResponseEntity<List<CardResponse>> searchByLast4(@RequestParam String last4){
        List<CardResponse> responses = cardService.searchByLast4(last4)
                .stream()
                .map(card-> new CardResponse(
                        card.getCardHolderName(),
                        card.getEncryptedPan(),
                        card.getCreatedTime()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }
}
