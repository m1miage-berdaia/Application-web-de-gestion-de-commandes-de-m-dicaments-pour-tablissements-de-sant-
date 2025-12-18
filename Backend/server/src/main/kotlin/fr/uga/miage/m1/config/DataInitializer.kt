package fr.uga.miage.m1.server.config

import jakarta.annotation.PostConstruct
import org.hibernate.reactive.stage.Stage
import org.springframework.stereotype.Component
import java.util.logging.Logger

@Component
class DataInitializer(
    private val sessionFactory: Stage.SessionFactory
) {

    private val logger = Logger.getLogger(DataInitializer::class.java.name)

    @PostConstruct
    fun initialize() {
        logger.info(" Starting data initialization...")

        val sqlScript = javaClass.classLoader
            .getResource("data.sql")
            ?.readText()
            ?: run {
                logger.warning(" data.sql not found!")
                return
            }

        val statements = sqlScript
            .split(";")
            .map { it.trim() }
            .filter { it.isNotBlank() }

        if (statements.isEmpty()) {
            logger.warning(" No SQL statements found!")
            return
        }

        executeStatements(statements, 0)
    }

    private fun executeStatements(statements: List<String>, index: Int) {
        if (index >= statements.size) {
            logger.info("Data initialization completed!")
            return
        }

        val sql = statements[index]

        sessionFactory.withSession { session ->
            session.createNativeQuery<Any>(sql)
                .executeUpdate()
                .thenAccept { rowCount ->
                    logger.info("Statement ${index + 1}/${statements.size}: ${sql.take(50)}... (${rowCount} rows)")
                    executeStatements(statements, index + 1)
                }
                .exceptionally { error ->
                    logger.severe("Failed statement ${index + 1}: ${sql.take(50)}...")
                    logger.severe("Error: ${error.message}")
                    executeStatements(statements, index + 1)
                    null
                }
        }
    }
}
