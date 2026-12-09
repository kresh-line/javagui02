-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Εξυπηρετητής: 127.0.0.1
-- Χρόνος δημιουργίας: 09 Δεκ 2026 στις 14:32:05
-- Έκδοση διακομιστή: 10.4.32-MariaDB
-- Έκδοση PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Βάση δεδομένων: `company`
--

-- --------------------------------------------------------

--
-- Δομή πίνακα για τον πίνακα `ergazomenos`
--

CREATE TABLE `ergazomenos` (
  `kodikos_e` int(2) NOT NULL,
  `eponimo` varchar(40) NOT NULL,
  `onoma` varchar(30) NOT NULL,
  `etosg` year(4) NOT NULL,
  `kodikos_t` int(1) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Άδειασμα δεδομένων του πίνακα `ergazomenos`
--

INSERT INTO `ergazomenos` (`kodikos_e`, `eponimo`, `onoma`, `etosg`, `kodikos_t`) VALUES
(1, 'ΠΑΠΑΔΑΚΗΣ', 'ΝΙΚΟΛΑΟΣ', '1990', 1),
(2, 'ΒΛΑΧΑΚΗΣ', 'ΓΕΩΡΓΙΟΣ', '1986', 1),
(3, 'ΓΙΑΛΥΤΗΣ', 'ΧΡΗΣΤΟΣ', '1983', 2),
(4, 'ΔΙΑΛΥΝΑ', 'ΝΙΚΗ', '1970', 3),
(5, 'ΠΑΠΠΑΣ', 'ΔΗΜΗΤΡΙΟΣ', '1975', 3),
(6, 'ΚΑΣΑΠΑΚΗΣ', 'ΘΩΜΑΣ', '1987', 2),
(7, 'ΚΑΣΣΩΤΑΚΗ', 'ΕΛΕΝΗ', '1992', 2);

-- --------------------------------------------------------

--
-- Δομή πίνακα για τον πίνακα `tmima`
--

CREATE TABLE `tmima` (
  `kodikos_t` int(1) NOT NULL,
  `onoma_t` varchar(20) NOT NULL,
  `ceo_t` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Άδειασμα δεδομένων του πίνακα `tmima`
--

INSERT INTO `tmima` (`kodikos_t`, `onoma_t`, `ceo_t`) VALUES
(1, 'ΛΟΓΙΣΤΗΡΙΟ', 1),
(2, 'ΠΩΛΗΣΕΙΣ', 1),
(3, 'ΔΙΕΥΘΥΝΣΗ', 1);

--
-- Ευρετήρια για άχρηστους πίνακες
--

--
-- Ευρετήρια για πίνακα `ergazomenos`
--
ALTER TABLE `ergazomenos`
  ADD PRIMARY KEY (`kodikos_e`),
  ADD KEY `kodikos_t` (`kodikos_t`);

--
-- Ευρετήρια για πίνακα `tmima`
--
ALTER TABLE `tmima`
  ADD PRIMARY KEY (`kodikos_t`),
  ADD KEY `ceo_t` (`ceo_t`);

--
-- Περιορισμοί για άχρηστους πίνακες
--

--
-- Περιορισμοί για πίνακα `ergazomenos`
--
ALTER TABLE `ergazomenos`
  ADD CONSTRAINT `ergazomenos_ibfk_1` FOREIGN KEY (`kodikos_t`) REFERENCES `tmima` (`kodikos_t`);

--
-- Περιορισμοί για πίνακα `tmima`
--
ALTER TABLE `tmima`
  ADD CONSTRAINT `tmima_ibfk_1` FOREIGN KEY (`ceo_t`) REFERENCES `ergazomenos` (`kodikos_e`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
