package com.playtech.live.card.shuffle;

import com.playtech.live.card.shuffle.model.Card;
import com.playtech.live.card.shuffle.model.Suit;

import java.util.*;
import java.util.stream.Collectors;

public final class CardsShufflerWithDistinctSuits implements CardsShuffler {

    private final Random random;

    public CardsShufflerWithDistinctSuits(Random random) {
        this.random = random;
    }

    @Override
    public LinkedList<Card> shuffle(LinkedList<Card> deck) {
        if (deck.size() <= 1) {
            return new LinkedList<>(deck);
        }

        Map<Suit, LinkedList<Card>> groupedBySuit = groupBySuit(deck);

        if (isImpossibleToShuffle(groupedBySuit, deck.size())) {
            throw new IllegalArgumentException("Not possible to shuffle deck to satisfy the condition");
        }

        return performShuffle(groupedBySuit, deck.size());
    }

    private Map<Suit, LinkedList<Card>> groupBySuit(LinkedList<Card> deck) {
        return deck.stream()
                .collect(Collectors.groupingBy(Card::suit, Collectors.toCollection(LinkedList::new)));
    }

    private boolean isImpossibleToShuffle(Map<Suit, LinkedList<Card>> groupedBySuit, int deckSize) {
        return groupedBySuit.values().stream()
                .anyMatch(queue -> queue.size() > (deckSize + 1) / 2);
    }

    private LinkedList<Card> performShuffle(Map<Suit, LinkedList<Card>> groupedBySuit, int originalDeckSize) {
        LinkedList<Card> shuffledDeck = new LinkedList<>();

        while (shuffledDeck.size() < originalDeckSize) {
            List<Suit> availableSuits = getAvailableSuits(groupedBySuit, shuffledDeck);

            Suit suit = getMaxSuit(groupedBySuit, availableSuits);
            LinkedList<Card> queue = groupedBySuit.get(suit);
            shuffledDeck.add(queue.poll());

            if (queue.isEmpty()) {
                groupedBySuit.remove(suit);
            }
        }

        return shuffledDeck;
    }

    private Suit getMaxSuit(Map<Suit, LinkedList<Card>> groupedBySuit, List<Suit> availableSuits) {
        return availableSuits.stream()
                .max(Comparator.comparingInt(suit -> groupedBySuit.get(suit).size()))
                .orElseThrow();
    }

    private List<Suit> getAvailableSuits(Map<Suit, LinkedList<Card>> groupedBySuit, LinkedList<Card> shuffledDeck) {
        return groupedBySuit.keySet().stream()
                .filter(suit -> shuffledDeck.isEmpty() || suit != Objects.requireNonNull(shuffledDeck.peekLast()).suit())
                .collect(Collectors.toList());
    }
}
