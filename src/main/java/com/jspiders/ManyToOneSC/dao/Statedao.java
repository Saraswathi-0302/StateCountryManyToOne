package com.jspiders.ManyToOneSC.dao;

import com.jspiders.ManyToOneSC.dto.Country;
import com.jspiders.ManyToOneSC.dto.State;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Statedao 
{

	public static void insertState(int stateId,String Statename,String chiefMinister,String language,String population,int countryId)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development") ;
		System.out.println("JPA step 1 Completed!!");
		EntityManager manager=factory.createEntityManager();
		System.out.println("JPA step 2 Completed!!");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("JPA step 3 Completed!!");
		
		
		Country country=manager.find(Country.class, countryId);
		
		State state=new State();
		
		state.setStateId(stateId);
		state.setStatename(Statename);
		state.setChiefMinister(chiefMinister);
		state.setLanguage(language);
		state.setPopulation(population);
		state.setCountry(country);
		
		
		transaction.begin();
		manager.persist(state);
		transaction.commit();
		System.out.println("State and Country details inserted successfully!!!");
		

	}
  
}
