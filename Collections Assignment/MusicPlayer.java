package com.java.basics;
import java.util.LinkedList;

public class MusicPlayer{
	public static void main(String[] args){
        LinkedList<String> songs=new LinkedList<>();

        songs.add("Song 1");
        songs.add("Song 2");
        songs.add("Song 3");
        songs.add("Song 4");
        songs.add("Song 5");

        System.out.println("Songs: "+songs);
        songs.addFirst("Song new");

        System.out.println("After adding at beginning: " +songs);
        songs.removeLast();

        System.out.println("After removing last song: "+songs);

        System.out.println("Previous Song: " + songs.get(0));
        System.out.println("Next Song: " + songs.get(1));
    }
}
