/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.lascartas;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author ferlo
 */
public class Deck {
        private ArrayList<Card> cardA;
    private int cardC; 

    Deck(){
        cardA = new ArrayList<>();
        int suits = 4;
        int cardType = 13;
        
        for(int i=1; i<=suits; i++)
            for(int j=1; j<=cardType; j++) {
                cardA.add(new Card(i, j));
            }
        cardC= cardA.size();
    }
    
    public void shuffle() {
        Random rand = new Random();
        for (int i = 0; i < cardA.size(); i++) {
            int randomIndex = rand.nextInt(cardA.size());
            Card temp = cardA.get(i);
            cardA.set(i, cardA.get(randomIndex));
            cardA.set(randomIndex, temp);
        }
    }

    public Card dealCard() {
        if (cardA.isEmpty()) {
            return null;
        }
        return cardA.remove(cardA.size() - 1); 
    }

    public void print(){
        for(Card card : cardA) {
            System.out.println(card);
        }
    }
}
