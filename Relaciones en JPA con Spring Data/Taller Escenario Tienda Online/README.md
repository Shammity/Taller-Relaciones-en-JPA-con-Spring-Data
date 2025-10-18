# Taller: API REST de Tienda Online (Spring Boot + JPA)

Este proyecto implementa una API RESTful para una tienda online utilizando Spring Boot, JPA (Hibernate) y la base de datos en memoria H2. Incluye las operaciones CRUD completas y maneja relaciones complejas (1:1, 1:N, N:M) y lógica de negocio básica (manejo de stock en pedidos).

## 🚀 1. Configuración y Arranque

### 1.1. Requisitos

    Java 17 o superior

    Maven

    IDE: IntelliJ IDEA (o cualquier otro compatible con Spring/Maven)

    Cliente REST: Postman o Insomnia (se proporciona un archivo JSON de colección).

### 1.2. Abrir el Proyecto

    Clona o descarga este repositorio.

    Abre la carpeta raíz del proyecto en tu IDE (ej. IntelliJ IDEA).

    Asegúrate de que Maven resuelva todas las dependencias (pom.xml).

### 1.3. Arrancar la Aplicación

Ejecuta la clase principal: com.example.tallerescenariotiendaonline.EscenarioTiendaOnlineApplication.

Una vez que la aplicación inicie, la consola mostrará:

Tomcat initialized with port(s): 8081 (http)
...
Started EscenarioTiendaOnlineApplication in X.XXX seconds (JVM running for Y.YYY)

La API estará disponible en el puerto 8081.

## 💾 2. Base de Datos H2 (En Memoria)

El proyecto utiliza H2 para la base de datos, configurada para ser volátil (se borra al detener la aplicación).

### 2.1. Credenciales y Acceso

**Propiedad** | 	**Valor**                         |	**Notas**
--------------|------------------------------------|------------------------------
URL Base  | 	http://localhost:8081             |	Puerto definido en server.port=8081
--------------|------------------------------------|------------------------------
Driver    | 	org.h2.Driver                       |
--------------|------------------------------------|------------------------------
URL Conxn | 	jdbc:h2:mem:tienda_db               |	Nombre de la base de datos
--------------|------------------------------------|------------------------------
Username  | 	sa (default H2)                     |
--------------|------------------------------------|------------------------------
Password  | 	(No asigné contraseña) (default H2) |


### 2.2. Consola H2

Para visualizar las tablas y los datos generados (útil para debug):

    URL de la Consola: http://localhost:8081/h2-console

    Login: Usa la URL de conexión jdbc:h2:mem:tienda_db y las credenciales por defecto.

## ⚙️ 3. Endpoints de la API (CRUD Completo)

La API implementa el CRUD completo para las cuatro entidades principales.

Entidad	Prefijo URL	Métodos Soportados

**Categoría**	/categorias	**POST**, **GET**, **GET**/{id}, **PUT**/{id}, **DELETE**/{id}

**Producto**	/productos	**POST**, **GET**, **GET**/{id}, **PUT**/{id}, **DELETE**/{id}

**Cliente**	/clientes	**POST**, **GET**, **GET**/{id}, **PUT**/{id}, **DELETE**/{id}

**Pedido**	/pedidos	**POST** /clientes/{id}, **GET**, **GET**/{id}, **PUT**/{id}/estado, **DELETE**/{id}

## 📦 4. Uso con Postman

Para interactuar con la API de forma rápida, se recomienda importar la colección de Postman.

### 4.1. Importar la Colección

    Abre Postman.

    Haz clic en Importar (arriba a la izquierda).

    Selecciona el archivo Taller- Relaciones en JPA Spring Data – Escenario Tienda Online.json (o similar, el archivo que te contiene las peticiones de Profesores/Cursos/etc.).

    La colección se importará con la estructura de carpetas: CATEGORÍAS, PRODUCTOS, CLIENTES, PEDIDOS.

### 4.2. Secuencia Recomendada de Pruebas

Para evitar errores 404/400 debido a dependencias, sigue este orden:

    CATEGORÍAS: Crea 2-3 categorías (ej: Hardware, Gaming, Software). (POST /categorias)

    PRODUCTOS: Crea 1-2 productos y, fundamentalmente, asígnales categorías usando el endpoint POST /productos/{id}/categorias.

    CLIENTES: Crea 1 cliente (esto requiere el body anidado de Dirección).

    PEDIDOS: Crea un pedido usando el Cliente y el Producto creados. (POST /pedidos/clientes/{clienteId})

    Prueba el resto de operaciones (GET, PUT, DELETE).

### Ft. Shanya Herrera Rubio