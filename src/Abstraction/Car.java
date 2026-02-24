package Abstraction;

public class Car {
    private void moveBreakPads() { // not seen to user
    }
    private void changePistonSpeed() { // not seen to user
    }
    private void createSpark() { // not seen to user
    }
    public void turnOnCar() { // seen to user
        createSpark();
    }
    public void accelerate() { // seen to user
        changePistonSpeed();
    }
    public void brake(){ // seen to user
        moveBreakPads();
    }
}
