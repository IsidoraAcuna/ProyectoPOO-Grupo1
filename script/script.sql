CREATE DATABASE centro_eventos_los_aromos;
USE centro_eventos_los_aromos;

CREATE TABLE CLIENTE ( 
     rut                   VARCHAR2 (13)  NOT NULL , 
     nombre_o_razon_social VARCHAR2 (38)  NOT NULL , 
     telefono              VARCHAR2 (9)  NOT NULL,
     CONSTRAINT CLIENTE_PK PRIMARY KEY ( rut )
);
CREATE TABLE EVENTO( 
     id_evento          VARCHAR2 (11)  NOT NULL , 
     fecha              DATE  NOT NULL , 
     cantidad_invitados NUMBER (2)  NOT NULL , 
     horario            VARCHAR2 (8)  NOT NULL , 
     estado             VARCHAR2 (9)  NOT NULL , 
     ceremonia_en_lugar BOOLEAN NOT NULL , 
     pisos_torta        NUMBER (1) , 
     tematica           VARCHAR2 (8) , 
     horas_musica       NUMBER (1) , 
     pasteleria BOOLEAN NOT NULL,
     banda BOOLEAN NOT NULL,
     ministro BOOLEAN NOT NULL,
     equipo_audiovisual VARCHAR2 (8) , 
     coffe_breaks       NUMBER (1) , 
     rut        VARCHAR2 (13)  NOT NULL,
     CONSTRAINT ck_horario CHECK (horario IN ('almuerzo', 'cena')),
     CONSTRAINT ck_estado CHECK (estado IN ('cotizado', 'pagado', 'realizado', 'reservado')) ,
     CONSTRAINT ck_pisos_torta CHECK (pisos_torta BETWEEN 1 AND 5),
     CONSTRAINT ck_tematica CHECK (tematica IN ('clasico', 'sorpresa', 'tematico')),
     CONSTRAINT ck_horas_musica CHECK (horas_musica BETWEEN 1 AND 4) ,
     CONSTRAINT ck_equipo_audiovisual CHECK (equipo_audiovisual IN ('basico', 'completo')),
     CONSTRAINT ck_coffe_breaks CHECK (coffe_breaks BETWEEN 1 AND 4),
     CONSTRAINT EVENTO_PK PRIMARY KEY ( id_evento ),
     CONSTRAINT EVENTO_CLIENTE_FK FOREIGN KEY (rut) REFERENCES CLIENTE (rut)
);