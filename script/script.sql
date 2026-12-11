CREATE DATABASE centro_eventos_los_aromos;
USE centro_eventos_los_aromos;

CREATE TABLE CLIENTE ( 
    rut                   VARCHAR(13) NOT NULL, 
    nombre_o_razon_social VARCHAR(38) NOT NULL, 
    telefono              VARCHAR(9)  NOT NULL,
    CONSTRAINT CLIENTE_PK PRIMARY KEY (rut)
);

CREATE TABLE EVENTO (
    id                 INT         NOT NULL AUTO_INCREMENT,
    tipo_evento        INT NOT NULL,
    codigo             VARCHAR(11) NOT NULL,
    fecha              DATE        NOT NULL, 
    cantidad_invitados INT         NOT NULL CHECK (cantidad_invitados BETWEEN 10 AND 30), 
    horario            VARCHAR(8)  NOT NULL CHECK (horario IN ('almuerzo', 'cena')), 
    estado             VARCHAR(9)  NOT NULL CHECK (estado IN ('cotizado', 'pagado', 'realizado', 'reservado')), 
    ceremonia_en_lugar BOOLEAN     NOT NULL, 
    pisos_torta        INT CHECK (pisos_torta BETWEEN 1 AND 5), 
    tematica           VARCHAR(8) CHECK (tematica IN ('clasico', 'sorpresa', 'tematico')), 
    horas_musica       INT CHECK (horas_musica BETWEEN 1 AND 4), 
    pasteleria         BOOLEAN     NOT NULL,
    banda              BOOLEAN     NOT NULL,
    ministro           BOOLEAN     NOT NULL,
    equipo_audiovisual VARCHAR(10) CHECK (equipo_audiovisual IN ('basico', 'completo')), 
    coffe_breaks       INT CHECK (coffe_breaks BETWEEN 1 AND 4), 
    rut                VARCHAR(13) NOT NULL,
    CONSTRAINT EVENTO_PK         PRIMARY KEY (id),
    CONSTRAINT EVENTO_CLIENTE_FK FOREIGN KEY (rut) REFERENCES CLIENTE (rut)
);
INSERT INTO CLIENTE (rut,nombre_o_razon_social,telefono) VALUES ("18.536.231-6","Miguel Gonzales","987639127");
INSERT INTO CLIENTE (rut,nombre_o_razon_social,telefono) VALUES ("18.759.098-4","Anabel Romero","912430281");