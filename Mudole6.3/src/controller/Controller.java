package controller;

import model.Pet;
import view.PetView;

public class Controller {
    private static final double SPEED = 2.0;

    private Pet pet;
    private PetView gui;
    private double targetX;
    private double targetY;
    private boolean moving = false;

    public Controller(PetView gui, double startX, double startY) {
        this.pet = new Pet(startX, startY);
        this.gui = gui;
    }

    public void setTarget(double x, double y) {
        targetX = x;
        targetY = y;
        moving = true;
    }

    public void stopPet() {
        moving = false;
    }

    public void update() {
        if (!moving) {
            return;
        }

        double dx = targetX - pet.getX();
        double dy = targetY - pet.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance <= SPEED) {
            pet.setLocation(targetX, targetY);
            moving = false;
        } else {
            double angle = Math.atan2(dy, dx);
            double newX = pet.getX() + Math.cos(angle) * SPEED;
            double newY = pet.getY() + Math.sin(angle) * SPEED;
            pet.setLocation(newX, newY);
        }

        gui.updateCanvas(pet.getX(), pet.getY());
    }

    public double getPetX() {
        return pet.getX();
    }

    public double getPetY() {
        return pet.getY();
    }
}