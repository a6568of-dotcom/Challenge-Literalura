# Challenge-Literalura
![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![Status](https://img.shields.io/badge/Status-Completed-success)

LiterAlura es una aplicación de consola desarrollada en **Java con Spring Boot** que permite consultar libros desde una API pública, almacenarlos en una base de datos y realizar diferentes consultas sobre libros y autores.

Este proyecto fue desarrollado como parte del **Challenge LiterAlura del programa Oracle Next Education (ONE) + Alura Latam**.

---

## 📑 Índice

- [🚀 Funcionalidades del proyecto](#-funcionalidades-del-proyecto)
- [📁 Acceso y ejecución del proyecto](#-acceso-y-ejecución-del-proyecto)
- [🧠 Tecnologías utilizadas](#-tecnologías-utilizadas)
- [🌐 API utilizada](#-api-utilizada)
- [📌 Autor](#-autor)

---

## 🚀 Funcionalidades del proyecto

La aplicación permite al usuario interactuar mediante un menú en consola y realizar las siguientes acciones:

1. Buscar libro por título (consulta a la API Gutendex)
2. Listar libros registrados en la base de datos
3. Listar autores registrados
4. Listar autores vivos en un determinado año
5. Listar libros por idioma
6. Mostrar cantidad de libros por idioma

Cuando se busca un libro:

* Se consulta la API
* Se obtiene el primer resultado
* Se guarda el libro en la base de datos
* Se guarda automáticamente el autor asociado
* Se evita guardar libros duplicados

---

## 📁 Acceso y ejecución del proyecto

1. Clonar el repositorio

2. Abrir el proyecto en **IntelliJ IDEA**

3. Configurar la base de datos PostgreSQL

4. Ejecutar la aplicación

Ejecutar la clase:

```
LiteraluraApplication
```

---

## 🧠 Tecnologías utilizadas

* **Java 17+**
* **Spring Boot**
* **Spring Data JPA**
* **PostgreSQL**
* **Maven**
* **Jackson (JSON parsing)**
* **API Gutendex (Project Gutenberg)**

---

## 🌐 API utilizada

La aplicación consume datos de la API pública:

https://gutendex.com/

---

## 📌 Autor

Proyecto desarrollado por **AV**
Como parte del programa **Oracle Next Education (ONE)** en colaboración con **Alura Latam**.
