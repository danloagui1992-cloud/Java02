# Gestión de Equipos GPS

Java 17, Maven, Swing, Gson y MySQL 8.0. Entidades Cliente, Vehiculo y EquipoGPS.
Lectura de registros desde TXT, JSON o base de datos mediante JDBC.
Grabación de registros nuevos en MySQL mediante PreparedStatement, con validación de identificadores duplicados.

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
| CLIENTES | TXT | datos/clientes.txt |
| CLIENTES | JSON | datos/clientes.json |
| VEHICULOS | TXT | datos/vehiculos.txt |
| VEHICULOS | JSON | datos/vehiculos.json |
| EQUIPOSGPS | TXT | datos/equiposgps.txt |
| EQUIPOSGPS | JSON | datos/equiposgps.json |

Mantener DBUrl, DBUser, DBPassword, tipoSalida y plantillaHTML en config.json.
Las factories reciben el objeto Configuracion y seleccionan el repositorio.
El botón Grabar inserta clientes, vehículos y equipos GPS en modo DB.
El identificador (cédula, placa o IMEI) debe ser nuevo. Para vehículos,
la cédula del cliente debe existir en la tabla cliente.
Tras grabar, la tabla se actualiza y se muestra un mensaje.
El botón Borrar y la grabación TXT/JSON quedan pendientes. Los repositorios TXT
y JSON devuelven false al intentar grabar para no indicar un éxito inexistente.

## Respaldo de la base de datos actual

Con Docker Desktop iniciado y el contenedor en ejecución, desde la raíz:

    cd datos/docker
    docker compose -p gestiongps ps
    docker exec -it gestiongps-mysql-1 bash

Dentro del contenedor:

    mysqldump -u root -p gestiongpsdb > /respaldogestiongpsdb.sql

Ingresar la contraseña local de root cuando se solicite. Si el comando termina
sin errores, comprobar con:

    ls -lh /respaldogestiongpsdb.sql
    exit

Desde Git Bash, en datos/docker:

    docker cp gestiongps-mysql-1:/respaldogestiongpsdb.sql .
    ls -lh respaldogestiongpsdb.sql

El archivo init.sql incluido es un script inicial con registros de ejemplo,
no un respaldo de los datos actuales. El respaldo se genera desde MySQL
en el equipo donde se ejecuta el contenedor.
No importar init.sql sobre una base existente ni borrar el volumen.

## Detener MySQL sin borrar registros

Desde datos/docker:

    docker compose -p gestiongps down

No utilizar down -v: elimina el volumen y los datos almacenados.
