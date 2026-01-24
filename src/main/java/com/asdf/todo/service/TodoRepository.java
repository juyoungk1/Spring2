package com.asdf.todo.service;

import com.asdf.todo.entity.Todo;
import org.springframework.data.repository.Repository;

interface TodoRepository extends Repository<Todo, Long> {
}
