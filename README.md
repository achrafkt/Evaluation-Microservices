# Évaluation : Hibernate / JPA avec MySQL

Ce dépôt contient la réalisation des **trois exercices** de l'évaluation. Chaque exercice est une application Java en couches (persistance + service) construite avec **Hibernate 6 (JPA)** et **MySQL** :

| # | Module Maven | Sujet | Base MySQL |
|---|--------------|-------|------------|
| 1 | [`exercice1-gestion-stock`](exercice1-gestion-stock) | Gestion du stock d'un magasin de produits informatiques | `gestion_stock` |
| 2 | [`exercice2-gestion-projets`](exercice2-gestion-projets) | Suivi du temps passé sur les projets d'un bureau d'études | `gestion_projets` |
| 3 | [`exercice3-etat-civil`](exercice3-etat-civil) | Gestion des citoyens et des mariages d'une province | `etat_civil` |

> Les commentaires du code source sont rédigés **en chinois (中文注释)**. Les messages affichés à l'exécution sont en français, au format demandé par l'énoncé.

---

## Sommaire

1. [Technologies](#1-technologies)
2. [Structure du dépôt](#2-structure-du-dépôt)
3. [Architecture commune](#3-architecture-commune)
4. [Installation et exécution](#4-installation-et-exécution)
5. [Exercice 1 : gestion de stock](#5-exercice-1--gestion-de-stock)
6. [Exercice 2 : gestion de projets](#6-exercice-2--gestion-de-projets)
7. [Exercice 3 : gestion de l'état civil](#7-exercice-3--gestion-de-létat-civil)
8. [Tests JUnit](#8-tests-junit)
9. [Choix techniques](#9-choix-techniques)

---

## 1. Technologies

| Outil | Version |
|-------|---------|
| Java | 17 (testé avec JDK 21) |
| Maven | 3.9 |
| Hibernate ORM | 6.6.29.Final (API `jakarta.persistence`) |
| MySQL | 8.4 (pilote `mysql-connector-j` 8.3.0) |
| JUnit | 5.10 |

---

## 2. Structure du dépôt

```
Evaluation-Microservices/
├── pom.xml                        # POM parent (dépendances communes, 3 modules)
├── .mvn/jvm.config                # Force l'UTF-8 dans la console (accents)
├── database/                      # Dumps SQL des 3 bases générées
│   ├── gestion_stock.sql
│   ├── gestion_projets.sql
│   └── etat_civil.sql
├── screenshots/                   # Captures des exécutions et des bases
│
├── exercice1-gestion-stock/
│   └── src/main/java/ma/projet/
│       ├── classes/   Categorie, Produit, Commande, LigneCommandeProduit, LigneCommandePK
│       ├── dao/       IDao
│       ├── service/   AbstractService, ProduitService, CategorieService,
│       │              CommandeService, LigneCommandeService
│       ├── util/      HibernateUtil, Formats
│       └── test/      TestGestionStock (programme principal), JeuDeDonnees
│
├── exercice2-gestion-projets/
│   └── src/main/java/ma/projet/
│       ├── classes/   Employe, Projet, Tache, EmployeTache, EmployeTachePK
│       ├── dao/       IDao
│       ├── service/   AbstractService, ProjetService, TacheService,
│       │              EmployeService, EmployeTacheService
│       ├── util/      HibernateUtil, Formats
│       └── test/      TestGestionProjets, JeuDeDonnees
│
└── exercice3-etat-civil/
    └── src/main/java/ma/projet/
        ├── beans/     Personne (@MappedSuperclass), Homme, Femme, Mariage
        ├── dao/       IDao
        ├── service/   AbstractService, HommeService, FemmeService, MariageService
        ├── util/      HibernateUtil, Formats
        └── test/      TestEtatCivil, JeuDeDonnees
```

Chaque module contient aussi :
- `src/main/resources/application.properties` : la configuration Hibernate/MySQL ;
- `src/test/java/ma/projet/*Test.java` : les tests JUnit avec assertions.

---

## 3. Architecture commune

Les trois exercices suivent la même architecture en couches :

```mermaid
flowchart LR
    T["Programme de test<br/>ma.projet.test"] --> S["Services<br/>ma.projet.service"]
    S -->|implements| D["IDao#lt;T#gt;<br/>ma.projet.dao"]
    S --> U["HibernateUtil<br/>ma.projet.util"]
    U -->|lit| P["application.properties"]
    U --> E["Entités JPA<br/>classes / beans"]
    E --> DB[("MySQL")]
```

### Couche persistance

- **Entités** annotées avec JPA (`@Entity`, `@Table`, `@ManyToOne`, `@OneToMany`, `@EmbeddedId`, `@MapsId`, `@NamedQuery`, `@NamedNativeQuery`, `@MappedSuperclass`).
- **`application.properties`** : URL JDBC, identifiants, dialecte et stratégie `hbm2ddl`. La base est créée automatiquement (`createDatabaseIfNotExist=true`) :

```properties
hibernate.connection.driver_class=com.mysql.cj.jdbc.Driver
hibernate.connection.url=jdbc:mysql://localhost:3306/gestion_stock?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
hibernate.connection.username=root
hibernate.connection.password=
hibernate.dialect=org.hibernate.dialect.MySQLDialect
hibernate.hbm2ddl.auto=create
hibernate.show_sql=false
```

- **`HibernateUtil`** charge ce fichier depuis le classpath, enregistre les entités (`addAnnotatedClass`) et construit **une seule** `SessionFactory` (singleton).

### Couche service

- **`IDao<T>`** : l'interface générique demandée.

```java
public interface IDao<T> {
    boolean create(T o);
    boolean update(T o);
    boolean delete(T o);
    T findById(Serializable id);   // Integer ou clé composée (LigneCommandePK, EmployeTachePK)
    List<T> findAll();
}
```

- **`AbstractService<T>`** implémente une seule fois le CRUD et la gestion des sessions et transactions (commit, ou rollback en cas d'erreur). Chaque service (`ProduitService`, `ProjetService`, `HommeService`…) l'étend, déclare `implements IDao<T>` et ajoute ses méthodes métier.

---

## 4. Installation et exécution

### Prérequis

- JDK 17 ou plus récent, et Maven 3.8 ou plus récent ;
- un serveur **MySQL** sur `localhost:3306` avec l'utilisateur `root` sans mot de passe (configuration par défaut de XAMPP, WAMP ou Laragon).
  Si vos identifiants sont différents, modifiez `hibernate.connection.username` / `password` dans le fichier `application.properties` de chaque module.

> Il n'est pas nécessaire de créer les bases à la main : Hibernate les crée, ainsi que leurs tables, au démarrage.

### Commandes

```bash
git clone https://github.com/achrafkt/Evaluation-Microservices.git
cd Evaluation-Microservices

# Compiler les 3 modules et lancer tous les tests JUnit
mvn clean install

# Lancer le programme de test de chaque exercice
mvn -q -pl exercice1-gestion-stock   compile exec:java
mvn -q -pl exercice2-gestion-projets compile exec:java
mvn -q -pl exercice3-etat-civil      compile exec:java
```

Vous pouvez aussi lancer directement les classes `TestGestionStock`, `TestGestionProjets` et `TestEtatCivil` depuis l'IDE (IntelliJ, Eclipse ou VS Code).

> `hbm2ddl.auto=create` recrée les tables à chaque lancement, ce qui rend les résultats reproductibles. Pour conserver les données d'un lancement à l'autre, remplacez cette valeur par `update`.

---

## 5. Exercice 1 : gestion de stock

### Modèle

```mermaid
classDiagram
    class Categorie {
        int id
        String code
        String libelle
    }
    class Produit {
        int id
        String reference
        float prix
    }
    class Commande {
        int id
        LocalDate date
    }
    class LigneCommandeProduit {
        LigneCommandePK id
        int quantite
    }
    Categorie "1" --> "*" Produit : produits
    Produit "1" --> "*" LigneCommandeProduit
    Commande "1" --> "*" LigneCommandeProduit : lignes
```

`LigneCommandeProduit` représente l'association *plusieurs-à-plusieurs avec attribut* (la quantité) entre `Produit` et `Commande`. Sa clé primaire est composée : `@EmbeddedId LigneCommandePK(produit_id, commande_id)` combinée à `@MapsId`.

### Méthodes demandées (`ProduitService`)

| Fonctionnalité | Méthode | Technique |
|----------------|---------|-----------|
| Produits par catégorie | `findByCategorie` / `afficherProduitsParCategorie` | HQL |
| Produits commandés entre deux dates | `findProduitsCommandesEntre` / `afficherProduitsCommandesEntre` | HQL `select distinct ... between` |
| Produits d'une commande donnée | `findLignesParCommande` / `afficherProduitsParCommande` | HQL `join fetch` |
| Produits dont le prix est supérieur à 100 DH | `findByPrixSuperieur` / `afficherProduitsPrixSuperieur` | **Requête nommée** `Produit.findByPrixSuperieur` |

```java
@NamedQuery(name = "Produit.findByPrixSuperieur",
            query = "from Produit p where p.prix > :prix order by p.prix")
```

### Résultat attendu et résultat obtenu

La commande n° 4 du jeu de données reproduit l'exemple de l'énoncé :

```
Commande : 4     Date : 14 Mars 2013
Liste des produits :
Référence   Prix    Quantité
ES12        120 DH  7
ZR85        100 DH  14
EE85        200 DH  5
```

### Captures

| Exécution de `TestGestionStock` | Base `gestion_stock` |
|---|---|
| ![Exercice 1 - exécution](screenshots/ex1-execution.png) | ![Exercice 1 - MySQL](screenshots/ex1-base-mysql.png) |

---

## 6. Exercice 2 : gestion de projets

### Modèle

```mermaid
classDiagram
    class Employe {
        int id
        String nom
        String prenom
        String telephone
    }
    class Projet {
        int id
        String nom
        LocalDate dateDebut
        LocalDate dateFin
    }
    class Tache {
        int id
        String nom
        LocalDate dateDebut
        LocalDate dateFin
        double prix
    }
    class EmployeTache {
        EmployeTachePK id
        LocalDate dateDebutReelle
        LocalDate dateFinReelle
    }
    Employe "1" --> "*" Projet : chefProjet
    Projet "1" --> "*" Tache : taches
    Employe "1" --> "*" EmployeTache
    Tache "1" --> "*" EmployeTache
```

- `Projet.chefProjet` correspond à l'employé qui **gère** le projet.
- `Tache` porte les dates **planifiées** et le prix.
- `EmployeTache` (clé composée `employe_id, tache_id`) porte les dates **réelles** d'exécution.

### Méthodes demandées

| Service | Fonctionnalité | Méthode | Technique |
|---------|----------------|---------|-----------|
| `EmployeService` | Tâches réalisées par un employé | `findTachesRealisees` / `afficherTachesRealisees` | HQL `join fetch` |
| `EmployeService` | Projets gérés par un employé | `findProjetsGeres` / `afficherProjetsGeres` | HQL |
| `ProjetService` | Tâches planifiées d'un projet | `findTachesPlanifiees` / `afficherTachesPlanifiees` | HQL |
| `ProjetService` | Tâches réalisées avec les dates réelles | `findTachesRealisees` / `afficherTachesRealisees` | HQL `select new record(...)` + `group by` |
| `TacheService` | Tâches dont le prix est supérieur à 1000 DH | `findByPrixSuperieur` / `afficherTachesPrixSuperieur` | **Requête nommée** `Tache.findByPrixSuperieur` |
| `TacheService` | Tâches réalisées entre deux dates | `findTachesRealiseesEntre` / `afficherTachesRealiseesEntre` | HQL |

> Une tâche peut être réalisée par plusieurs employés. Pour afficher une seule ligne par tâche, `afficherTachesRealisees` retient la date de début réelle la plus ancienne (`min`) et la date de fin réelle la plus récente (`max`).

### Résultat obtenu, conforme à l'exemple de l'énoncé

```
Projet : 4      Nom : Gestion de stock   Date début : 14 Janvier 2013
Liste des tâches:
Num Nom            Date Début Réelle   Date Fin Réelle
12  Analyse        10/02/2013          20/02/2013
13  Conception     10/03/2013          15/03/2013
14  Développement  10/04/2013          25/04/2013
```

### Captures

| Exécution de `TestGestionProjets` | Base `gestion_projets` |
|---|---|
| ![Exercice 2 - exécution](screenshots/ex2-execution.png) | ![Exercice 2 - MySQL](screenshots/ex2-base-mysql.png) |

---

## 7. Exercice 3 : gestion de l'état civil

### Modèle (package `ma.projet.beans`)

```mermaid
classDiagram
    class Personne {
        <<MappedSuperclass>>
        int id
        String nom
        String prenom
        String telephone
        String adresse
        LocalDate dateNaissance
    }
    class Homme
    class Femme
    class Mariage {
        int id
        LocalDate dateDebut
        LocalDate dateFin
        int nbrEnfant
    }
    Personne <|-- Homme
    Personne <|-- Femme
    Homme "1" --> "*" Mariage : mariages
    Femme "1" --> "*" Mariage : mariages
```

- `Personne` est une `@MappedSuperclass` : ses attributs sont copiés dans les tables `homme` et `femme`.
- Dans `Mariage`, `dateFin = null` signifie que le mariage est **en cours**. Une date de fin renseignée signifie que le mariage est **échoué** (terminé).
- La base MySQL `etat_civil` est **générée automatiquement** par Hibernate. Son dump se trouve dans [`database/etat_civil.sql`](database/etat_civil.sql).

### Méthodes demandées

| Service | Fonctionnalité | Méthode | Technique |
|---------|----------------|---------|-----------|
| `HommeService` | Épouses d'un homme entre deux dates | `findEpousesEntreDates` / `afficherEpousesEntreDates` | HQL |
| `FemmeService` | Nombre d'enfants d'une femme entre deux dates | `nombreEnfantsEntreDates` | **Requête native nommée** `Femme.nombreEnfantsEntreDates` |
| `FemmeService` | Femmes mariées au moins deux fois | `findMarieesAuMoinsDeuxFois` | **Requête nommée** `Femme.marieesAuMoinsDeuxFois` |
| `HommeService` | Nombre d'hommes mariés à quatre femmes entre deux dates | `nombreHommesMariesAQuatreFemmes` (+ `findHommesMariesAQuatreFemmes`) | **API Criteria** (sous-requête `countDistinct`) |
| `HommeService` | Mariages d'un homme avec leurs détails | `findMariages` / `afficherMariages` | HQL `join fetch` |
| `FemmeService` | Femme la plus âgée | `findPlusAgee` | HQL `order by` + `setMaxResults(1)` |

Requêtes définies sur l'entité `Femme` :

```java
@NamedNativeQuery(
    name = "Femme.nombreEnfantsEntreDates",
    query = "SELECT COALESCE(SUM(m.nbr_enfant), 0) FROM mariage m "
          + "WHERE m.femme_id = :femmeId AND m.date_debut BETWEEN :dateDebut AND :dateFin",
    resultClass = Long.class)

@NamedQuery(
    name = "Femme.marieesAuMoinsDeuxFois",
    query = "select f from Femme f where (select count(m) from Mariage m where m.femme = f) >= 2 order by f.nom")
```

Requête construite avec l'API Criteria (`HommeService`) :

```java
Subquery<Long> sq = cq.subquery(Long.class);
Root<Mariage> m = sq.from(Mariage.class);
sq.select(cb.countDistinct(m.get("femme")))
  .where(cb.equal(m.get("homme"), h),
         cb.between(m.<LocalDate>get("dateDebut"), debut, fin));
cq.select(cb.count(h)).where(cb.equal(sq, 4L));
```

### Programme de test (`TestEtatCivil`)

Le programme suit les étapes demandées par l'énoncé :

1. Créer 10 femmes et 5 hommes, puis 13 mariages.
2. Afficher la liste des femmes.
3. Afficher la femme la plus âgée : **NADIA BENNIS**.
4. Afficher les épouses de SAFI SAID entre 1989 et 1999.
5. Afficher le nombre d'enfants d'une femme entre deux dates (requête native nommée).
6. Afficher les femmes mariées deux fois ou plus : KARIMA ALAMI, NADIA BENNIS, LAILA CHAOUI.
7. Afficher les hommes mariés à quatre femmes entre 1985 et 2005 (API Criteria) : **1**, SAFI SAID.
8. Afficher les mariages de SAFI SAID avec tous les détails.

Résultat obtenu, conforme à l'exemple de l'énoncé :

```
Nom : SAFI SAID
Mariages En Cours :
1. Femme : SALIMA RAMI    Date Début : 03/09/1990    Nbr Enfants : 4
2. Femme : AMAL ALI       Date Début : 03/09/1995    Nbr Enfants : 2
3. Femme : WAFA ALAOUI    Date Début : 04/11/2000    Nbr Enfants : 3

Mariages échoués :
1. Femme : KARIMA ALAMI   Date Début : 03/09/1989
Date Fin : 03/09/1990    Nbr Enfants : 0
```

### Captures

| Exécution de `TestEtatCivil` | Base `etat_civil` |
|---|---|
| ![Exercice 3 - exécution](screenshots/ex3-execution.png) | ![Exercice 3 - MySQL](screenshots/ex3-base-mysql.png) |

---

## 8. Tests JUnit

En plus des programmes de test qui affichent les résultats, chaque module contient une classe JUnit 5. Ces tests vérifient automatiquement, par des assertions, chaque méthode métier et le CRUD :

| Classe | Nombre de tests | Ce qui est vérifié |
|--------|:---------------:|--------------------|
| `GestionStockTest` | 5 | CRUD, produits par catégorie, produits commandés entre deux dates, produits d'une commande, prix supérieur à 100 DH |
| `GestionProjetsTest` | 7 | CRUD, tâches d'un employé, projets gérés, tâches planifiées, tâches réalisées (min/max), prix supérieur à 1000 DH, tâches entre deux dates |
| `EtatCivilTest` | 7 | 10 femmes et 5 hommes, femme la plus âgée, épouses entre deux dates, requête native, requête nommée, Criteria, détails des mariages |

```bash
mvn clean test
```

![Tests JUnit](screenshots/tests-junit.png)

**Résultat : 19 tests, 0 échec.** Les tests nécessitent un serveur MySQL démarré.

---

## 9. Choix techniques

- **Hibernate 6 / Jakarta Persistence** : version actuelle d'Hibernate. Les dates sont manipulées avec `java.time.LocalDate`, que Hibernate 6 gère nativement, sans `@Temporal`.
- **Une `SessionFactory` unique** dans `HibernateUtil`, et **une `Session` par opération** dans `AbstractService`. Le `rollback` s'exécute dans la portée de la session.
- **Clés composées** (`LigneCommandePK`, `EmployeTachePK`) avec `@EmbeddedId` et `@MapsId`. Les services correspondants surchargent `create` pour utiliser `merge`, car `persist` refuse des associations détachées utilisées par `@MapsId`.
- **`join fetch`** dans les requêtes d'affichage, pour éviter les `LazyInitializationException` une fois la session fermée.
- **Requêtes nommées** (`@NamedQuery`) et **requête native nommée** (`@NamedNativeQuery`) déclarées directement sur les entités.
- **Jeux de données** (`JeuDeDonnees`) partagés entre le programme de test et les tests JUnit. Ils sont construits pour reproduire exactement les exemples de l'énoncé : commande n° 4, projet n° 4 avec les tâches 12, 13 et 14, et l'homme SAFI SAID.
- **Formatage** centralisé dans `Formats` : dates en français (« 14 Mars 2013 », « 03/09/1990 ») et prix en DH.
- **Logs Hibernate** réduits au niveau `SEVERE` pour garder une console lisible. Pour voir les requêtes SQL générées, passez `hibernate.show_sql=true`.
