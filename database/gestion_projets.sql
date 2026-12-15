
/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
DROP TABLE IF EXISTS `employe`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employe` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(255) NOT NULL,
  `prenom` varchar(255) NOT NULL,
  `telephone` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

LOCK TABLES `employe` WRITE;
/*!40000 ALTER TABLE `employe` DISABLE KEYS */;
INSERT INTO `employe` VALUES (1,'ALAMI','Karim','0661000001'),(2,'RAMI','Sara','0661000002'),(3,'BENNANI','Youssef','0661000003'),(4,'TAZI','Nadia','0661000004');
/*!40000 ALTER TABLE `employe` ENABLE KEYS */;
UNLOCK TABLES;
DROP TABLE IF EXISTS `employe_tache`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employe_tache` (
  `date_debut_reelle` date DEFAULT NULL,
  `date_fin_reelle` date DEFAULT NULL,
  `employe_id` int NOT NULL,
  `tache_id` int NOT NULL,
  PRIMARY KEY (`employe_id`,`tache_id`),
  KEY `FK5k09kqkner522y8hlcuecpi0f` (`tache_id`),
  CONSTRAINT `FK5k09kqkner522y8hlcuecpi0f` FOREIGN KEY (`tache_id`) REFERENCES `tache` (`id`),
  CONSTRAINT `FKcroe0srb6fsv2x21txc415xkx` FOREIGN KEY (`employe_id`) REFERENCES `employe` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

LOCK TABLES `employe_tache` WRITE;
/*!40000 ALTER TABLE `employe_tache` DISABLE KEYS */;
INSERT INTO `employe_tache` VALUES ('2012-03-01','2012-03-22',1,1),('2012-12-21','2013-01-06',1,10),('2013-02-12','2013-02-18',1,12),('2012-03-23','2012-04-20',2,2),('2012-06-01','2012-06-28',2,5),('2012-12-06','2012-12-28',2,7),('2013-02-10','2013-02-20',2,12),('2012-04-21','2012-09-05',3,3),('2012-10-01','2012-10-18',3,8),('2012-10-22','2012-12-20',3,9),('2013-01-07','2013-01-25',3,11),('2013-04-12','2013-04-25',3,14),('2012-05-01','2012-09-05',4,3),('2012-09-06','2012-09-30',4,4),('2012-07-02','2012-12-05',4,6),('2013-03-10','2013-03-15',4,13),('2013-04-10','2013-04-25',4,14);
/*!40000 ALTER TABLE `employe_tache` ENABLE KEYS */;
UNLOCK TABLES;
DROP TABLE IF EXISTS `projet`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `projet` (
  `chef_projet_id` int DEFAULT NULL,
  `date_debut` date NOT NULL,
  `date_fin` date DEFAULT NULL,
  `id` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK9i33a7h88adj6v2idj723nbuo` (`chef_projet_id`),
  CONSTRAINT `FK9i33a7h88adj6v2idj723nbuo` FOREIGN KEY (`chef_projet_id`) REFERENCES `employe` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

LOCK TABLES `projet` WRITE;
/*!40000 ALTER TABLE `projet` DISABLE KEYS */;
INSERT INTO `projet` VALUES (1,'2012-03-01','2012-09-30',1,'Site e-commerce'),(2,'2012-06-01','2012-12-31',2,'Application mobile'),(3,'2012-10-01','2013-01-31',3,'Migration ERP'),(1,'2013-01-14','2013-05-31',4,'Gestion de stock');
/*!40000 ALTER TABLE `projet` ENABLE KEYS */;
UNLOCK TABLES;
DROP TABLE IF EXISTS `tache`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tache` (
  `date_debut` date DEFAULT NULL,
  `date_fin` date DEFAULT NULL,
  `id` int NOT NULL AUTO_INCREMENT,
  `prix` double NOT NULL,
  `projet_id` int NOT NULL,
  `nom` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKf97vcdrmyltn9s75dgh2tlw70` (`projet_id`),
  CONSTRAINT `FKf97vcdrmyltn9s75dgh2tlw70` FOREIGN KEY (`projet_id`) REFERENCES `projet` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

LOCK TABLES `tache` WRITE;
/*!40000 ALTER TABLE `tache` DISABLE KEYS */;
INSERT INTO `tache` VALUES ('2012-03-01','2012-03-20',1,800,1,'Analyse'),('2012-03-21','2012-04-15',2,1200,1,'Conception'),('2012-04-16','2012-08-31',3,4500,1,'Développement'),('2012-09-01','2012-09-30',4,900,1,'Tests'),('2012-06-01','2012-06-30',5,700,2,'Maquettes'),('2012-07-01','2012-11-30',6,3800,2,'Développement'),('2012-12-01','2012-12-31',7,600,2,'Déploiement'),('2012-10-01','2012-10-20',8,1500,3,'Audit'),('2012-10-21','2012-12-15',9,2500,3,'Paramétrage'),('2012-12-16','2013-01-05',10,1800,3,'Migration'),('2013-01-07','2013-01-31',11,950,3,'Formation'),('2013-02-01','2013-02-28',12,1000,4,'Analyse'),('2013-03-01','2013-03-31',13,1300,4,'Conception'),('2013-04-01','2013-04-30',14,5000,4,'Développement'),('2013-05-01','2013-05-31',15,900,4,'Recette');
/*!40000 ALTER TABLE `tache` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

