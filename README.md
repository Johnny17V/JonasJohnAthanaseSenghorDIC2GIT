# Projet JEE / JPA — DIC2 GIT (2026–2027)

**École Polytechnique de Thiès** — Département Génie Informatique et Télécommunications  
**Étudiant :** Jonas John Athanase Senghor  
**Enseignant :** Dr Samba SIDIBE (`ssidibe@ept.edu.sn`)

---

## Présentation

Ce dépôt contient les livrables du projet **JEE / JPA** (restauration et modernisation du système d’information d’une boutique de vente/location de DVD) :

- **Partie I (achevée)** : restauration de la base de données MySQL multi-schémas (`client`, `boutique`, `stock`), insertion d’un film et analyse des mécanismes `stock.film_text` (trigger) / `stock.film_list` (vue SQL), puis projet Maven JPA Standalone (`TestJpa` avec EclipseLink) et programme `ListActeur`.
- **Partie II (à venir)** : analyse des limites du modèle existant et conception d’une nouvelle architecture multi-boutiques avec **Spring Boot** et **Angular**.

---

## Structure du dépôt

```text
.
├── 01_schema.sql                                  # Création des schémas client, boutique et stock (tables, vues, triggers, routines)
├── 02_data.sql                                    # Données initiales de la boutique de DVD
├── JonasJohnAthanaseSenghorDIC2GIT/               # Projet Maven JPA Standalone (TestJpa — EclipseLink 5.0.2, Java 21)
│   ├── pom.xml
│   └── src/main/
│       ├── java/sn/ept/edu/                       # 16 entités JPA + 2 clés composites + ListActeur.java
│       └── resources/META-INF/persistence.xml     # Configuration de l'unité de persistance "entreprise"
├── Rapport_Projet_JEE_JPA_Jonas_Senghor.docx      # Rapport complet de la Partie I (+ structure Partie II)
├── ProjetJPAStandalone.pdf                        # Énoncé du projet
└── *.png                                          # Captures d'écran de réalisation (Partie I)
```

---

## Prérequis & Exécution (Partie I)

- **Java 21** & **Maven 3.9+**
- **MySQL 8.x**

### 1. Restaurer la base de données MySQL

```bash
mysql -u root -p < 01_schema.sql
mysql -u root -p < 02_data.sql
```

*(Sous Windows PowerShell, utiliser `cmd /c "mysql -u root -p < 01_schema.sql"` puis `cmd /c "mysql -u root -p < 02_data.sql"`.)*

### 2. Configurer le mot de passe MySQL

Dans `JonasJohnAthanaseSenghorDIC2GIT/src/main/resources/META-INF/persistence.xml`, remplacer `YOUR_MYSQL_PASSWORD` par votre mot de passe MySQL local :

```xml
<property name="jakarta.persistence.jdbc.password" value="YOUR_MYSQL_PASSWORD"/>
```

### 3. Compiler et exécuter `ListActeur`

Ouvrir `JonasJohnAthanaseSenghorDIC2GIT/` dans IntelliJ IDEA et exécuter `sn.ept.edu.ListActeur`, ou en ligne de commande :

```bash
cd JonasJohnAthanaseSenghorDIC2GIT
mvn compile
```
