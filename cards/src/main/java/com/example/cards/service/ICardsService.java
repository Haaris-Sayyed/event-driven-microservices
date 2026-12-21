package com.example.cards.service;

import com.example.cards.command.event.CardUpdatedEvent;
import com.example.cards.dto.CardsDto;
import com.example.cards.entity.Cards;

public interface ICardsService {

    /**
     *
     * @param card - Cards Object
     */
    void createCard(Cards card);

    /**
     *
     * @param mobileNumber - Input mobile Number
     *  @return Card Details based on a given mobileNumber
     */
    CardsDto fetchCard(String mobileNumber);

    /**
     *
     * @param event - CardUpdatedEvent Object
     * @return boolean indicating if the update of card details is successful or not
     */
    boolean updateCard(CardUpdatedEvent event);

    /**
     *
     * @param cardNumber - Input Card Number
     * @return boolean indicating if the delete of card details is successful or not
     */
    boolean deleteCard(Long cardNumber);

    /**
     * @param oldMobileNumber - Old mobile number of Customer
     * @param newMobileNumber - New mobile number of Customer
     * @return boolean indicating if the update of Customer details is successful or not
     */
    boolean updateMobileNumber(String oldMobileNumber, String newMobileNumber);
}
