CREATE DATABASE `orms`;
USE `orms`;
CREATE TABLE `owner` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `gender` varchar(7) DEFAULT NULL,
  `email` varchar(45) DEFAULT NULL,
  `password` varchar(45) DEFAULT NULL,
  `mobile` varchar(12) DEFAULT NULL,
  `address` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;


CREATE TABLE `property` (
  `property_id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(45) DEFAULT NULL,
  `type` varchar(10) DEFAULT NULL,
  `location` varchar(45) DEFAULT NULL,
  `rent` decimal(10,2) DEFAULT NULL,
  `advance` decimal(10,2) DEFAULT NULL,
  `size` varchar(45) DEFAULT NULL,
  `eminities` varchar(45) DEFAULT NULL,
  `details` varchar(100) DEFAULT NULL,
  `owner_id` int DEFAULT NULL,
  PRIMARY KEY (`property_id`),
  KEY `OWNER_PROPERTY_FK_idx` (`owner_id`),
  CONSTRAINT `OWNER_PROPERTY_FK` FOREIGN KEY (`owner_id`) REFERENCES `owner` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

