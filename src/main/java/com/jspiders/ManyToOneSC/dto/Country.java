package com.jspiders.ManyToOneSC.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name="Country")
public class Country 
{
  @Id
  private int countryId;
  private String countryname;
  private String capital;
  private String president;
  private String population;
  
  public int getCountryId() {
	return countryId;
}
public void setCountryId(int countryId) {
	this.countryId = countryId;
}
public String getCountryname() {
	return countryname;
}
public void setCountryname(String countryname) {
	this.countryname = countryname;
}
public String getCapital() {
	return capital;
}
public void setCapital(String capital) {
	this.capital = capital;
}
public String getPresident() {
	return president;
}
public void setPresident(String president) {
	this.president = president;
}
public String getPopulation() {
	return population;
}
public void setPopulation(String population) {
	this.population = population;
}

}
