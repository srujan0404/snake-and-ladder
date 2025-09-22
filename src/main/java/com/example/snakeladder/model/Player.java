package com.example.snakeladder.model;

public abstract class Player {
    protected final String name;
    protected int position;

    public Player(String name) {
        this.name = name;
        this.position = 0;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void move(int steps) {
        this.position += steps;
    }

    public abstract boolean shouldRoll();

    @Override
    public String toString() {
        return name + " (Position: " + position + ")";
    }
}
