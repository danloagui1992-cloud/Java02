# Gestión de Equipos GPS

Java 17, Maven, Swing, Gson y MySQL 8.0. Entidades Cliente y Vehiculo.
Lectura de registros desde TXT, JSON o base de datos mediante JDBC.

## Iniciar MySQL

Abrir Docker Desktop, esperar a que el motor esté listo y, desde Git Bash,
situarse en la raíz del proyecto (donde está pom.xml).

    docker --version
    docker compose version
    cd datos/docker
    docker compose -p gestiongps up -d
    docker compose -p gestiongps ps
    docker compose -p gestiongps logs mysql

El proyecto Docker se llama gestiongps para evitar compartir el volumen del
proyecto Farmacia. El puerto local es 3309 (Farmacia utiliza 3308). La imagen
crea gestiongpsdb y ejecuta init.sql automáticamente solo al inicializar
un volumen vacío. Esperar a que MySQL esté listo para conexiones.
Usuario y clave de ejemplo para uso estrictamente local: admin/admin.

Para verificar los datos:

    docker exec -it gestiongps-mysql-1 bash
    mysql -u admin -p

Escribir la contraseña cuando MySQL la solicite, luego:

    USE gestiongpsdb;
    SHOW TABLES;
    SELECT * FROM cliente;
    SELECT * FROM vehiculo;

Escribir exit; para salir de MySQL y exit para salir del Bash.
Deben existir cinco clientes y cinco vehículos. Si ya había un volumen de
este proyecto, comprobar su contenido antes de ejecutar scripts; no borrarlo.
Si 3309 está ocupado, elegir otro puerto libre y cambiarlo también en DBUrl.

## Compilar y ejecutar

Desde datos/docker, regresar a la raíz con cd ../.., o abrir Git Bash
directamente en la raíz del proyecto.

    mvn clean compile
    mvn exec:java

config.json viene con entidad CLIENTES y tipoEntrada DB.
Para mostrar vehículos: cambiar entidad a VEHICULOS. En modo DB,
nombreArchivo no se utiliza.

| entidad | tipoEntrada | nombreArchivo |
| --- | --- | --- |
| CLIENTES | DB | No se utiliza |
| VEHICULOS | DB | No se utiliza |
| CLIENTES | TXT | clientes.txt |
| CLIENTES | JSON | clientes.json |
| VEHICULOS | TXT | vehiculos.txt |
| VEHICULOS | JSON | vehiculos.json |

Mantener DBUrl, DBUser, DBPassword, tipoSalida y plantillaHTML en config.json.
Las factories reciben el objeto Configuracion y seleccionan el repositorio.
Los botones Grabar y Borrar todavía no tienen funcionalidad.

## Detener MySQL sin borrar registros

Desde datos/docker:

    docker compose -p gestiongps down

No utilizar down -v: elimina el volumen y los datos almacenados.
