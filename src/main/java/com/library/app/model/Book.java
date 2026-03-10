package com.library.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="book")
public class Book{
   @Id
   @GeneratedValue(strategy=GenerationType.IDENTITY)
   private Long id; 

   private String title;
   private Boolean isDigital;

   public Book(){}

   // Getter And Setter

   public Long getId(){return id;}
   public void setId(Long id){this.id=id;}

   public String getTitle(){return title;}
   public void setTitle(String title){this.title=title;}

   public Boolean getIsDigital(){return isDigital;}
   public void setIsDigital(Boolean isDigital){this.isDigital=isDigital;}
}
