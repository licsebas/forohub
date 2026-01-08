CREATE TABLE usuarios (
                          id BIGINT NOT NULL AUTO_INCREMENT,
                          nombre VARCHAR(100) NOT NULL,
                          correo_electronico VARCHAR(150) NOT NULL UNIQUE,
                          contrasena VARCHAR(255) NOT NULL,
                          perfiles TEXT,

                          PRIMARY KEY (id)
);

CREATE TABLE topicos (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         titulo VARCHAR(255) NOT NULL,
                         mensaje TEXT NOT NULL,
                         fecha_creacion DATETIME NOT NULL,
                         status VARCHAR(50) NOT NULL,
                         autor_id BIGINT NOT NULL,
                         curso VARCHAR(100) NOT NULL,
                         respuestas TEXT,

                         PRIMARY KEY (id),
                         CONSTRAINT fk_topico_autor
                             FOREIGN KEY (autor_id)
                                 REFERENCES usuarios(id)
);