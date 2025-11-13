-- =============================================
-- Script de Poblado de Datos Iniciales
-- Base de datos: postgres
-- =============================================

SET search_path = public;

-- =============================================
-- Datos: Tipos de Identificación
-- =============================================

INSERT INTO tipo_identificacion (nombre, sigla) VALUES
('Cédula de Ciudadanía', 'CC'),
('Cédula de Extranjería', 'CE'),
('Tarjeta de Identidad', 'TI'),
('Pasaporte', 'PA'),
('Permiso Especial de Permanencia', 'PEP')
ON CONFLICT (nombre) DO NOTHING;

-- =============================================
-- Datos: Estados Civiles
-- =============================================

INSERT INTO estado_civil (nombre) VALUES
('Soltero(a)'),
('Casado(a)'),
('Unión Libre'),
('Divorciado(a)'),
('Viudo(a)')
ON CONFLICT (nombre) DO NOTHING;

-- =============================================
-- Datos: Tipos de Parentesco
-- =============================================

INSERT INTO parentesco (nombre) VALUES
('Cónyuge'),
('Hijo(a)'),
('Padre'),
('Madre'),
('Hermano(a)'),
('Abuelo(a)'),
('Otro familiar')
ON CONFLICT (nombre) DO NOTHING;

-- =============================================
-- Datos: Niveles de Estudio
-- =============================================

INSERT INTO nivel_estudio (nombre) VALUES
('Bachillerato'),
('Técnico'),
('Tecnólogo'),
('Pregrado/Profesional'),
('Especialización'),
('Maestría'),
('Doctorado')
ON CONFLICT (nombre) DO NOTHING;

-- =============================================
-- Datos de Prueba: Funcionarios
-- =============================================

INSERT INTO funcionario (id_tipo_identificacion, numero_identificacion, nombres, 
    apellidos, id_estado_civil, sexo, direccion, telefono, fecha_nacimiento) VALUES
(1, '1234567890', 'Juan Carlos', 'Pérez García', 2, 'M', 
    'Calle 50 #45-30', '3001234567', '1985-03-15'),
(1, '9876543210', 'María Fernanda', 'González López', 1, 'F', 
    'Carrera 70 #80-25', '3109876543', '1990-07-22'),
(1, '5555555555', 'Pedro Antonio', 'Martínez Ruiz', 3, 'M', 
    'Avenida 68 #100-15', '3155555555', '1982-11-08'),
(2, '1111111111', 'Ana María', 'Rodríguez Silva', 2, 'F', 
    'Transversal 45 #23-67', '3201111111', '1988-05-30'),
(1, '2222222222', 'Carlos Eduardo', 'Ramírez Torres', 4, 'M', 
    'Diagonal 32 #12-89', '3162222222', '1975-09-12');

-- Datos de Prueba: Grupo Familiar


INSERT INTO grupo_familiar (id_funcionario, id_parentesco, nombres, apellidos, fecha_nacimiento) VALUES
-- Familia de Juan Carlos Pérez
(1, 1, 'Laura Patricia', 'Gómez Vargas', '1987-06-20'),
(1, 2, 'Andrés Felipe', 'Pérez Gómez', '2010-04-15'),
(1, 2, 'Sofía Valentina', 'Pérez Gómez', '2015-08-22'),

-- Familia de María Fernanda González
(2, 4, 'Rosa Elena', 'López Hernández', '1965-12-10'),
(2, 5, 'Diego Alejandro', 'González López', '1992-03-25'),

-- Familia de Pedro Antonio Martínez
(3, 1, 'Carolina Isabel', 'Sánchez Moreno', '1984-09-18'),
(3, 2, 'Valentina', 'Martínez Sánchez', '2008-07-30'),

-- Familia de Ana María Rodríguez
(4, 1, 'Roberto Carlos', 'Mejía Castro', '1986-02-14'),
(4, 2, 'Isabella', 'Mejía Rodríguez', '2012-11-05'),
(4, 2, 'Mateo', 'Mejía Rodríguez', '2016-01-20'),

-- Familia de Carlos Eduardo Ramírez
(5, 3, 'José Luis', 'Ramírez Álvarez', '1950-04-08');

-- Datos de Prueba: Formación Académica

INSERT INTO formacion_academica (id_funcionario, universidad, id_nivel_estudio, 
    titulo, anio_graduacion) VALUES
-- Formación de Juan Carlos Pérez
(1, 'Universidad de Antioquia', 4, 'Ingeniería de Sistemas', 2007),
(1, 'Universidad EAFIT', 5, 'Especialización en Gerencia de Proyectos', 2012),

-- Formación de María Fernanda González
(2, 'Universidad Nacional de Colombia', 4, 'Administración de Empresas', 2012),
(2, 'Universidad del Rosario', 6, 'Maestría en Administración', 2018),

-- Formación de Pedro Antonio Martínez
(3, 'Universidad Pontificia Bolivariana', 4, 'Contaduría Pública', 2005),

-- Formación de Ana María Rodríguez
(4, 'Universidad de Medellín', 4, 'Psicología', 2010),
(4, 'Universidad CES', 5, 'Especialización en Psicología Organizacional', 2014),

-- Formación de Carlos Eduardo Ramírez
(5, 'Universidad de Antioquia', 4, 'Derecho', 1998),
(5, 'Universidad Externado de Colombia', 5, 'Especialización en Derecho Laboral', 2002);

-- Verificación de Datos Insertados


SELECT 'Resumen de Datos Insertados' AS Reporte;
SELECT COUNT(*) AS Total_Tipos_Identificacion FROM tipo_identificacion;
SELECT COUNT(*) AS Total_Estados_Civiles FROM estado_civil;
SELECT COUNT(*) AS Total_Parentescos FROM parentesco;
SELECT COUNT(*) AS Total_Niveles_Estudio FROM nivel_estudio;
SELECT COUNT(*) AS Total_Funcionarios FROM funcionario;
SELECT COUNT(*) AS Total_Grupo_Familiar FROM grupo_familiar;
SELECT COUNT(*) AS Total_Formacion_Academica FROM formacion_academica;
