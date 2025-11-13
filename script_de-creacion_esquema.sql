-- =============================================
-- Script de Creación de Esquema
-- Tabla: tipo_identificacion
CREATE TABLE IF NOT EXISTS tipo_identificacion (
    id_tipo_identificacion SERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    sigla VARCHAR(10) NOT NULL,
    activo BOOLEAN DEFAULT true,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_tipo_identificacion_nombre UNIQUE (nombre),
    CONSTRAINT uk_tipo_identificacion_sigla UNIQUE (sigla)
);

-- Tabla: estado_civil
CREATE TABLE IF NOT EXISTS estado_civil (
    id_estado_civil SERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    activo BOOLEAN DEFAULT true,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_estado_civil_nombre UNIQUE (nombre)
);

-- Tabla: parentesco
CREATE TABLE IF NOT EXISTS parentesco (
    id_parentesco SERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    activo BOOLEAN DEFAULT true,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_parentesco_nombre UNIQUE (nombre)
);

-- Tabla: nivel_estudio
CREATE TABLE IF NOT EXISTS nivel_estudio (
    id_nivel_estudio SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    activo BOOLEAN DEFAULT true,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_nivel_estudio_nombre UNIQUE (nombre)
);

-- Tabla Principal: Funcionarios

CREATE TABLE IF NOT EXISTS funcionario (
    id_funcionario SERIAL PRIMARY KEY,
    id_tipo_identificacion INTEGER NOT NULL,
    numero_identificacion VARCHAR(20) NOT NULL,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    id_estado_civil INTEGER NOT NULL,
    sexo CHAR(1) NOT NULL CHECK (sexo IN ('M', 'F')),
    direccion VARCHAR(200),
    telefono VARCHAR(20),
    fecha_nacimiento DATE NOT NULL,
    activo BOOLEAN DEFAULT true,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_modificacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT uk_funcionario_numero_identificacion UNIQUE (numero_identificacion),
    CONSTRAINT fk_funcionario_tipo_identificacion 
        FOREIGN KEY (id_tipo_identificacion) 
        REFERENCES tipo_identificacion(id_tipo_identificacion),
    CONSTRAINT fk_funcionario_estado_civil 
        FOREIGN KEY (id_estado_civil) 
        REFERENCES estado_civil(id_estado_civil)
);

-- Tablas Relacionadas

-- Tabla: grupo_familiar
CREATE TABLE IF NOT EXISTS grupo_familiar (
    id_grupo_familiar SERIAL PRIMARY KEY,
    id_funcionario INTEGER NOT NULL,
    id_parentesco INTEGER NOT NULL,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    fecha_nacimiento DATE,
    telefono VARCHAR(20),
    activo BOOLEAN DEFAULT true,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_grupo_familiar_funcionario 
        FOREIGN KEY (id_funcionario) 
        REFERENCES funcionario(id_funcionario) 
        ON DELETE CASCADE,
    CONSTRAINT fk_grupo_familiar_parentesco 
        FOREIGN KEY (id_parentesco) 
        REFERENCES parentesco(id_parentesco)
);

-- Tabla: formacion_academica
CREATE TABLE IF NOT EXISTS formacion_academica (
    id_formacion_academica SERIAL PRIMARY KEY,
    id_funcionario INTEGER NOT NULL,
    universidad VARCHAR(200) NOT NULL,
    id_nivel_estudio INTEGER NOT NULL,
    titulo VARCHAR(200) NOT NULL,
    anio_graduacion INTEGER,
    activo BOOLEAN DEFAULT true,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_formacion_academica_funcionario 
        FOREIGN KEY (id_funcionario) 
        REFERENCES funcionario(id_funcionario) 
        ON DELETE CASCADE,
    CONSTRAINT fk_formacion_academica_nivel_estudio 
        FOREIGN KEY (id_nivel_estudio) 
        REFERENCES nivel_estudio(id_nivel_estudio)
);

-- =============================================
-- Índices para mejorar el rendimiento
-- =============================================

CREATE INDEX IF NOT EXISTS idx_funcionario_tipo_identificacion 
    ON funcionario(id_tipo_identificacion);
CREATE INDEX IF NOT EXISTS idx_funcionario_estado_civil 
    ON funcionario(id_estado_civil);
CREATE INDEX IF NOT EXISTS idx_funcionario_numero_identificacion 
    ON funcionario(numero_identificacion);
CREATE INDEX IF NOT EXISTS idx_grupo_familiar_funcionario 
    ON grupo_familiar(id_funcionario);
CREATE INDEX IF NOT EXISTS idx_formacion_academica_funcionario 
    ON formacion_academica(id_funcionario);
