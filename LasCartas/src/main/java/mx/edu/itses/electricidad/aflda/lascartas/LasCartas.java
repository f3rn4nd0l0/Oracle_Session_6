/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.lascartas;

import java.util.Scanner;

/**
 *
 * @author ferlo
 */
public class LasCartas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Deck deck = new Deck();
        
        System.out.println("Mazo sin mezclar:");
        deck.print(); 
        
        deck.shuffle();
        System.out.println("Mazo mezclado:");
        deck.print(); 

        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        playerHand.addCard(deck.dealCard());
        dealerHand.addCard(deck.dealCard());
        playerHand.addCard(deck.dealCard());
        dealerHand.addCard(deck.dealCard()); 
        boolean playerTurn = true;
        System.out.println("Mano del Crupier: " + dealerHand.getPoints()); 

        while (playerTurn) {
            System.out.println("Tu Mano:");
            playerHand.displayHand();
            
            int playerPoints = playerHand.getPoints();
            System.out.println("Puntuación actual: " + playerPoints);

            if (playerPoints > 21) {
                System.out.println("¡Te pasaste de 21! Has perdido.");
                playerTurn = false;
                break;
            }
            if (playerHand.getCardCount() == playerHand.getCardCount()) {
                System.out.println("Tienes el máximo de 5 cartas. Tu turno termina.");
                playerTurn = false;
                break;
            }
            System.out.print("¿Quieres otra carta? (si/no): ");
            String choice = sc.next().toLowerCase();

            if (choice.equals("si")) {
                Card newCard = deck.dealCard();
                if (newCard != null) {
                    playerHand.addCard(newCard);
                } else {
                    System.out.println("El mazo se agotó.");
                    playerTurn = false;
                }
            } else {
                playerTurn = false;
            }
        }

        if (playerHand.getPoints() <= 21) {
            System.out.println("Mano final del Crupier:");
            dealerHand.displayHand(); 
            
            int dealerPoints = dealerHand.getPoints();

            while (dealerPoints < 17 && dealerHand.canDraw()) {
                System.out.println("El Crupier tiene " + dealerPoints + " y toma otra carta...");
                dealerHand.addCard(deck.dealCard());
                dealerPoints = dealerHand.getPoints();
            }

            System.out.println("RESULTADO FINAL");
            System.out.println("Tu Puntuación: " + playerHand.getPoints());
            System.out.println("Puntuación del Crupier: " + dealerHand.getPoints());
            
            int finalPlayerPoints = playerHand.getPoints();
            int finalDealerPoints = dealerHand.getPoints();

            if (finalPlayerPoints > 21) {
                System.out.println("¡Perdiste! Te pasaste de 21.");
            } else if (finalDealerPoints > 21) {
                System.out.println("¡Ganaste! El Crupier se pasó de 21.");
            } else if (finalPlayerPoints > finalDealerPoints) {
                System.out.println("¡Ganaste! Te acercaste más a 21 que el Crupier.");
            } else if (finalPlayerPoints < finalDealerPoints) {
                System.out.println("¡Perdiste! El Crupier se acercó más a 21.");
            } else {
                System.out.println("Empate");
            }
        }    
    }
}
