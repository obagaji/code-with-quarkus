package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.acme.entity.Person;
import org.acme.repository.DbRepository;
import org.acme.repository.DbRepositoryImp;

import java.util.List;

@ApplicationScoped
public class EntService {

    private final DbRepositoryImp dbRepositorys;
    @Inject
   public  EntService(DbRepositoryImp dbRepository)
    {
        dbRepositorys =dbRepository;
    }
    @Transactional
    public void addPerson(Person person)
    {
        dbRepositorys.persist(person);
    }
    public Person getPerson(Integer id)
    {
        if (id instanceof Integer no)
        {
            return dbRepositorys.findById(no);
        }
        else
            return new NoSuchUser().get();
    }
    public List<Person> getAllPerson()
    {
        return  dbRepositorys.findAll().stream().toList();
    }
    @Transactional
    public void updatePerson(Person person, Integer id)
    {
        Person toUpdate = dbRepositorys.findById(id);
        toUpdate.setAmount(person.getAmount());
        toUpdate.setCost(person.getCost());
        toUpdate.setPersonAddress(person.getPersonAddress());
        toUpdate.setCountry(person.getCountry());
        toUpdate.setState(person.getState());
        toUpdate.setStreet(person.getStreet());
        toUpdate.setFullName(person.getFullName());
        dbRepositorys.persist(toUpdate);
    }
    @Transactional
    public void deletePerson(Integer id)
    {
         dbRepositorys.deleteById(id);
    }
}
