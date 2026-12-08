DROP DATABASE IF EXISTS registrokanto;
CREATE DATABASE registrokanto CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;

USE registrokanto;

CREATE TABLE pokemon (
                         npokedex VARCHAR(5) NOT NULL PRIMARY KEY,
                         nombre_pokemon VARCHAR(40) NOT NULL,
                         tipo_pokemon VARCHAR(30) NOT NULL
);

CREATE TABLE comun (
                       npokedex VARCHAR(5) NOT NULL PRIMARY KEY,
                       hora_actividad VARCHAR(8) NOT NULL CHECK (hora_actividad IN ('DIA','TARDE','NOCHE')),
                       ruta_aparicion INT(4) NOT NULL
);

ALTER TABLE comun ADD CONSTRAINT comun_pokemon_fk
    FOREIGN KEY (npokedex) REFERENCES pokemon(npokedex) ON DELETE CASCADE;

CREATE TABLE raro (
                      npokedex VARCHAR(5) NOT NULL PRIMARY KEY,
                      zonaEspecial VARCHAR(20) NOT NULL CHECK (zonaEspecial IN ('CUEVA','VOLCAN','SAFARI','OCEANO')),
                      amistoso TINYINT(1) NOT NULL
);

ALTER TABLE raro ADD CONSTRAINT raro_pokemon_fk
    FOREIGN KEY (npokedex) REFERENCES pokemon(npokedex) ON DELETE CASCADE;

CREATE TABLE legendario (
                            npokedex VARCHAR(5) NOT NULL PRIMARY KEY,
                            nivel_Legendario VARCHAR(20) NOT NULL CHECK (nivel_Legendario IN ('LEGENDARIO','SINGULAR')),
                            origen_legendario VARCHAR(20) NOT NULL CHECK (origen_legendario IN ('NATURAL','ARTIFICIAL'))
);

ALTER TABLE legendario ADD CONSTRAINT legendario_pokemon_fk
    FOREIGN KEY (npokedex) REFERENCES pokemon(npokedex) ON DELETE CASCADE;

CREATE TABLE entrenador (
                            id_entrenador INT(4) NOT NULL AUTO_INCREMENT PRIMARY KEY,
                            nombre_entrenador VARCHAR(50) NOT NULL,
                            cant_pokeballs INT(6) NOT NULL,
                            cant_superballs INT(6) NOT NULL,
                            saldo_entrenador INT(10) NOT NULL,
                            cant_atrapados INT(4) NOT NULL
);

CREATE TABLE ball (
                      id_ball INT(3) NOT NULL PRIMARY KEY,
                      nombre_ball VARCHAR(30) NOT NULL,
                      precio_ball INT(6) NOT NULL,
                      probabilidad_captura INT(4) NOT NULL
);

CREATE TABLE equipo (
                        id_entrenador INT(4) NOT NULL,
                        npokedex VARCHAR(5) NOT NULL,
                        estado_pokemon VARCHAR(25) CHECK (estado_pokemon IN ('AVISTADO','CAPTURADO','REGISTRADO')),
                        CONSTRAINT equipo_pk PRIMARY KEY (id_entrenador, npokedex)
);

ALTER TABLE equipo ADD CONSTRAINT equipo_entrenador_fk
    FOREIGN KEY (id_entrenador) REFERENCES entrenador(id_entrenador) ON DELETE CASCADE;

ALTER TABLE equipo ADD CONSTRAINT equipo_pokemon_fk
    FOREIGN KEY (npokedex) REFERENCES pokemon(npokedex);

CREATE TABLE errante (
                         id_entrenador INT(4) NOT NULL PRIMARY KEY,
                         nro_medallas INT(2) NOT NULL,
                         botas_activas TINYINT(1) NOT NULL
);

ALTER TABLE errante ADD CONSTRAINT errante_entrenador_fk
    FOREIGN KEY (id_entrenador) REFERENCES entrenador(id_entrenador) ON DELETE CASCADE;

CREATE TABLE gimnasio (
                          id_entrenador INT(4) NOT NULL PRIMARY KEY,
                          pueblo_gimnasio VARCHAR(30) NOT NULL,
                          tipo_gimnasio VARCHAR(25) NOT NULL
);

