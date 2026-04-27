package com.bt.bai3.repository;

import com.bt.bai3.model.Todo;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo,Integer> {
    @Override
    <S extends Todo> S save(S entity);

    @Override
    <S extends Todo> List<S> findAll(Example<S> example);

    Todo findById(Long id);
}
