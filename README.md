# devops-s2-caleb-essegnon

Projet Maven de l'activité S2 du cours DevOps (D-CLIC) : une calculatrice Java et ses tests JUnit 5, construite automatiquement par Jenkins à chaque modification du dépôt Git.

## Contenu

| Chemin | Rôle |
| --- | --- |
| `pom.xml` | Description Maven du projet (dépendances, plugins, cycle de vie) |
| `src/main/java/.../Calculatrice.java` | Code applicatif |
| `src/test/java/.../CalculatriceTest.java` | 5 tests unitaires JUnit 5 |
| `Jenkinsfile` | Pipeline déclaratif équivalent au job Maven (bonus) |

## Prérequis

- JDK 17 ou plus récent pour compiler (JDK 21 recommandé, c'est aussi celui qui exécute Jenkins)
- Maven 3.9 ou plus récent
- Git

## Construire localement

```bash
mvn -B clean package        # compile, exécute les tests, produit target/*.jar
java -jar target/devops-s2-caleb-essegnon-1.0.0-SNAPSHOT.jar
```

Les rapports de tests sont écrits dans `target/surefire-reports/`.

## Intégration continue

Job Jenkins `calculatrice-ci` (type « Projet Maven ») :

- Gestion du code source : Git, branche `*/main`
- Déclencheur : Scrutation de l'outil de gestion de version (Poll SCM) `H/2 * * * *`
- Goals Maven : `clean package`
- Post-build : archivage de `target/*.jar`, rapports JUnit publiés automatiquement

## Auteur

- Caleb Essegnon