ALTER TABLE gimnasio ADD CONSTRAINT gimnasio_entrenador_fk
    FOREIGN KEY (id_entrenador) REFERENCES entrenador(id_entrenador) ON DELETE CASCADE;

CREATE TABLE liga (
                      id_entrenador INT(4) NOT NULL PRIMARY KEY,
                      puesto_liga INT(2) NOT NULL,
                      campeon_liga TINYINT(1) NOT NULL
);

ALTER TABLE liga ADD CONSTRAINT liga_entrenador_fk
    FOREIGN KEY (id_entrenador) REFERENCES entrenador(id_entrenador) ON DELETE CASCADE;


-- INSERCION TIPOS DE BALLS
INSERT INTO ball (id_ball, nombre_ball, precio_ball, probabilidad_captura) VALUES
                                                                               (1, 'PokeBall', 500, 15),
                                                                               (2, 'SuperBall', 1000, 40);

-- INSERCION DE POKEMON
INSERT INTO pokemon (npokedex, nombre_pokemon, tipo_pokemon) VALUES
                                                                 ('001','Bulbasaur','Planta'),
                                                                 ('002','Ivysaur','Planta'),
                                                                 ('003','Venusaur','Planta'),
                                                                 ('004','Charmander','Fuego'),
                                                                 ('005','Charmeleon','Fuego'),
                                                                 ('006','Charizard','Fuego'),
                                                                 ('007','Squirtle','Agua'),
                                                                 ('008','Wartortle','Agua'),
                                                                 ('009','Blastoise','Agua'),
                                                                 ('010','Caterpie','Bicho'),
                                                                 ('011','Metapod','Bicho'),
                                                                 ('012','Butterfree','Bicho'),
                                                                 ('013','Weedle','Bicho'),
                                                                 ('014','Kakuna','Bicho'),
                                                                 ('015','Beedrill','Bicho'),
                                                                 ('016','Pidgey','Normal'),
                                                                 ('017','Pidgeotto','Normal'),
                                                                 ('018','Pidgeot','Normal'),
                                                                 ('019','Rattata','Normal'),
                                                                 ('020','Raticate','Normal'),
                                                                 ('021','Spearow','Normal'),
                                                                 ('022','Fearow','Normal'),
                                                                 ('023','Ekans','Veneno'),
                                                                 ('024','Arbok','Veneno'),
                                                                 ('025','Pikachu','Eléctrico'),
                                                                 ('026','Raichu','Eléctrico'),
                                                                 ('027','Sandshrew','Tierra'),
                                                                 ('028','Sandslash','Tierra'),
                                                                 ('029','Nidoran-F','Veneno'),
                                                                 ('030','Nidorina','Veneno'),
                                                                 ('031','Nidoqueen','Veneno'),
                                                                 ('032','Nidoran-M','Veneno'),
                                                                 ('033','Nidorino','Veneno'),
                                                                 ('034','Nidoking','Veneno'),
                                                                 ('035','Clefairy','Normal'),
                                                                 ('036','Clefable','Normal'),
                                                                 ('037','Vulpix','Fuego'),
                                                                 ('038','Ninetales','Fuego'),
                                                                 ('039','Jigglypuff','Normal'),
                                                                 ('040','Wigglytuff','Normal'),
                                                                 ('041','Zubat','Veneno'),
                                                                 ('042','Golbat','Veneno'),
                                                                 ('043','Oddish','Planta'),
                                                                 ('044','Gloom','Planta'),
                                                                 ('045','Vileplume','Planta'),
                                                                 ('046','Paras','Bicho'),
                                                                 ('047','Parasect','Bicho'),
                                                                 ('048','Venonat','Bicho'),
                                                                 ('049','Venomoth','Bicho'),
                                                                 ('050','Diglett','Tierra'),
                                                                 ('051','Dugtrio','Tierra'),
                                                                 ('052','Meowth','Normal'),
                                                                 ('053','Persian','Normal'),
                                                                 ('054','Psyduck','Agua'),
                                                                 ('055','Golduck','Agua'),
                                                                 ('056','Mankey','Lucha'),
                                                                 ('057','Primeape','Lucha'),
                                                                 ('058','Growlithe','Fuego'),
                                                                 ('059','Arcanine','Fuego'),
                                                                 ('060','Poliwag','Agua'),
                                                                 ('061','Poliwhirl','Agua'),
                                                                 ('062','Poliwrath','Agua'),
                                                                 ('063','Abra','Psíquico'),
                                                                 ('064','Kadabra','Psíquico'),
                                                                 ('065','Alakazam','Psíquico'),
                                                                 ('066','Machop','Lucha'),
                                                                 ('067','Machoke','Lucha'),
                                                                 ('068','Machamp','Lucha'),
                                                                 ('069','Bellsprout','Planta'),
                                                                 ('070','Weepinbell','Planta'),
                                                                 ('071','Victreebel','Planta'),
                                                                 ('072','Tentacool','Agua'),
                                                                 ('073','Tentacruel','Agua'),
                                                                 ('074','Geodude','Roca'),
                                                                 ('075','Graveler','Roca'),
                                                                 ('076','Golem','Roca'),
                                                                 ('077','Ponyta','Fuego'),
                                                                 ('078','Rapidash','Fuego'),
                                                                 ('079','Slowpoke','Agua'),
                                                                 ('080','Slowbro','Agua'),
                                                                 ('081','Magnemite','Eléctrico'),
                                                                 ('082','Magneton','Eléctrico'),
                                                                 ('083','Farfetch''d','Normal'),
                                                                 ('084','Doduo','Normal'),
                                                                 ('085','Dodrio','Normal'),
                                                                 ('086','Seel','Agua'),
                                                                 ('087','Dewgong','Agua'),
                                                                 ('088','Grimer','Veneno'),
                                                                 ('089','Muk','Veneno'),
                                                                 ('090','Shellder','Agua'),
                                                                 ('091','Cloyster','Agua'),
                                                                 ('092','Gastly','Fantasma'),
                                                                 ('093','Haunter','Fantasma'),
                                                                 ('094','Gengar','Fantasma'),
                                                                 ('095','Onix','Roca'),
                                                                 ('096','Drowzee','Psíquico'),
                                                                 ('097','Hypno','Psíquico'),
                                                                 ('098','Krabby','Agua'),
                                                                 ('099','Kingler','Agua'),
                                                                 ('100','Voltorb','Eléctrico'),
                                                                 ('101','Electrode','Eléctrico'),
                                                                 ('102','Exeggcute','Planta'),
                                                                 ('103','Exeggutor','Planta'),
                                                                 ('104','Cubone','Tierra'),
                                                                 ('105','Marowak','Tierra'),
                                                                 ('106','Hitmonlee','Lucha'),
                                                                 ('107','Hitmonchan','Lucha'),
                                                                 ('108','Lickitung','Normal'),
                                                                 ('109','Koffing','Veneno'),
                                                                 ('110','Weezing','Veneno'),
                                                                 ('111','Rhyhorn','Tierra'),
                                                                 ('112','Rhydon','Tierra'),
                                                                 ('113','Chansey','Normal'),
                                                                 ('114','Tangela','Planta'),
                                                                 ('115','Kangaskhan','Normal'),
                                                                 ('116','Horsea','Agua'),
                                                                 ('117','Seadra','Agua'),
                                                                 ('118','Goldeen','Agua'),
                                                                 ('119','Seaking','Agua'),
                                                                 ('120','Staryu','Agua'),
                                                                 ('121','Starmie','Agua'),
                                                                 ('122','Mr. Mime','Psíquico'),
                                                                 ('123','Scyther','Bicho'),
                                                                 ('124','Jynx','Hielo'),
                                                                 ('125','Electabuzz','Eléctrico'),
                                                                 ('126','Magmar','Fuego'),
                                                                 ('127','Pinsir','Bicho'),
                                                                 ('128','Tauros','Normal'),
                                                                 ('129','Magikarp','Agua'),
                                                                 ('130','Gyarados','Agua'),
                                                                 ('131','Lapras','Agua'),
                                                                 ('132','Ditto','Normal'),
                                                                 ('133','Eevee','Normal'),
                                                                 ('134','Vaporeon','Agua'),
                                                                 ('135','Jolteon','Eléctrico'),
                                                                 ('136','Flareon','Fuego'),
                                                                 ('137','Porygon','Normal'),
                                                                 ('138','Omanyte','Roca'),
                                                                 ('139','Omastar','Roca'),
                                                                 ('140','Kabuto','Roca'),
                                                                 ('141','Kabutops','Roca'),
                                                                 ('142','Aerodactyl','Roca'),
                                                                 ('143','Snorlax','Normal'),
                                                                 ('144','Articuno','Hielo'),
                                                                 ('145','Zapdos','Eléctrico'),
                                                                 ('146','Moltres','Fuego'),
                                                                 ('147','Dratini','Dragón'),
                                                                 ('148','Dragonair','Dragón'),
                                                                 ('149','Dragonite','Dragón'),
                                                                 ('150','Mewtwo','Psíquico'),
                                                                 ('151','Mew','Psíquico');

