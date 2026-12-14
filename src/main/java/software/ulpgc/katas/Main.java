package software.ulpgc.katas;

import software.ulpgc.katas.architecture.Person;
import software.ulpgc.katas.architecture.PersonStore;
import software.ulpgc.katas.infrastructure.SqlPersonStore;
import software.ulpgc.katas.infrastructure.dialects.MySqlDialect;
import software.ulpgc.katas.infrastructure.dialects.SqliteDialect;

import java.io.IOException;
import java.sql.*;
import java.time.Instant;
import java.util.List;

public class Main {
    static void main() throws SQLException, IOException {
        try (PersonStore source = new SqlPersonStore("jdbc:sqlite:db/sqlite/miapp.db", new SqliteDialect());
             PersonStore target = new SqlPersonStore("jdbc:mysql://localhost:3306/people?user=user&password=1234", new MySqlDialect());
        ) {
            source.store(List.of(
                    new Person(1, "Persona1", Instant.now()),
                    new Person(2, "Persona2", Instant.now()),
                    new Person(3, "Persona3", Instant.now()),
                    new Person(4, "Persona4", Instant.now()),
                    new Person(5, "Persona5", Instant.now()),
                    new Person(6, "Persona6", Instant.now()),
                    new Person(7, "Persona7", Instant.now())
            ));
            target.store(source.loadAll());
        }
    }
}
