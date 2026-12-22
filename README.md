# Gestión de Equipos GPS

Java 17, Maven, Swing, Gson y MySQL 8.0. Entidades Cliente, Vehiculo y EquipoGPS.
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
    SELECT * FROM equipogps;

Escribir exit; para salir de MySQL y exit para salir del Bash.
Deben existir cinco registros de ejemplo por entidad en una instalación nueva. Si ya había un volumen de
este proyecto, comprobar su contenido antes de ejecutar scripts; no borrarlo.
Si 3309 está ocupado, elegir otro puerto libre y cambiarlo también en DBUrl.

## Actualizar una base de datos existente

Si ya se ejecutó la versión de Cliente y Vehiculo, MySQL no vuelve a ejecutar
init.sql porque el volumen ya existe. Desde datos/docker, con el contenedor
gestiongps-mysql-1 en ejecución, ejecutar una vez:

    docker exec -i gestiongps-mysql-1 mysql -u admin -padmin < actualizar_equiposgps.sql

La contraseña del comando corresponde exclusivamente al entorno local de clase.
El script crea equipogps y añade cinco registros ficticios sin borrar ni
sobrescribir clientes, vehículos o equipos existentes. Se puede volver a ejecutar.
Luego verificar con SELECT * FROM equipogps; dentro de MySQL.
No eliminar el volumen ni utilizar docker compose down -v.

## Compilar y ejecutar

Desde datos/docker, regresar a la raíz con cd ../.., o abrir Git Bash
directamente en la raíz del proyecto.

    mvn clean compile
    mvn exec:java

config.json viene con entidad EQUIPOSGPS y tipoEntrada DB.
Para mostrar clientes o vehículos: cambiar entidad a CLIENTES o VEHICULOS. En modo DB,
nombreArchivo no se utiliza.

| entidad | tipoEntrada | nombreArchivo |
| --- | --- | --- |
| CLIENTES | DB | No se utiliza |
| VEHICULOS | DB | No se utiliza |
| EQUIPOSGPS | DB | No se utiliza |
| CLIENTES | TXT | clientes.txt |
| CLIENTES | JSON | clientes.json |
| VEHICULOS | TXT | vehiculos.txt |
| VEHICULOS | JSON | vehiculos.json |
| EQUIPOSGPS | TXT | equiposgps.txt |
| EQUIPOSGPS | JSON | equiposgps.json |

Mantener DBUrl, DBUser, DBPassword, tipoSalida y plantillaHTML en config.json.
Las factories reciben el objeto Configuracion y seleccionan el repositorio.
Los botones Grabar y Borrar todavía no tienen funcionalidad.

## Detener MySQL sin borrar registros

Desde datos/docker:

    docker compose -p gestiongps down

No utilizar down -v: elimina el volumen y los datos almacenados.
