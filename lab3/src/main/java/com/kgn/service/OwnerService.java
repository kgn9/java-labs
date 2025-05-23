package com.kgn.service;

import com.kgn.controller.OwnerNotFoundException;
import com.kgn.dao.OwnerDao;
import com.kgn.entities.Owner;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;
import java.util.List;

@Service
@AllArgsConstructor
public class OwnerService {
    private final OwnerDao ownerDao;

    public Page<Owner> findAll(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return ownerDao.findAll(pageable);
    }

    public Owner findById(Long id) {
        return ownerDao.findById(id).orElseThrow(OwnerNotFoundException::new);
    }

    public Owner findByName(String name) {
        return ownerDao.findByName(name).orElseThrow(OwnerNotFoundException::new);
    }

    public Owner add(Owner owner) {
        return ownerDao.save(owner);
    }

    public Owner update(Owner owner) {
        return ownerDao.save(owner);
    }
}
