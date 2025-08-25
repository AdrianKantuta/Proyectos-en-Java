-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Schema democesi
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema democesi
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `democesi` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci ;
USE `democesi` ;

-- -----------------------------------------------------
-- Table `democesi`.`categorias`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `democesi`.`categorias` (
  `id_categoria` INT NOT NULL AUTO_INCREMENT,
  `descripcion_categoria` VARCHAR(40) NULL DEFAULT NULL,
  PRIMARY KEY (`id_categoria`))
ENGINE = InnoDB
AUTO_INCREMENT = 8
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `democesi`.`jornadas`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `democesi`.`jornadas` (
  `id_jornada` INT NOT NULL AUTO_INCREMENT,
  `objetivo_jornada` TEXT NULL DEFAULT NULL,
  `titulo_jornada` TEXT NULL DEFAULT NULL,
  PRIMARY KEY (`id_jornada`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `democesi`.`materiales`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `democesi`.`materiales` (
  `id_material` INT NOT NULL AUTO_INCREMENT,
  `descripcion_material` VARCHAR(40) NULL DEFAULT NULL,
  `fuente_material` VARCHAR(40) NULL DEFAULT NULL,
  `enlace_material` VARCHAR(40) NULL DEFAULT NULL,
  `procedencia_material` VARCHAR(40) NULL DEFAULT NULL,
  `prioritario_material` TINYINT NULL DEFAULT NULL,
  `categoria_material` INT NULL DEFAULT NULL,
  PRIMARY KEY (`id_material`),
  INDEX `fk_materiales_categorias` (`categoria_material` ASC) VISIBLE,
  CONSTRAINT `fk_materiales_categorias`
    FOREIGN KEY (`categoria_material`)
    REFERENCES `democesi`.`categorias` (`id_categoria`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `democesi`.`jornadas_materiales`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `democesi`.`jornadas_materiales` (
  `id_jornadaMaterial` INT NOT NULL AUTO_INCREMENT,
  `id_jornada` INT NULL DEFAULT NULL,
  `id_material` INT NULL DEFAULT NULL,
  PRIMARY KEY (`id_jornadaMaterial`),
  INDEX `fk_jornadaMateriales_jornadas` (`id_jornada` ASC) VISIBLE,
  INDEX `fk_jornadaMateriales_materiales` (`id_material` ASC) VISIBLE,
  CONSTRAINT `fk_jornadaMateriales_jornadas`
    FOREIGN KEY (`id_jornada`)
    REFERENCES `democesi`.`jornadas` (`id_jornada`),
  CONSTRAINT `fk_jornadaMateriales_materiales`
    FOREIGN KEY (`id_material`)
    REFERENCES `democesi`.`materiales` (`id_material`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `democesi`.`propuestas`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `democesi`.`propuestas` (
  `id_propuesta` INT NOT NULL AUTO_INCREMENT,
  `origen_propuesta` VARCHAR(40) NULL DEFAULT NULL,
  `estado_propuesta` VARCHAR(40) NULL DEFAULT NULL,
  `autor_propuesta` VARCHAR(40) NULL DEFAULT NULL,
  `fecha_propuesta` DATE NULL DEFAULT NULL,
  `descripcion_propuesta` VARCHAR(40) NULL DEFAULT NULL,
  `motivacion_propuesta` VARCHAR(40) NULL DEFAULT NULL,
  `motivo_propuesta` VARCHAR(40) NULL DEFAULT NULL,
  `id_categoria_propuesta` INT NOT NULL,
  `titulo_propuesta` VARCHAR(50) NULL DEFAULT NULL,
  PRIMARY KEY (`id_propuesta`),
  UNIQUE INDEX `titulo_propuesta` (`titulo_propuesta` ASC) VISIBLE,
  INDEX `fk_propuesta_categorias` (`id_categoria_propuesta` ASC) VISIBLE,
  CONSTRAINT `fk_propuesta_categorias`
    FOREIGN KEY (`id_categoria_propuesta`)
    REFERENCES `democesi`.`categorias` (`id_categoria`))
ENGINE = InnoDB
AUTO_INCREMENT = 10
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `democesi`.`materiales_propuestas`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `democesi`.`materiales_propuestas` (
  `id_materialPropuesta` INT NOT NULL AUTO_INCREMENT,
  `id_material` INT NULL DEFAULT NULL,
  `id_propuesta` INT NULL DEFAULT NULL,
  PRIMARY KEY (`id_materialPropuesta`),
  INDEX `fk_materialesPropuestas_materiales` (`id_material` ASC) VISIBLE,
  INDEX `fk_materialesPropuestas_propuestas` (`id_propuesta` ASC) VISIBLE,
  CONSTRAINT `fk_materialesPropuestas_materiales`
    FOREIGN KEY (`id_material`)
    REFERENCES `democesi`.`materiales` (`id_material`),
  CONSTRAINT `fk_materialesPropuestas_propuestas`
    FOREIGN KEY (`id_propuesta`)
    REFERENCES `democesi`.`propuestas` (`id_propuesta`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
