# 🎵 Playlist API

Este proyecto implementa un servicio **REST** para gestionar listas de reproducción (playlists) y consumir el servicio de géneros de **Spotify**.

Incluye:
- Autenticación **JWT**
- Persistencia con **H2** (base de datos en memoria)
- **Pruebas unitarias**
- Cliente web (Angular/Vue/JSF/etc.) para interactuar con la API.

---

## 🚀 Tecnologías

- Java 17+
- Spring Boot
    - spring-boot-starter-web
    - spring-boot-starter-data-jpa
- Base de datos en memoria **H2**
- JSON Web Token (**JWT**) para autenticación
- RestTemplate o WebClient para consumir **Spotify**
- JUnit + Mockito para pruebas unitarias
- Maven como gestor de dependencias
- Cliente web (Angular, Vue, JSF o similar)

## 📌 Endpoints

POST /lists
Añadir una nueva lista de reproducción.
Si se añade satisfactoriamente, devuelve “201 Created” con la referencia a la URI y el contenido dela lista.
Si el nombre de la lista no es válido (ej: null) debe devolver un error “400 Bad Request”.
Body:
{
    "nombre": "Lista 1",
    "descripcion": "Lista de canciones de Spotify",
    "canciones": [
        {
        "titulo": "",
        "artista": "",
        "album": "",
        "anno": "",
        "genero": ""
        },
        {
        "titulo": "",
        "artista": "",
        "album": "",
        "anno": "",
        "genero": ""
        }
        // ...
    ]
}

GET /lists
Ver todas las listas de reproducción existentes.

GET /lists/{listName} 
Ver descripción de una lista de reproducciónseleccionada.
Si la lista no existe, debe devolver un “404 Not Found”.

DELETE /lists/{listName}
Borrar una lista de reproducción.
Si se realiza correctamente, debe devolver un “204 No Content”.
Si la lista no existe debe devolver un “404 Not Found”.