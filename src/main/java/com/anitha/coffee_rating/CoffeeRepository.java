package com.anitha.coffee_rating;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CoffeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public CoffeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Get all coffees
    public List<Coffee> findAll() {

        String sql = "SELECT * FROM items";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
            new Coffee(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("votes")
            )
        );
    }

    // Vote for a coffee
    public boolean vote(int id) {

        String sql = "UPDATE items SET votes = votes + 1 WHERE id = ?";

        int rowsUpdated = jdbcTemplate.update(sql, id);

        return rowsUpdated > 0;
    }
}