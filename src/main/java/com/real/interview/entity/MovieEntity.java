package com.real.interview.entity;

import jakarta.persistence.*;

@Entity
public class MovieEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  private String title;

  @Column(name = "release_year")
  private Integer year;

  protected MovieEntity() {}

  public MovieEntity(String title, Integer year) {
    this.title = title;
    this.year = year;
  }

  @Override
  public String toString() {
    return "MovieEntity{" + "id=" + id + ", title='" + title + '\'' + ", year=" + year + '}';
  }

  public Long getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public Integer getYear() {
    return year;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public void setYear(Integer year) {
    this.year = year;
  }
}
