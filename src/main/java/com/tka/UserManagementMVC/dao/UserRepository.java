package com.tka.UserManagementMVC.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.UserManagementMVC.entity.Person;

@Repository
public class UserRepository {

	@Autowired
	private SessionFactory sessionFactory;
	
	public boolean save(Person person) {
		
		try {
			Session openSession = sessionFactory.openSession();
			Transaction tx = openSession.beginTransaction();
			openSession.save(person); //Save the person entity to the database	
			tx.commit(); //Commit the transaction
			openSession.close(); //Close the session
			return true; //If everything goes well, return true
		} catch (Exception e) {
			e.printStackTrace(); //Print the exception if any
		}
		
		return false;
	}

	public boolean validateUser(Person person) {
		try {
			Session openSession = sessionFactory.openSession();
			//Query to check if the user exists with the given email and password
			Transaction tx = openSession.beginTransaction();
			String uname = person.getUname();
			Person existingPerson = (Person) openSession.createQuery("FROM Person WHERE uname = :uname")
					.setParameter("uname", person.getUname())
					.uniqueResult();
			tx.commit();
			openSession.close(); //Close the session
			if(existingPerson != null && existingPerson.getPassword().equals(person.getPassword())) {
				return true; //User is valid
			}
		} catch (Exception e) {
			e.printStackTrace(); //Print the exception if any
		}
		return false;
	}

}
