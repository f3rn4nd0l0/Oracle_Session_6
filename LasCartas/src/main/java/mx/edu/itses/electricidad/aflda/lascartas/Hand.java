/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.lascartas;

import java.util.ArrayList;

/**
 *
 * @author ferlo
 */
public class Hand {
    private ArrayList<Card> cards = new ArrayList<>(); 
    private final int MAX_CARDS = 5; 

    public void addCard(Card card) {
        if (cards.size() < MAX_CARDS) {
            cards.add(card);
        }
    }

    public int getPoints() {
        int totalPoints = 0;
        int numAces = 0;

        for (Card card : cards) {
            totalPoints += card.points;
            if (card.name.equals("Ace")) {
                numAces++;
            }
        }
        while (totalPoints > 21 && numAces > 0) {
            totalPoints -= 10;
            numAces--;
        }

        return totalPoints;
    }

    public void displayHand() {
        for (Card card : cards) {
            System.out.println(card);
        }
    }

    public boolean canDraw() {
        return cards.size() < MAX_CARDS; 
    }
    
    public int getCardCount() {
        return cards.size();
        }  
}
