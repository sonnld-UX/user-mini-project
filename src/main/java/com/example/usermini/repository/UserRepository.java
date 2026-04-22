package com.example.usermini.repository;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.annotation.Query;
import io.micronaut.data.repository.CrudRepository;
import com.example.usermini.model.User;

import java.util.List;
import java.util.Optional;

@JdbcRepository(dialect = Dialect.POSTGRES)
public interface UserRepository extends CrudRepository<User, Long> {
    @Query(value = """
            SELECT * FROM users
            WHERE email = :email
            LIMIT 1
            """, nativeQuery = true)
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findAll();
}
