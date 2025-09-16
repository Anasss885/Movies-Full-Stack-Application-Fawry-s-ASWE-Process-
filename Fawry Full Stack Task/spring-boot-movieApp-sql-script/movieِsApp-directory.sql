CREATE DATABASE IF NOT EXISTS `movie_app`;
USE `movie_app`;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;

CREATE TABLE `users` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(50) NOT NULL,
  `password` VARCHAR(100) NOT NULL,
  `role` ENUM('ADMIN','USER') NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;

--
-- Data for table `users`
--

INSERT INTO `users` VALUES
  (1, 'admin', 'admin123', 'ADMIN'),
  (2, 'john_doe', 'user123', 'USER');



--
-- Table structure for table `movies`
--

DROP TABLE IF EXISTS `movies`;

CREATE TABLE `movies` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `imdb_id` VARCHAR(20) NOT NULL,
  `title` VARCHAR(200) NOT NULL,
  `year` VARCHAR(10) DEFAULT NULL,
  `poster` VARCHAR(500) DEFAULT NULL,
  `plot` TEXT DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;

--
-- Data for table `movies`
--

INSERT INTO `movies` VALUES
  (1, 'tt0111161', 'The Shawshank Redemption', '1994', 'https://poster.url/shawshank.jpg', 'Two imprisoned men bond over a number of years.'),
  (2, 'tt0068646', 'The Godfather', '1972', 'https://poster.url/godfather.jpg', 'The aging patriarch of an organized crime dynasty transfers control to his son.');