-- TABLA COMUN
INSERT INTO comun (npokedex, hora_actividad, ruta_aparicion) VALUES
                                                                 ('010','DIA',2),
                                                                 ('011','DIA',2),
                                                                 ('012','DIA',2),
                                                                 ('013','DIA',25),
                                                                 ('014','DIA',25),
                                                                 ('015','DIA',25),
                                                                 ('016','DIA',1),
                                                                 ('017','DIA',14),
                                                                 ('018','DIA',14),
                                                                 ('019','NOCHE',1),
                                                                 ('020','NOCHE',16),
                                                                 ('021','DIA',3),
                                                                 ('022','DIA',17),
                                                                 ('023','NOCHE',4),
                                                                 ('024','NOCHE',23),
                                                                 ('025','DIA',2),
                                                                 ('026','DIA',10),
                                                                 ('027','DIA',4),
                                                                 ('028','DIA',23),
                                                                 ('029','DIA',3),
                                                                 ('030','DIA',3),
                                                                 ('031','DIA',3),
                                                                 ('032','DIA',22),
                                                                 ('033','DIA',22),
                                                                 ('034','DIA',22),
                                                                 ('037','TARDE',7),
                                                                 ('038','TARDE',7),
                                                                 ('039','DIA',3),
                                                                 ('040','DIA',3),
                                                                 ('041','NOCHE',4),
                                                                 ('042','NOCHE',4),
                                                                 ('043','NOCHE',5),
                                                                 ('044','NOCHE',5),
                                                                 ('045','NOCHE',5),
                                                                 ('046','NOCHE',3),
                                                                 ('047','NOCHE',3),
                                                                 ('048','NOCHE',12),
                                                                 ('049','NOCHE',12),
                                                                 ('050','DIA',11),
                                                                 ('051','DIA',11),
                                                                 ('052','NOCHE',5),
                                                                 ('053','NOCHE',5),
                                                                 ('054','DIA',6),
                                                                 ('055','DIA',6),
                                                                 ('056','DIA',22),
                                                                 ('057','DIA',22),
                                                                 ('058','TARDE',7),
                                                                 ('059','TARDE',7),
                                                                 ('060','DIA',24),
                                                                 ('061','DIA',24),
                                                                 ('062','DIA',24),
                                                                 ('063','TARDE',8),
                                                                 ('064','TARDE',8),
                                                                 ('065','TARDE',8),
                                                                 ('066','DIA',10),
                                                                 ('067','DIA',10),
                                                                 ('068','DIA',10),
                                                                 ('069','DIA',12),
                                                                 ('070','DIA',12),
                                                                 ('071','DIA',12),
                                                                 ('072','DIA',19),
                                                                 ('073','DIA',19),
                                                                 ('074','DIA',10),
                                                                 ('075','DIA',10),
                                                                 ('076','DIA',10),
                                                                 ('077','DIA',17),
                                                                 ('078','DIA',17),
                                                                 ('081','DIA',10),
                                                                 ('082','DIA',10),
                                                                 ('084','DIA',16),
                                                                 ('085','DIA',16),
                                                                 ('088','NOCHE',21),
                                                                 ('089','NOCHE',21),
                                                                 ('090','DIA',19),
                                                                 ('091','DIA',19),
                                                                 ('092','NOCHE',8),
                                                                 ('093','NOCHE',8),
                                                                 ('094','NOCHE',8),
                                                                 ('096','DIA',11),
                                                                 ('097','DIA',11),
                                                                 ('098','DIA',12),
                                                                 ('099','DIA',12),
                                                                 ('100','DIA',10),
                                                                 ('101','DIA',10),
                                                                 ('109','NOCHE',21),
                                                                 ('110','NOCHE',21),
                                                                 ('114','DIA',21),
                                                                 ('116','DIA',20),
                                                                 ('117','DIA',20),
                                                                 ('118','DIA',6),
                                                                 ('119','DIA',6),
                                                                 ('120','TARDE',19),
                                                                 ('121','TARDE',19),
                                                                 ('129','DIA',6);

