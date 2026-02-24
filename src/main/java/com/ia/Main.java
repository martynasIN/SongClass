package com.ia;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {


        ArrayList<Song> songs = new ArrayList<>();


        songs.add(new Song("Shape of You", "Ed Sheeran", "Divide", 233, "Pop"));
        songs.add(new Song("Blinding Lights", "The Weeknd", "After Hours", 200, "Synthwave"));
        songs.add(new Song("Believer", "Imagine Dragons", "Evolve", 204, "Rock"));
        songs.add(new Song("Someone Like You", "Adele", "21", 285, "Pop"));
        songs.add(new Song("Smells Like Teen Spirit", "Nirvana", "Nevermind", 301, "Grunge"));
        songs.add(new Song("Bad Guy", "Billie Eilish", "When We All Fall Asleep", 194, "Pop"));
        songs.add(new Song("Thunder", "Imagine Dragons", "Evolve", 187, "Rock"));
        songs.add(new Song("Halo", "Beyonce", "I Am... Sasha Fierce", 261, "R&B"));
        songs.add(new Song("Counting Stars", "OneRepublic", "Native", 257, "Pop"));
        songs.add(new Song("Radioactive", "Imagine Dragons", "Night Visions", 186, "Rock"));


        bubbleSort(songs);


        System.out.println("Sorted songs:");
        for (Song song : songs) {
            System.out.println(song);
        }
    }


    public static void bubbleSort(ArrayList<Song> songs) {

        int n = songs.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                if (songs.get(j).getName()
                        .compareTo(songs.get(j + 1).getName()) > 0) {

                    Song temp = songs.get(j);
                    songs.set(j, songs.get(j + 1));
                    songs.set(j + 1, temp);
                }
            }
        }
    }
}