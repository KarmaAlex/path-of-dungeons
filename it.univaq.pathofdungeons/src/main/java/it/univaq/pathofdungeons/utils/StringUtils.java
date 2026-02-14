package it.univaq.pathofdungeons.utils;

public class StringUtils {

    private StringUtils(){}

    public static String capitalize(String s){
        return s.substring(0,1).toUpperCase().concat(s.substring(1).toLowerCase());
    }

    public static String capitalizeSplit(String s){
        String[] strings = s.split("_");
        String out = StringUtils.capitalize(strings[0]);
        for(int i = 1; i < strings.length; i++){
            out = out.concat(" "+ strings[i].toLowerCase());
        }
        return out;
    }
}
