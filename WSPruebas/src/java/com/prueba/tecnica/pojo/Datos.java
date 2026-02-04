/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.prueba.tecnica.pojo;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class Datos  implements Serializable{

     
      String count;
      String next;
      String previous;
       public List<Results> results;
      
    public Datos() {
    }

    public Datos(String count, String next, String previous, List<Results> results) {
        this.count = count;
        this.next = next;
        this.previous = previous;
        this.results = results;
    }

    

  
   

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
    }

    public String getNext() {
        return next;
    }

    public void setNext(String next) {
        this.next = next;
    }

    public String getPrevious() {
        return previous;
    }

    public void setPrevious(String previous) {
        this.previous = previous;
    }

    public List<Results> getResults() {
        return results;
    }

    public void setResults(List<Results> results) {
        this.results = results;
    }

   

   

    @Override
    public String toString() {
        return "Datos{" + "count=" + count + ", next=" + next + ", previous=" + previous + ", results=" + results + '}';
    }




    
     
     
}
