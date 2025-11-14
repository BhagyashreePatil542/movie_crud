package CRUD.Movie_CRUD.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import CRUD.Movie_CRUD.Entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
  
}

