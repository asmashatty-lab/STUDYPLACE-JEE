# StudyPlaceCrud

Mini-projet JEE pour la gestion d'une study place.

## Technologies

- JSF 2
- ManagedBeans
- EJB Stateless
- JPA
- MySQL
- WildFly 17

## Modules

- Gestion des salles
- Gestion des places
- Gestion des reservations
- Page d'authentification simple

## Base de donnees

Le script SQL se trouve dans :

```text
WebContent/WEB-INF/sql/studyplacecrud.sql
```

Nom de la base :

```text
studyplacecrud
```

Datasource WildFly utilisee par le projet :

```text
java:/StudyPlaceCrudDS
```

## Lancement

Importer le projet dans Red Hat Developer Studio / Eclipse comme Dynamic Web Project, puis le deployer sur WildFly.

URL locale :

```text
http://localhost:8484/StudyPlaceCrud/
```
