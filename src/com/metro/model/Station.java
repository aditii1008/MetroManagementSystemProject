package com.metro.model;

public class Station {
	private String name;
    private int position;

    public Station(String name, int position) {
        this.name = name;
        this.position = position;
    }

    public String getName() { return name; }
    public int getPosition() { return position; }
    
    @Override
    public String toString() {
        return "Station{" +
                "name='" + name + '\'' +
                ", position=" + position +
                '}';
    }

}
