package it.univaq.pathofdungeons.utils;

public class StringUtils {

    private StringUtils(){}

    public static String capitalize(String s){
        return s.substring(0,1).toUpperCase().concat(s.substring(1).toLowerCase());
    }
}
