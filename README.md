# spring-hibernate-demo

Petit TP pour apprendre Spring + Hibernate + MySQL.

## Structure

- src/main/java/
  - dao/
  - entities/
  - metier/
  - util/
- src/main/resources/
  - application.properties

## Prérequis
- MySQL installé avec une base `base` (ou changez l'URL dans `application.properties`).
- Java 11+
- Maven

## Commandes
- Build: `mvn -q clean package`
- Run test classes (ex. TestHibernate): `mvn -q exec:java -Dexec.mainClass=test.TestHibernate` (requires exec plugin if desired)

## Remarques
- `application.properties` contient la configuration de connexion à MySQL.
- Le DAO `ProductDaoImpl` est annoté `@Repository` et géré par Spring.
- Les tables seront créées automatiquement par Hibernate (ddl-auto=update).