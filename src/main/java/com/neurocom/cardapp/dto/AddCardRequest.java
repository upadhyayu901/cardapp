package com.neurocom.cardapp.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
public class AddCardRequest {
    @NotBlank(message="Cardholder name is required")
    private String cardholderName;

    @NotBlank(message = "PAN is required")
    @Pattern(regexp = "\\d{13,19}", message = "PAN must be between 13 and 19 digits")
    private String pan;

    public String getCardholderName(){
        return cardholderName;
    }

    public void setCardholderName(String cardholderName){
        this.cardholderName = cardholderName;
    }

    public String getPan(){
        return pan;
    }

    public void setPan(String pan){
        this.pan = pan;
    }


}
