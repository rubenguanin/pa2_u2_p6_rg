INSERT INTO estudiante(
    estu_id,
    estu_nombre,
    estu_apellido,
    estu_genero,
    estu_fecha_nacimiento
)
VALUES(
    nextval('seq_estudiante'),
    'Ruben',
    'Guanin',
    'M',
    '2002-12-17'
);
INSERT INTO profesor(
    prof_id,
    prof_nombre,
    prof_apellido,
    prof_email,
    
)
VALUES(
    nextval('seq_estudiante'),
    'Ruben',
    'Guanin',
    'ra@gmial.com',
);