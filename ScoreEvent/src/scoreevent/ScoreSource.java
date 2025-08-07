
package scoreevent;

import java.util.ArrayList;

public class ScoreSource 
{
    private String sourceScore;
    private ArrayList<ScoreListener> listeners;

    public ScoreSource(){
        this.listeners = new ArrayList<>();
    }

    public void setScore(String score){
        this.sourceScore = score;
        fireSetScoreEvent(new ScoreEvent(this, score));
    }
    
    public String getScore(){
        return this.sourceScore;
    }

    public void registerListener(ScoreListener l){
        listeners.add(l);
    }

    public void revokeListener(ScoreListener l){
        listeners.remove(l);
    }

    public void fireSetScoreEvent(ScoreEvent se){
        for (ScoreListener l : listeners){
            l.scoreChange(se);
        }
    }
}