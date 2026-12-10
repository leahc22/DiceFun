/**
* Purpose: manages the status of the tiles
* @author L.Chiu
* @date Nov 10, 2026
*/
public class Tile{
private boolean status;

    Tile(){
        status = false;
    }
/**
* returns the status when getStatus() is called
* @return status: the status true or false 
*/
    public boolean getStatus(){
        return status;
    }

/**
* changes the status of the button to true when chosen() is called
*/
    public void chosen(){
        status = true;
        }

/**
* changes the status of the button to false when deselected() is called
*/
    public void deselected(){
        status = false;
    }
}
