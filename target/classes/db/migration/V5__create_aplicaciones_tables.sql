-- Tablas para contexto CEA - Aplicaciones

CREATE TABLE IF NOT EXISTS aplicaciones (
    id UUID PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    proveedor VARCHAR(100) NOT NULL,
    categoria VARCHAR(100) NOT NULL,
    lenguaje_principal VARCHAR(50) NOT NULL,
    lenguaje_secundario VARCHAR(50),
    usa_base_datos BOOLEAN NOT NULL,
    requiere_conexion_red BOOLEAN NOT NULL,
    num_bits INTEGER NOT NULL,
    sistema_operativo VARCHAR(100) NOT NULL,
    requisitos_hardware TEXT,
    licencia VARCHAR(50) NOT NULL,
    precio NUMERIC(18,2) NOT NULL,
    descripcion VARCHAR(500),
    web VARCHAR(255),
    correo VARCHAR(255) NOT NULL,
    tamano_instalador NUMERIC(18,2) NOT NULL,
    activa BOOLEAN NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE
);

CREATE INDEX IF NOT EXISTS idx_aplicaciones_nombre ON aplicaciones(nombre);

CREATE TABLE IF NOT EXISTS aplicacion_versiones (
    version_id UUID PRIMARY KEY,
    aplicacion_id UUID NOT NULL,
    numero_version VARCHAR(20) NOT NULL,
    fecha_publicacion DATE NOT NULL,
    cambios TEXT,
    CONSTRAINT fk_aplicacion_version_aplicacion
        FOREIGN KEY (aplicacion_id) REFERENCES aplicaciones(id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_aplicacion_versiones_aplicacion_id
    ON aplicacion_versiones(aplicacion_id);

