
package scoreevent;

public class Subscriber implements ScoreListener 
{
    @Override
    public void scoreChange(ScoreEvent se){
        System.out.println("live result: "+se.getScore());
    }
}