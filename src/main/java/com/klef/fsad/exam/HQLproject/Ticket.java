package com.klef.fsad.exam.HQLproject;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ticket_table")
public class Ticket 
{
   @Id 
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;

   @Column(length = 100, nullable = false)
   private String name;

   @Column(nullable = false)
   private String date;

   @Column(nullable = false)
   private String status;

   // Getter and Setter for id
   public int getId() {
       return id;
   }

   public void setId(int id) {
       this.id = id;
   }

   // Getter and Setter for name
   public String getName() {
       return name;
   }

   public void setName(String name) {
       this.name = name;
   }

   // Getter and Setter for date
   public String getDate() {
       return date;
   }

   public void setDate(String date) {
       this.date = date;
   }

   // Getter and Setter for status
   public String getStatus() {
       return status;
   }

   public void setStatus(String status) {
       this.status = status;
   }

   @Override
   public String toString() {
       return "Ticket [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
   }
}