/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seriesapp;

/**
 *
 * @author RC_Student_lab
 */
public class SeriesModel {
     // Data for each series
    String seriesId;
    String seriesName;
    int seriesAge;
    int numberOfEpisodes;

    // Constructor for creating a series
    public SeriesModel(String id, String name, int age, int episodes) {
        this.seriesId = id;
        this.seriesName = name;
        this.seriesAge = age;
        this.numberOfEpisodes = episodes;
    }

}
