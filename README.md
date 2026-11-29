# Gestión de zapatillas con bases de datos en Java

Proyecto de la Unidad 2 de Acceso a Datos, 2º DAM.
IES Enrique Tierno Galván

## De qué va el proyecto

Este proyecto sigue con lo que hice en la Unidad 1. Allí guardaba las
zapatillas de una tienda en ficheros, y ahora las guardo en una base de datos.

Con el programa se puede crear la tabla de zapatillas, añadir zapatillas
nuevas, cambiarles el precio y el stock, verlas todas y buscar una por su
nombre. Y todo esto se puede hacer de tres formas: con una conexión de
prueba (Mock), con SQLite o con MariaDB, que es como MySQL.

## Por qué he elegido este tema

He seguido con las zapatillas porque es algo que me gusta mucho. He
trabajado en Foot Locker y ahora estoy en Skechers, casi siempre en el
almacén, que es donde llevamos el stock y los precios.

Por eso, igual que en el proyecto anterior, lo que se puede cambiar de una
zapatilla es el precio y si hay stock o no. Es lo que más cambia en una
tienda de un día para otro. Me apetecía ver cómo quedaba la misma idea
guardando los datos en una base de datos en vez de en ficheros.

## Cómo está organizado

Es un proyecto Maven. Todo el código está en `src/main/java`, y el fichero
de la base de datos de SQLite está en `src/main/resources`.

```
src/main
├── java/es/etg/dam/zapatillas
│   ├── Main.java
│   ├── menu
│   │   └── Menu.java
│   └── model
│       ├── Zapatilla.java
│       └── dao
│           ├── TiendaDAO.java
│           ├── TiendaMockDAOImp.java
│           ├── TiendaSQLiteDAOImp.java
│           ├── TiendaMariaDBDAOImp.java
│           ├── TiendaDAOFactory.java
│           └── Modo.java
└── resources/es/etg/dam/zapatillas/model/dao
    └── zapatillas.db
```

Para que Java pueda hablar con cada base de datos hace falta su driver.
Los dos están puestos en el `pom.xml` y Maven los descarga solo: uno para
SQLite (`sqlite-jdbc`) y otro para MariaDB (`mariadb-java-client`).

## La tabla zapatilla

Cada zapatilla tiene los mismos datos que en la Unidad 1:

| Campo  | En Java | En SQLite | En MariaDB  |
|--------|---------|-----------|-------------|
| codigo | int     | integer   | INT         |
| nombre | String  | text      | VARCHAR(45) |
| marca  | String  | text      | VARCHAR(45) |
| precio | float   | real      | FLOAT       |
| stock  | boolean | integer   | BOOLEAN     |
| tienda | String  | text      | VARCHAR(45) |

El código no se puede repetir: cada zapatilla tiene el suyo.

Con el stock hay una diferencia. SQLite no tiene un tipo para "sí" o "no",
así que ahí lo guardo como un número, 1 si hay stock y 0 si no. MariaDB sí
lo tiene, así que lo guarda tal cual.

## Las tres conexiones

La conexión **Mock** es de prueba. No guarda nada en ningún sitio: cuando le
pides algo, te devuelve datos inventados. La usé para comprobar que el menú
funcionaba antes de tener lista ninguna base de datos.

Con **SQLite**, toda la base de datos es un solo fichero, `zapatillas.db`,
que va dentro del proyecto. No hay que instalar nada. Para ver lo que tiene
dentro uso DB Browser for SQLite.

**MariaDB** funciona como MySQL. Aquí la base de datos está en un servidor,
así que para conectarse hace falta saber dónde está, un usuario y una
contraseña. En el instituto me conecto al servidor de clase (`192.168.3.1`)
y en casa al MariaDB que tengo instalado en mi ordenador (`localhost`). En
la clase `TiendaMariaDBDAOImp` están los datos de los dos sitios: para
cambiar, comento unos y quito el comentario a los otros. Para ver lo que hay
dentro uso HeidiSQL, que se instala junto con MariaDB.

## Cómo está hecho

Lo he montado igual que el ejemplo del Instituto que vimos en clase.

`Zapatilla` es la clase con los datos de cada zapatilla. `TiendaDAO` es la
lista de cosas que tiene que saber hacer cualquier conexión: crear la tabla,
insertar, actualizar, listar y buscar por nombre. Luego hay una clase por
cada conexión (Mock, SQLite y MariaDB), y cada una hace esas cosas a su
manera.

`Modo` guarda las tres opciones que se pueden elegir, y `TiendaDAOFactory`
es la que, según lo que elijas en el menú, te da una conexión u otra. Así el
menú no tiene que saber con qué base de datos está trabajando: pide lo mismo
siempre y cada conexión se encarga de lo suyo.

En las consultas no meto los datos directamente en el texto del SQL. Dejo
huecos con `?` y luego los relleno uno a uno, que queda más ordenado y es
más seguro. Además, las conexiones se cierran solas cuando terminan, aunque
haya algún error por el camino.

## El menú

Para usar el programa hay que ejecutar `Main`. El menú sale en ventanas y
tiene dos partes.

Primero eliges con qué base de datos quieres trabajar:

    1) Mock
    2) SQLite
    3) MySQL (MariaDB)
    0) Salir del menú

Y después, qué quieres hacer:

    1) Crear tabla
    2) Insertar
    3) Actualizar
    4) Listar todas
    5) Consultar por nombre
    0) Volver al menú anterior

La primera vez que uses una base de datos tienes que empezar por la opción 1
para crear la tabla. Si no, al insertar o al listar te saldrá un error.

Al insertar te pide los seis datos de la zapatilla. Para actualizar solo te
pide el código, el precio nuevo y si hay stock, y si ese código no existe te
avisa. Al listar te enseña todas las zapatillas, o te dice que no hay
ninguna. Y al buscar por nombre da igual si lo escribes en mayúsculas o en
minúsculas; si no la encuentra, también te avisa.

## Qué se comprueba

Antes de usar cualquier dato, el programa mira que sea correcto. Si te
equivocas, te sale un aviso y te lo vuelve a pedir, solo ese dato, sin tener
que empezar otra vez.

El código y el precio tienen que ser números mayores que 0, y el precio se
escribe con punto (por ejemplo 119.99). El nombre, la marca y la tienda no
pueden quedarse vacíos ni pasar de 45 letras. Y en el stock solo vale
escribir "si" o "no", da igual cómo.

Si pulsas Cancelar en cualquier momento, se cancela lo que estabas haciendo
y vuelves al menú. Y si intentas meter una zapatilla con un código que ya
existe, o la tabla todavía no está creada, te sale un mensaje explicándolo.

## Autor

Gabriel Valencia Bañares