INSERT INTO movies (titulo, duracion, genero, fecha_estreno, clasificacion, estado)
VALUES ('Twin Peaks: Fire Walk with Me', 162, 'Crimen', '1992-02-21', 7.4, 'A') ON CONFLICT (titulo) DO NOTHING;

INSERT INTO movies (titulo, duracion, genero, fecha_estreno, clasificacion, estado)
VALUES ('Oppenheimer', 180, 'Drama', '2023-07-21', 8.50, 'A') ON CONFLICT (titulo) DO NOTHING;

INSERT INTO movies (titulo, duracion, genero, fecha_estreno, clasificacion, estado)
VALUES ('Inception', 148, 'Sci-Fi', '2010-07-16', 8.80, 'A') ON CONFLICT (titulo) DO NOTHING;

INSERT INTO movies (titulo, duracion, genero, fecha_estreno, clasificacion, estado)
VALUES ('Spider-Man: Across the Spider-Verse', 140, 'Animación', '2023-06-02', 8.90, 'A') ON CONFLICT (titulo) DO NOTHING;