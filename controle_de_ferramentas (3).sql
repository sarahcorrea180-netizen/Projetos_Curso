-- phpMyAdmin SQL Dump
-- version 4.5.4.1
-- http://www.phpmyadmin.net
--
-- Host: localhost
-- Generation Time: 06-Out-2025 às 14:50
-- Versão do servidor: 5.7.11
-- PHP Version: 7.0.3

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `controle_de_ferramentas`
--

-- --------------------------------------------------------

--
-- Estrutura da tabela `colaborador`
--

CREATE TABLE `colaborador` (
  `idColaborador` int(11) NOT NULL,
  `nome` varchar(50) NOT NULL,
  `setor` varchar(30) NOT NULL,
  `Contato` varchar(50) NOT NULL,
  `senha` varchar(8) NOT NULL,
  `podeRequisitar` tinyint(1) DEFAULT '1'
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `colaborador`
--

INSERT INTO `colaborador` (`idColaborador`, `nome`, `setor`, `Contato`, `senha`, `podeRequisitar`) VALUES
(1, 'fabio', 'S-2', '479839283', '', 1),
(2, 'Bruno', 'S-4', '478891923', '', 1),
(3, 'Roberto', 'S-4', '478828383', '', 1),
(4, 'Leticia', 'S-4', '282728182', '', 1),
(5, 'Paullo', 'S-2', 'Brasil (+55) : 47882838', '1234', 1),
(7, 'Carol', 'S-4', '(47) 991405930', '3456', 1);

-- --------------------------------------------------------

--
-- Estrutura da tabela `emprestimo`
--

CREATE TABLE `emprestimo` (
  `id` int(11) NOT NULL,
  `idColaborador` int(11) NOT NULL,
  `idFerramenta` int(11) NOT NULL,
  `data_emprestimo` datetime DEFAULT CURRENT_TIMESTAMP,
  `NomeColaborador` varchar(50) NOT NULL,
  `SetorColaborador` varchar(50) NOT NULL,
  `Qtd` int(200) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `emprestimo`
--

INSERT INTO `emprestimo` (`id`, `idColaborador`, `idFerramenta`, `data_emprestimo`, `NomeColaborador`, `SetorColaborador`, `Qtd`) VALUES
(2, 1, 2, '2025-09-29 11:05:57', '', '', 0),
(6, 1, 2, '2025-10-01 08:40:40', 'Fulano da Silva', 'S-1', 0),
(7, 1, 2, '2025-10-01 08:55:53', 'Fulano da Silva', 'S-1', 0),
(8, 4, 2, '2025-10-01 10:20:52', 'Leticia', 'S-4', 2),
(9, 2, 4, '2025-10-01 10:30:52', 'Bruno', 'S-4', 2),
(10, 7, 1, '2025-10-06 08:45:27', 'Carol', 'S-4', 1),
(11, 3, 5, '2025-10-06 10:21:21', 'Roberto', 'S-4', 1),
(12, 3, 5, '2025-10-06 10:23:25', 'Roberto', 'S-4', 1),
(13, 7, 5, '2025-10-06 11:04:47', 'Carol', 'S-4', 1);

-- --------------------------------------------------------

--
-- Estrutura da tabela `ferramentas`
--

CREATE TABLE `ferramentas` (
  `idferr` int(11) NOT NULL,
  `nome` varchar(50) NOT NULL,
  `locacao` varchar(11) NOT NULL,
  `Qtd` varchar(30) NOT NULL,
  `tipo` varchar(50) NOT NULL,
  `dataAquisicao` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Extraindo dados da tabela `ferramentas`
--

INSERT INTO `ferramentas` (`idferr`, `nome`, `locacao`, `Qtd`, `tipo`, `dataAquisicao`) VALUES
(1, 'Chave Philco', 'setor3', '0', 'Chave', '2025-09-25'),
(2, 'ALICATE DE FIO', 'Setor 3', '15', 'Alicate', '2025-09-08'),
(3, 'Furdeira M', 'S-1', '16', 'Furadeira', '2025-09-09'),
(4, 'Chave Tipo C', 'S-1', '13', 'Conjunto de chaves', '2024-09-09'),
(5, 'Parafusadeira', 'S-3', '36', 'Furadeira', '2025-01-10');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `colaborador`
--
ALTER TABLE `colaborador`
  ADD PRIMARY KEY (`idColaborador`);

--
-- Indexes for table `emprestimo`
--
ALTER TABLE `emprestimo`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idColaborador` (`idColaborador`),
  ADD KEY `idFerramenta` (`idFerramenta`);

--
-- Indexes for table `ferramentas`
--
ALTER TABLE `ferramentas`
  ADD PRIMARY KEY (`idferr`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `colaborador`
--
ALTER TABLE `colaborador`
  MODIFY `idColaborador` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;
--
-- AUTO_INCREMENT for table `emprestimo`
--
ALTER TABLE `emprestimo`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=14;
--
-- AUTO_INCREMENT for table `ferramentas`
--
ALTER TABLE `ferramentas`
  MODIFY `idferr` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;
--
-- Constraints for dumped tables
--

--
-- Limitadores para a tabela `emprestimo`
--
ALTER TABLE `emprestimo`
  ADD CONSTRAINT `emprestimo_ibfk_1` FOREIGN KEY (`idColaborador`) REFERENCES `colaborador` (`idColaborador`),
  ADD CONSTRAINT `emprestimo_ibfk_2` FOREIGN KEY (`idFerramenta`) REFERENCES `ferramentas` (`idferr`);

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
