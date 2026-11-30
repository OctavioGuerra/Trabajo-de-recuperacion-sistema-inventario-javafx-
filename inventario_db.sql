CREATE DATABASE IF NOT EXISTS inventario_db;
USE inventario_db;

CREATE TABLE categoria (
                           id_categoria INT AUTO_INCREMENT PRIMARY KEY,
                           nombre VARCHAR(80) NOT NULL,
                           descripcion VARCHAR(200)
);

CREATE TABLE producto (
                          id_producto INT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          precio DECIMAL(10,2) NOT NULL,
                          stock INT NOT NULL,
                          tipo VARCHAR(20) NOT NULL,
                          id_categoria INT NOT NULL,
                          CONSTRAINT fk_producto_categoria
                              FOREIGN KEY (id_categoria)
                                  REFERENCES categoria(id_categoria)
);


/* INICIO EXTRAS FISICO/DIGITAL (Ejecutar en SQL solo al activar los campos)

ALTER TABLE producto
    ADD COLUMN peso DOUBLE NULL,
    ADD COLUMN ubicacion_pasillo INT NULL,
    ADD COLUMN tamano_mb DOUBLE NULL,
    ADD COLUMN formato_archivo VARCHAR(30) NULL;

 FIN EXTRAS FISICO/DIGITAL */

/* PARA BORRAR LOS CAMPOS EXTRA SI ES NECESARIO PARA EL USO

ALTER TABLE producto
DROP COLUMN peso,
    DROP COLUMN ubicacion_pasillo,
    DROP COLUMN tamano_mb,
    DROP COLUMN formato_archivo;

 */