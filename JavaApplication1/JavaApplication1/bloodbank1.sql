-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 10, 2025 at 04:56 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bloodbank1`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `first_name` varchar(50) DEFAULT NULL,
  `last_name` varchar(50) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `address` text DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `dob` date DEFAULT NULL,
  `blood_group` varchar(3) DEFAULT NULL,
  `role` varchar(50) DEFAULT NULL,
  `age` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`id`, `username`, `password`, `first_name`, `last_name`, `phone`, `address`, `email`, `dob`, `blood_group`, `role`, `age`) VALUES
(1, 'imran7', '123', 'Imran', 'Ifty', '1234567890', '123 Main St, NY', 'john.doe@example.com', '2000-04-12', 'B-', 'Admin', 25),
(2, 'akash', '1234', 'Akash', 'Khan', '0987654321', '456 Oak St, CA', 'jane.smith@example.com', '1990-09-25', 'A-', 'Admin', 34),
(3, 'admin_mike', 'adminpass789', 'Mike', 'Brown', '5551234567', '789 Pine St, TX', 'mike.brown@example.com', '1988-01-30', 'B+', 'Admin', 37);

-- --------------------------------------------------------

--
-- Table structure for table `blood_collection`
--

CREATE TABLE `blood_collection` (
  `id` int(11) NOT NULL,
  `donor_id` int(11) NOT NULL,
  `blood_group` varchar(5) NOT NULL,
  `quantity_ml` int(11) NOT NULL,
  `collection_date` date NOT NULL DEFAULT curdate()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `blood_collection`
--

INSERT INTO `blood_collection` (`id`, `donor_id`, `blood_group`, `quantity_ml`, `collection_date`) VALUES
(1, 1, 'A+', 550, '2025-06-09'),
(2, 6, 'B-', 100, '2025-06-09'),
(3, 3, 'O+', 1244, '2025-06-09'),
(4, 6, 'B-', 500, '2025-06-09'),
(5, 6, 'B-', 2540, '2025-06-09'),
(6, 3, 'O+', 10, '2025-06-09'),
(7, 8, 'B-', 100, '2025-06-09'),
(8, 4, 'B-', 10, '2025-06-09'),
(9, 4, 'B-', 100, '2025-06-09'),
(10, 7, 'B+', 100, '2025-06-10');

-- --------------------------------------------------------

--
-- Table structure for table `donors`
--

CREATE TABLE `donors` (
  `id` int(11) NOT NULL,
  `name` varchar(100) DEFAULT NULL,
  `age` int(11) DEFAULT NULL,
  `blood_group` varchar(5) DEFAULT NULL,
  `phone` varchar(15) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `address` text DEFAULT NULL,
  `created_at` date DEFAULT curdate()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `donors`
--

INSERT INTO `donors` (`id`, `name`, `age`, `blood_group`, `phone`, `email`, `address`, `created_at`) VALUES
(1, 'John Doe', 25, 'O+', '1234567890', 'john@example.com', '123 Main St, CityA', '2025-06-07'),
(2, 'Jane Smith', 30, 'A+', '0987654321', 'jane@example.com', '456 Elm St, CityB', '2025-06-07'),
(3, 'Mike Johnson', 35, 'B+', '1122334455', 'mike@example.com', '789 Oak St, CityC', '2025-06-07'),
(4, 'Sarah Wilson', 28, 'AB-', '2233445566', 'sarah@example.com', '321 Pine St, CityD', '2025-06-07'),
(5, 'David Brown', 32, 'AB+', '3344556677', 'david@example.com', '654 Maple St, CityE', '2025-06-07'),
(6, 'Emily Davis', 26, 'A-', '4455667788', 'emily@example.com', '987 Cedar St, CityF', '2025-06-07'),
(7, 'Chris Evans', 40, 'B-', '5566778899', 'chris@example.com', '111 Birch St, CityG', '2025-06-07'),
(8, 'Olivia Lee', 22, 'AB+', '6677889900', 'olivia@example.com', '222 Spruce St, CityH', '2025-06-07'),
(9, 'Liam Harris', 29, 'O+', '7788990011', 'liam@example.com', '333 Chestnut St, CityI', '2025-06-07'),
(10, 'David Brown', 32, 'B-', '3344556677', 'david@example.com', '654 Maple St, CityE', '2025-06-07');

-- --------------------------------------------------------

--
-- Table structure for table `donor_status`
--

CREATE TABLE `donor_status` (
  `id` int(11) NOT NULL,
  `blood_group` varchar(10) DEFAULT NULL,
  `willing_status` varchar(10) DEFAULT NULL,
  `total_given` int(11) DEFAULT NULL,
  `last_given` date DEFAULT NULL,
  `notes` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(256) NOT NULL,
  `first_name` varchar(50) NOT NULL,
  `last_name` varchar(50) DEFAULT NULL,
  `phone` varchar(20) NOT NULL,
  `address` varchar(255) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `dob` date NOT NULL,
  `blood_group` varchar(5) NOT NULL,
  `role` varchar(20) NOT NULL,
  `age` int(11) NOT NULL,
  `status` varchar(20) DEFAULT 'pending'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `first_name`, `last_name`, `phone`, `address`, `email`, `dob`, `blood_group`, `role`, `age`, `status`) VALUES
(1, 'john_doe', '123456', 'Imran', 'Ifty', '1234567890', '', '', '2000-04-12', 'A+', 'Admin', 25, 'approved'),
(3, 'michael_brown', '123456', 'Michael', 'Brown', '5551234567', '789 Pine St', 'michael.b@example.com', '1978-07-22', 'O+', 'Donor', 45, 'approved'),
(4, 'alice_jones', '123456', 'Alice', 'Jones', '3216549870', '321 Maple St', 'alice.jones@example.com', '1995-03-10', 'B-', 'Patient', 28, 'approved'),
(6, 'Imran456', 'asd', 'Imran', 'Ifty', '01566669', 'Pobnartek , Savar , Dhaka', 'asd@gmai.com', '2000-06-09', 'B-', 'Patient', 25, 'approved'),
(7, 'im', 'asd', 'asd', 'asd', '01411233', 'asda', 'asxd@gag.com', '2000-06-09', 'B+', 'Donor', 25, 'approved'),
(8, 'arafi', '123', 'Abid Araf', 'Sami', '01212456456', 'Kashimpur, Gazipur', 'arafi@gmail.com', '2005-06-09', 'B-', 'Donor', 20, 'approved'),
(9, 'akash', '123', 'Akash', 'Khan', '011785548484', 'Pobartek, Savar, Dhaka', 'akash@gmail.com', '2000-06-10', 'A+', 'Donor', 25, 'approved');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Indexes for table `blood_collection`
--
ALTER TABLE `blood_collection`
  ADD PRIMARY KEY (`id`),
  ADD KEY `donor_id` (`donor_id`);

--
-- Indexes for table `donors`
--
ALTER TABLE `donors`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `donor_status`
--
ALTER TABLE `donor_status`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `admin`
--
ALTER TABLE `admin`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `blood_collection`
--
ALTER TABLE `blood_collection`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `donors`
--
ALTER TABLE `donors`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `blood_collection`
--
ALTER TABLE `blood_collection`
  ADD CONSTRAINT `blood_collection_ibfk_1` FOREIGN KEY (`donor_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `donor_status`
--
ALTER TABLE `donor_status`
  ADD CONSTRAINT `donor_status_ibfk_1` FOREIGN KEY (`id`) REFERENCES `users` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
