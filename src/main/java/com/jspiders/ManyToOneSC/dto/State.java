package com.jspiders.ManyToOneSC.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity(name="StateTab")
public class State 
{
	@Id
	private int stateId;
	private String statename;
	private String chiefMinister;
	private String language;
	private String population;
	@ManyToOne
	@JoinColumn(name="countryno",referencedColumnName="countryId")
	private Country country;
	public int getStateId() {
		return stateId;
	}
	public void setStateId(int stateId) {
		this.stateId = stateId;
	}
	public String getStatename() {
		return statename;
	}
	public void setStatename(String statename) {
		this.statename = statename;
	}
	public String getChiefMinister() {
		return chiefMinister;
	}
	public void setChiefMinister(String chiefMinister) {
		this.chiefMinister = chiefMinister;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getPopulation() {
		return population;
	}
	public void setPopulation(String population) {
		this.population = population;
	}
	public Country getCountry() {
		return country;
	}
	public void setCountry(Country country) {
		this.country = country;
	}

}
