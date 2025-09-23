package it.univaq.pathofdungeons.domain;

import java.util.LinkedList;

public abstract class Room {
    protected Room left;
    protected Room right;
    protected Room up;
    protected Room down;

    protected LinkedList<Item> items;

    public Room getLeft(){ return left; }
    public Room getRight(){ return right; }
    public Room getUp(){ return up; }
    public Room getDown(){ return down; }

    public void onInteract(){};
}
