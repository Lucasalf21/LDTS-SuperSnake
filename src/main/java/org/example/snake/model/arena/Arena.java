package org.example.snake.model.arena;

import org.example.snake.model.Position;
import org.example.snake.model.Score;
import org.example.snake.model.elements.*;

import java.util.ArrayList;
import java.util.List;

public class Arena {
    private final int width;
    private final int height;
    private Score score;
    private Snake snake;
    private List<Obstacle> obstacles = new ArrayList<>();
    private List<Apple> apples = new ArrayList<>();
    private List<PowerUp> powerUps = new ArrayList<>();
    private int appleCounter;

    boolean gameOver = false;

    private List<PowerDown> powerDowns = new ArrayList<>();
    private boolean powerUpEaten = false;


    public Arena(int w, int h){
        width = w;
        height = h;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    public Snake getSnake(){
        return snake;
    }

    public  List<Obstacle> getObstacles(){
        return obstacles;
    }

    public List<Apple> getApples(){
        return apples;
    }

    public List<PowerUp> getPowerUps(){ return powerUps; }
    public List<PowerDown> getPowerDown(){ return powerDowns; }

    public int getAppleCounter(){ return appleCounter; }

    public void setSnake(Snake s){
        snake = s;
    }

    public void setObstacles(List<Obstacle> o){
        obstacles = o;
    }

    public void setApples(List<Apple> a){
        apples = a;
    }

    public void setPowerUps(List<PowerUp> p){
        powerUps = p;
    }
    public void setPowerDowns(List<PowerDown> d){
        powerDowns = d;
    }

    public void setAppleCounter(int aP) { appleCounter = aP; }

    public boolean isObstacle(Position position){
        for (Obstacle o : obstacles){
            if (o.getPosition().equals(position)){
                return true;
            }
        }
        return false;
    }

    public boolean isApple(Position position){
        for (Apple a : apples){
            if (a.getPosition().equals(position)){
                return true;
            }
        }
        return false;
    }

    public boolean isPowerUp(Position position){
        for (PowerUp p : powerUps){
            if (p.getPosition().equals(position)){
                return true;
            }
        }
        return false;
    }
    public boolean isPowerDown(Position position){
        for (PowerDown d: powerDowns){
            if (d.getPosition().equals(position)){
                return true;
            }
        }
        return false;
    }

    public boolean isSnake(Position position){
        for (int i = 0; i < snake.getBody().size(); i++){
            if (snake.getBody().get(i).equals(position)){
                return true;
            }
        }
        return false;
    }
    public void addApple(Apple a){
        apples.add(a);
    }
    public void addObstacle(Obstacle o){
        obstacles.add(o);
    }

    public void setGameOver(){
        gameOver = true;
    }
    public boolean isGameOver(){
        return gameOver;
    }


    public void addPowerUp(PowerUp p){
        powerUps.add(p);
    }
    public void addPowerDown(PowerDown d){
        powerDowns.add(d);
    }
    public Score getScore() {
        return score;
    }
    public void setScore(Score score) {
        this.score = score;
    }

    public void setPowerUpEaten(boolean bool) {
        powerUpEaten = bool;
    }

    public boolean isPowerUpEaten() {
        return powerUpEaten;
    }
}
