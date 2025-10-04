package com.jspiders.ManyToOneSC.dao;

import com.jspiders.ManyToOneSC.dto.Country;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Countrydao 
{
	public static void insertCountry(int countryId,String countryname,String capital,String president,String population)
	{
		EntityManagerFactory factory=Persistence.createEntityManagerFactory("development") ;
		System.out.println("JPA step 1 Completed!!");
		EntityManager manager=factory.createEntityManager();
		System.out.println("JPA step 2 Completed!!");
		EntityTransaction transaction=manager.getTransaction();
		System.out.println("JPA step 3 Completed!!");

		Country country=new Country();
		country.setCountryId(countryId);
		country.setCountryname(countryname);
		country.setCapital(capital);
		country.setPresident(president);
		country.setPopulation(population);


		transaction.begin();
		manager.persist(country);
		transaction.commit();
		System.out.println("Country details inserted successfully!!!!");

	}
}