-- TABLA RARO
INSERT INTO raro (npokedex, zonaEspecial,amistoso) VALUES
                                                       ('001','SAFARI',1),
                                                       ('002','SAFARI',1),
                                                       ('003','SAFARI',1),
                                                       ('004','VOLCAN',1),
                                                       ('005','VOLCAN',1),
                                                       ('006','VOLCAN',1),
                                                       ('007','OCEANO',1),
                                                       ('008','OCEANO',1),
                                                       ('009','OCEANO',1),
                                                       ('035','CUEVA',1),
                                                       ('036','CUEVA',1),
                                                       ('079','OCEANO',1),
                                                       ('080','OCEANO',1),
                                                       ('083','SAFARI',1),
                                                       ('086','OCEANO',1),
                                                       ('087','OCEANO',1),
                                                       ('095','CUEVA',0),
                                                       ('102','SAFARI',1),
                                                       ('103','SAFARI',1),
                                                       ('104','CUEVA',1),
                                                       ('105','CUEVA',1),
                                                       ('106','CUEVA',0),
                                                       ('107','CUEVA',0),
                                                       ('108','SAFARI',1),
                                                       ('111','SAFARI',0),
                                                       ('112','SAFARI',0),
                                                       ('113','SAFARI',1),
                                                       ('115','SAFARI',0),
                                                       ('122','SAFARI',1),
                                                       ('123','SAFARI',0),
                                                       ('124','OCEANO',0),
                                                       ('125','CUEVA',0),
                                                       ('126','VOLCAN',0),
                                                       ('127','SAFARI',0),
                                                       ('128','SAFARI',0),
                                                       ('130','OCEANO',0),
                                                       ('131','OCEANO',1),
                                                       ('132','VOLCAN',1),
                                                       ('133','SAFARI',1),
                                                       ('134','OCEANO',1),
                                                       ('135','CUEVA',1),
                                                       ('136','VOLCAN',1),
                                                       ('137','CUEVA',0),
                                                       ('138','CUEVA',1),
                                                       ('139','CUEVA',0),
                                                       ('140','CUEVA',1),
                                                       ('141','CUEVA',0),
                                                       ('142','CUEVA',0),
                                                       ('143','CUEVA',1),
                                                       ('147','SAFARI',1),
                                                       ('148','SAFARI',1),
                                                       ('149','SAFARI',1);

-- TABLA LEGENDARIO
INSERT INTO legendario (npokedex, nivel_legendario, origen_legendario) VALUES
                                                                           ('144','LEGENDARIO','NATURAL'),
                                                                           ('145','LEGENDARIO','NATURAL'),
                                                                           ('146','LEGENDARIO','NATURAL'),
                                                                           ('150','LEGENDARIO','ARTIFICIAL'),
                                                                           ('151','SINGULAR','NATURAL');

-- INSERCION ENTRENADOR PRUEBA
INSERT INTO entrenador (nombre_entrenador, cant_pokeballs, cant_superballs, saldo_entrenador, cant_atrapados)
VALUES ( 'Juan', 10, 10, 10000, 2);
INSERT INTO errante (id_entrenador, nro_medallas, botas_activas)
VALUES (1, 4, 1);

-- INSERCION EQUIPO DE ENTRENADOR DE PRUEBA
INSERT INTO equipo (id_entrenador, npokedex, estado_pokemon) VALUES
                                                                 (1, '001', 'AVISTADO'),
                                                                 (1, '002', 'CAPTURADO'),
                                                                 (1, '003', 'REGISTRADO');
