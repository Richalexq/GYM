package com.gym.gym.service;

import com.gym.gym.model.AffiliatedModel;
import com.gym.gym.repository.AffiliatedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AffiliatedService {
    

    @Autowired

    private AffiliatedRepository repository;
 public AffiliatedModel save(AffiliatedModel affiliated) {
        return repository.save(affiliated);
    }
  public List<AffiliatedModel> getAll() {
        return repository.findAll();
    }

    public AffiliatedModel getById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }


}
