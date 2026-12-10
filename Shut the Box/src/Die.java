/**
* Purpose: Picks and stores the value for the dice/die
* @author L.Chiu
* @date Nov 10, 2026
*/
public class Die{
    private int doubleDie;
    
    public Die(){
        doubleDie = 0;
    }

/**
* Purpose: chooses 2 random values between 1-6, to simulate the rolling of 2 dice and adds them together to get the dice value
* @return doubleDie: the sum of the 2 die
*/
    public int rollDiceTwo(){
        int diceOne = (int)((Math.random() * 6)+1);
        int diceTwo = (int)((Math.random() * 6)+1);
        doubleDie = diceTwo + diceOne;
        return doubleDie;
    }
/**
* Purpose: Rolls on die, chooses a random value between 1-6 and returns that value
* @return doubleDie: the value rolled by the die
*/
    public int rollDiceOne(){
        doubleDie = (int)((Math.random() * 6)+1);
        return doubleDie;
    }

/**
* Purpose: resets the value of the die to 0
* @return doubleDie: returns 0 the new value for the die/dice
*/
    public int reset(){
        doubleDie=0;
        return doubleDie;
    }

/**
* Purpose: returns the value of the dice 
* @return doubleDie: the value rolled by the die/dice
*/
    public int getDice(){
        return doubleDie;
    }


}