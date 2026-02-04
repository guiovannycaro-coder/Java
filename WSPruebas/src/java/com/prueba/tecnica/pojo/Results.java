/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.prueba.tecnica.pojo;

/**
 *
 * @author Lenovo
 */
public class Results {
    public String name;
    public String url;

           public Results() {
	    }

	    public Results(String name, String url) {
	        this.name = name;
	        this.url = url;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getUrl() {
	        return url;
	    }

	    public void setUrl(String url) {
	        this.url = url;
	    }

	    @Override
	    public String toString() {
	        return "Results{" + "name=" + name + ", url=" + url + '}';
	    }
    
}
