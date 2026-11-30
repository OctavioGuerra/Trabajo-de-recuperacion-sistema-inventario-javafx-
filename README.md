# Trabajo-de-recuperacion-sistema-inventario-javafx-
```text
Trabajo-de-recuperacion-sistema-inventario-javafx-/
├── Diagrama_de_Clases.png             # Diagrama UML de clases del proyecto
├── Diagrama_Entidad_Relacion.png      # Diagrama ER de la base de datos
├── inventario_db.sql                  # Script SQL de creación de tablas
├── README.md                          # Documentación e instrucciones de ejecución
└── Sistema-de-inventario/             # Proyecto Maven (JavaFX)
    ├── pom.xml                        # Dependencias (JavaFX Controls, FXML, MySQL Connector/J)
    └── src/main/
        ├── java/com/example/sistemadeinventario/
        │   ├── conexion/              # Clase ConexionMySql (gestión centrada de JDBC)
        │   ├── controller/            # Controladores de las vistas JavaFX (Productos y Categorías)
        │   ├── dao/                   # Interfaz DAO e implementación MySQL con PreparedStatement
        │   ├── model/                 # Entidades (Categoria, Producto, ProductoFisico, ProductoDigital, Identificable)
        │   ├── repository/            # Capa de servicio y validaciones (ServiceSistemaInventario)
        │   ├── HelloApplication.java  # Carga de escena principal JavaFX
        │   └── Launcher.java          # Punto de entrada principal (método main)
        └── resources/com/example/sistemadeinventario/view/
            ├── Sistema-inventario-view.fxml
            └── Sistema-categoria-view.fxml

//!ANTES DE INICIAR EL PROGRAMA!!!!!
En la clase "ConexionMySql" hay un "private final static String URL = "jdbc:mysql://localhost:3306/inventario_db";"
Esta linea de codigo indica la red que se usa para conectar con la base de datos. Durante el paso 2 revise que MySql en XAMPP control
verifique que su Port(s) sea 3306 si no lo es, sobreescriba ese numero en el apartado de "URL = "jdbc:mysql://localhost:[EL_NUMERO_DE_SU_PORT]/inventario_db"
-----------------------------------------------------------------------------------------------------------------
Ademas si necesita validar o activar los demas parametros de las clases ingrese en inventario_db.sql y use el ALTER TABLE producto
esto añadira los atributos extra del documento
---Luego ingrese a las siguientes clases:
1-Sistema-inventario-view.fxml
2-SistemaInventarioDaoMySql
3-SistemaInventarioViewController
y borre las lineas de comentario como estas:
/* INICIO EXTRAS FISICO/DIGITAL
 FIN EXTRAS FISICO/DIGITAL */
---Si ya no necesita las nuevas caracteristicas solamente recoloque las lineas de comentario en su lugar
y ejecute el comando de SQL "ALTER TABLE producto DROP COLUMN" ubicado en el archivo de texto inventario_db.sql
esto dejara su programa bajo normalidad.
-------------------------------------------------------------------------------------------------------------------

//PARA INICIAR EL PROGRAMA CORRECTAMENTE//
1#
//Descargar el panel de control XAMPP Control Panel atraves del enlace adjunto
https://www.apachefriends.org/es/download.html O apachefriends.org
//Descargar la ultima version dispinible 8.3.37 / PHP 8.3.37 para Windows
//Iniciar el instalador descargando aceptando todos los parametros pedidos
--------------------------------------------------------------------------
2#
//Abrir la aplicacion XAMPP control Panel vera un apartado donde abra una columna con modulos
Module: Apache, MySql, FileZilla, Mercury, Tomcat
//En la columna de "Actions" deje iniciados los modulos:
Apache y MySql (Son los unicos necesarios para este programa)
//Ingrese en el boton de Admin de MySql, esto abrira el navegador del computador en un apartado 55
---------------------------------------------------------------------------
3#
//Para agregar la base de datos inicial entre en el archivo de texto inventario_db.sql y seleccione y copie todas las tablas
//En el apartado de "SQL" entre el apartado de "Base de datos" y "Estado Actual" entre en el apartado "SQL"
//Se abrira una pantalla en blanco con el texto debajo "Ejecute la(s) consulta(s) SQL en el servidor" donde tendra que pegar las tablas de Sql que antes copio
//Luego de insertar las tablas, en la barra inferior de abajo precione el boton de "Continuar"
------------------------------------------------------------------------------
4#
//Ahora con la tabla inicial creada puede empezar a poblarla con datos usando el "HelloApplication.java" precionando la flecha verde arrida en la ventana
//Si no funciona por un fallo en el "HelloAplicacion.java" entonces utilice el "Launcher"