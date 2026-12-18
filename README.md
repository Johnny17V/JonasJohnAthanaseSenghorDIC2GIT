# Projet JEE / JPA — DIC2 GIT (2026–2027)

**École Polytechnique de Thiès** — Département Génie Informatique et Télécommunications  
**Étudiant :** Jonas John Athanase Senghor  
**Enseignant :** Dr Samba SIDIBE (`ssidibe@ept.edu.sn`)

---

## Présentation

Ce dépôt contient l’ensemble des livrables des **Parties I et II** du projet **JEE / JPA** :

- **Partie I** : restauration de la base de données MySQL multi-schémas (`client`, `boutique`, `stock`), insertion d’un film, analyse des mécanismes `stock.film_text` (trigger) et `stock.film_list` (vue SQL), puis projet Maven JPA Standalone (`TestJpa` avec EclipseLink) et programme `ListActeur`.
- **Partie II** : analyse des limites du modèle existant, conception *from scratch* d’une architecture **Spring Boot 3.4 / JPA** multi-boutiques (`multi-boutique-backend/`, 12 tables dans `multi_boutique_db`, CORS configuré pour Angular), génération automatique du schéma Hibernate et Reverse Engineering MySQL Workbench (`schema.png`).

---

## Structure du dépôt

```text
.
├── 01_schema.sql                                    # Partie I : schémas client, boutique et stock (tables, vues, triggers)
├── 02_data.sql                                      # Partie I : données initiales de la boutique de DVD
├── JonasJohnAthanaseSenghorDIC2GIT/                 # Partie I : projet Maven JPA Standalone (TestJpa — EclipseLink 5.0.2)
│   ├── pom.xml
│   └── src/main/
│       ├── java/sn/ept/edu/                         # 16 entités JPA + 2 clés composites + ListActeur.java
│       └── resources/META-INF/persistence.xml
├── multi-boutique-backend/                          # Partie II : projet Spring Boot 3.4.5 / JPA multi-boutiques (Java 21)
│   ├── pom.xml
│   └── src/main/
│       ├── java/sn/ept/edu/multiboutique/           # 11 entités JPA (12 tables), 8 enums, 9 repositories, CorsConfig
│       └── resources/application.properties         # ddl-auto=update, createDatabaseIfNotExist=true, DB_PASSWORD
├── Rapport_Projet_JEE_JPA_Jonas_Senghor_Final.docx  # Rapport complet Parties I & II
├── schema.png                                       # Partie II : diagramme EER Reverse Engineering (multi_boutique_db)
├── ProjetJPAStandalone.pdf                          # Énoncé du projet
└── *.png                                            # Captures d'écran (Parties I & II)
```

---

## Prérequis & Exécution

- **Java 21+** & **Maven 3.9+**
- **MySQL 8.x**

### Partie I — Restauration MySQL & `ListActeur`

```bash
mysql -u root -p < 01_schema.sql
mysql -u root -p < 02_data.sql
```

*(Sous Windows PowerShell : `cmd /c "mysql -u root -p < 01_schema.sql"` puis `cmd /c "mysql -u root -p < 02_data.sql"`.)*  
Remplacer `YOUR_MYSQL_PASSWORD` dans `JonasJohnAthanaseSenghorDIC2GIT/src/main/resources/META-INF/persistence.xml`, puis exécuter `sn.ept.edu.ListActeur`.

### Partie II — Spring Boot (`multi-boutique-backend`)

Sous PowerShell :

```powershell
$env:DB_PASSWORD="VOTRE_MOT_DE_PASSE_MYSQL"
mvn -f multi-boutique-backend/pom.xml spring-boot:run
```

Hibernate crée automatiquement le schéma `multi_boutique_db` et ses **12 tables** InnoDB.
