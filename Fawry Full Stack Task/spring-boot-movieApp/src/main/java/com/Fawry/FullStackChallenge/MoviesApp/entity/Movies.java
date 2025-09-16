package com.Fawry.FullStackChallenge.MoviesApp.entity;

import jakarta.persistence.*;
import jakarta.persistence.Id;


@Entity
@Table(name ="movies")
public class Movies {

    //define fields

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;


    @Column(name = "imdb_id")
    private String imdb_id;

    @Column(name = "title")
    private String title;

    @Column(name = "year")
    private int year;

    @Column(name = "poster")
    private String Poster;

    @Column(name = "plot")
    private String plot;



    //define constructor


    public Movies() {
    }

    public Movies(String imdb_id, String title, int year, String poster,String plot) {
        this.imdb_id = imdb_id;
        this.title = title;
        this.year = year;
        Poster = poster;
        this.plot=plot;
    }

    //define getters and setters

    public String getPlotot() {
        return plot;
    }

    public void setPlot(String plot) {
        this.plot = plot;
    }

    public String getImdb_id() {
        return imdb_id;
    }

    public void setImdb_id(String imdb_id) {
        this.imdb_id = imdb_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getPoster() {
        return Poster;
    }

    public void setPoster(String poster) {
        Poster = poster;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    //toString()


    @Override
    public String toString() {
        return "Movies{" +
                "imdb_id=" + imdb_id +
                ", title='" + title + '\'' +
                ", year=" + year +
                ", Poster='" + Poster + '\'' +
                ", id=" + id +
                '}';
    }
}
