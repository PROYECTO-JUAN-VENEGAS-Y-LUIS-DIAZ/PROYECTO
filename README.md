# AdoptaPet

Aplicación móvil para explorar, registrar y adoptar mascotas de refugios cercanos.

## Integrantes

- Luis Ángel Diaz Mora
- Juan Daniel Vengas Tellez

Universidad Técnica Nacional, Sede del Pacífico
Profesor: ebarahonautn

## Descripción de la idea

AdoptaPet conecta a personas que quieren adoptar con refugios de animales. Permite publicar mascotas disponibles con foto, datos y contacto del refugio, buscarlas con filtros por especie, tamaño y estado de adopción, y ver en un mapa los refugios cercanos.

## Funcionalidades

- CRUD: registrar, ver, editar y eliminar mascotas.
- Lista con filtros: búsqueda por nombre y filtros por especie, tamaño, raza y estado de adopción.
- Cámara o galería: foto de la mascota al registrarla o editarla.
- Dialog: filtros y confirmación al eliminar.
- Mapa: ubicación de los refugios cercanos.
- Base de datos: persistencia local con Room (SQLite) para mascotas y refugios.
- CRUD completo de mascotas y de refugios, con búsqueda por ID en modo edición.
- Dialog de confirmación al actualizar y al eliminar.

## Base de datos

La aplicación usa Room. Los datos se conservan al cerrar la aplicación.

- `PetEntity` y `ShelterEntity`: tablas `pets` y `shelters`.
- `PetDao` y `ShelterDao`: operaciones de consulta, inserción, actualización y eliminación.
- `Converters`: convierte los enums a texto para guardarlos.
- `AppDatabase`: crea la base de datos `adoptapet_database` y carga los datos iniciales desde `pets.json` y `shelters.json` la primera vez.
- `RoomDataRepository`: implementa `PetRepository` y `ShelterRepository` sobre los DAO.

## Estado del proyecto

### Completado

- CRUD completo de mascotas (`PetFormActivity`) y de refugios (`ShelterFormActivity`).
- Búsqueda por ID en modo edición.
- Cuadro de diálogo de confirmación al actualizar y al eliminar.
- Base de datos Room con datos iniciales.
- Catálogo con búsqueda y filtros.
- Lista de refugios ordenada por distancia.
- Cambio de estado de adopción (Disponible, En proceso, Adoptado) desde el detalle de la mascota, con diálogo de confirmación.

### Pendiente

- Cámara o galería para la foto de la mascota.
- Mapa real con la ubicación del usuario.
- Inicio de sesión.

### Razón

No se pudieron completar estas 3 funcionalidades (cámara o galería, mapa real con la ubicación del usuario e inicio de sesión) porque no fueron temas que terminamos de ver en clases.

## Video de demostración

[Video_Parte_01_LuisDiaz](https://youtu.be/W0Z6vq1iENE)

[Video_Parte_02_JuanVenegas](https://youtu.be/QUFOO4PHWCM)


## Mockups

### 1. Bienvenida

Pantalla inicial con tres opciones: explorar mascotas, registrar mascota e iniciar sesión.

<img width="362" height="762" alt="Image1" src="https://github.com/user-attachments/assets/2fa3bbc5-e68b-4e32-a0a3-5d19335b320b" />


### 2. Catálogo de mascotas

Lista de mascotas con búsqueda por nombre y filtros por especie, tamaño, estado y raza.

<img width="362" height="762" alt="Image2" src="https://github.com/user-attachments/assets/8fcb0a55-ba5f-415c-a697-9ffb7500f997" />


### 3. Registrar mascota

Formulario con foto (cámara o galería), nombre, especie, edad, tamaño, raza y descripción.

<img width="362" height="762" alt="image3" src="https://github.com/user-attachments/assets/ee8eafb3-1947-4716-8aea-dafbb3bbbbcd" />


### 4. Detalle de mascota

Muestra los datos de la mascota y el contacto del refugio, con los botones editar y eliminar.

<img width="362" height="762" alt="Image4" src="https://github.com/user-attachments/assets/c97dca54-4ccf-4a85-af72-a3a7ab14eb9d" />


### 5. Mapa de refugios

Mapa con la ubicación del usuario y los refugios cercanos, con distancia y acceso al detalle.

<img width="362" height="762" alt="Image5" src="https://github.com/user-attachments/assets/5ac09578-e6ca-4194-b156-85fb3981baa1" />


### 6. Filtros

Dialog para filtrar por especie, tamaño y estado de adopción.

<img width="362" height="762" alt="Image6" src="https://github.com/user-attachments/assets/e64783ec-98c9-465f-989b-1ba9cc521be6" />


### 7. Confirmar eliminación

Dialog que pide confirmar antes de eliminar una mascota.

<img width="362" height="762" alt="Image7" src="https://github.com/user-attachments/assets/58ae58a6-b6aa-4de9-9bd4-75884435775c" />
