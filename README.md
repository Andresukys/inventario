# Inventario

Aplicación web para controlar el stock de un almacén. Es un proyecto personal de aprendizaje, con datos inventados.

![Pantalla de inventario](docs/inventario.png)

## Funciones

- Listar, añadir y borrar productos.
- Aviso visual cuando quedan menos de 5 unidades.
- API REST: `GET` y `POST` en `/api/productos`, y `DELETE` en `/api/productos/{id}`.
- Los datos se guardan en PostgreSQL.

## Tecnologías

- **Web:** Angular y TypeScript
- **Servidor:** Java 21, Spring Boot y Spring Data JPA
- **Base de datos:** PostgreSQL

## Cómo ejecutarlo

Necesitas Node.js, un JDK 21 o superior y PostgreSQL con una base de datos llamada `inventario`.

**Servidor** (puerto 8080). Lee la contraseña del usuario `postgres` de la variable `DB_PASSWORD`:

```powershell
cd backend
$env:DB_PASSWORD="tu_contraseña"
.\mvnw.cmd spring-boot:run
```

**Web**, en otra terminal:

```powershell
cd web
npm install
npm start -- --proxy-config proxy.conf.json
```

Abre http://localhost:4200

## Próximos pasos

- Editar el stock de un producto y añadir un buscador.
- Validar los datos en el servidor.
- Añadir pruebas.

## Autor

Juan Andrés Ruiz · [GitHub](https://github.com/Andresukys)
