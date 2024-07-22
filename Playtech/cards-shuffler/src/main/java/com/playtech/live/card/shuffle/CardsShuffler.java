package com.playtech.live.card.shuffle;

import com.playtech.live.card.shuffle.model.Card;

import java.util.LinkedList;

public sealed interface CardsShuffler permits CardsShufflerWithDistinctSuits {

    LinkedList<Card> shuffle(LinkedList<Card> deck);

}