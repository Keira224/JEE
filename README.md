# TP4_JEE - Application CRUD Java EE

Application Web Java EE realisee avec Servlet, JSP, JDBC, JSTL, Bootstrap et MySQL.

Elle permet de gerer des produits avec les operations CRUD :

- rechercher des produits ;
- ajouter un produit ;
- supprimer un produit ;
- modifier un produit.

## Prerequis

- JDK 8 ou plus recent ;
- Apache Tomcat 9 ;
- MySQL ou MariaDB ;
- Eclipse IDE for Enterprise Java and Web Developers.

## Configuration de la base de donnees

Creer la base et la table avec le fichier :

```sql
schema.sql
```

Ou executer manuellement :

```sql
CREATE DATABASE IF NOT EXISTS DB_MVC_CAT;

USE DB_MVC_CAT;

CREATE TABLE IF NOT EXISTS produits (
  ID_PRODUIT int(11) NOT NULL AUTO_INCREMENT,
  NOM_PRODUIT varchar(25) NOT NULL,
  PRIX double NOT NULL,
  PRIMARY KEY (ID_PRODUIT)
) ENGINE=InnoDB DEFAULT CHARSET=latin1 AUTO_INCREMENT=1;
```

## Configuration de la connexion

Le vrai fichier de configuration contient le mot de passe de la base. Il n'est pas versionne dans Git.

Copier le fichier exemple :

```text
src/metier/db.properties.example
```

vers :

```text
src/metier/db.properties
```

Puis modifier les valeurs selon votre machine :

```properties
db.driver=com.mysql.jdbc.Driver
db.url=jdbc:mysql://localhost:3308/DB_MVC_CAT?characterEncoding=latin1&useSSL=false
db.username=root
db.password=VOTRE_MOT_DE_PASSE
```

Si MySQL utilise le port `3306`, remplacer `3308` par `3306`.

La partie `characterEncoding=latin1&useSSL=false` est importante avec le driver MySQL ancien `mysql-connector-java-5.1.5.jar`, surtout avec MySQL 8.

## Import dans Eclipse

1. Ouvrir Eclipse.
2. `File > Import...`
3. Choisir `Existing Projects into Workspace`.
4. Selectionner le dossier du projet `TP4_JEE`.
5. Cliquer sur `Finish`.
6. Faire `Project > Clean`.

## Configuration de Tomcat dans Eclipse

1. `Window > Preferences`.
2. `Server > Runtime Environments`.
3. Cliquer sur `Add`.
4. Choisir `Apache Tomcat v9.0`.
5. Selectionner le dossier d'installation de Tomcat.
6. Valider.
7. Dans l'onglet `Servers`, creer un nouveau serveur Tomcat.
8. Ajouter le projet `TP4_JEE` au serveur.
9. Demarrer le serveur.

## URL de test

Selon le port Tomcat configure :

```text
http://localhost:8080/TP4_JEE/index.do
```

ou :

```text
http://localhost:8081/TP4_JEE/index.do
```

## Structure du projet

- `src/metier/entities/Produit.java` : entite Produit.
- `src/metier/SingletonConnection.java` : connexion JDBC.
- `src/dao/IProduitDao.java` : interface DAO.
- `src/dao/ProduitDaoImpl.java` : implementation JDBC du DAO.
- `src/web/ControleurServlet.java` : controleur MVC.
- `WebContent/*.jsp` : vues JSP.
- `WebContent/WEB-INF/lib` : librairies MySQL et JSTL.

## Remarque importante

Ne pas envoyer `src/metier/db.properties` sur GitHub, car il contient le mot de passe de la base de donnees. Utiliser seulement `db.properties.example` pour partager la configuration.
