package it.univaq.pathofdungeons.controller;

public interface DataInitializable<T> {
    void initialize(T data);
    default void postInitialize(){};
}
