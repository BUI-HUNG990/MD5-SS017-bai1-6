package edu.service;

import edu.model.Bus;
import edu.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    public Page<Bus> getAll(Pageable pageable) {
        return busRepository.findAll(pageable);
    }

    public Bus save(Bus bus) {
        return busRepository.save(bus);
    }
    public Optional<Bus> findById(Long id) {
        return busRepository.findById(id);
    }

    public void deleteById(Long id) {
        busRepository.deleteById(id);
    }

    public List<Bus> findAll() {
        return busRepository.findAll();
    }
}

