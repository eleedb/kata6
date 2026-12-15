# Kata 6
__Autora__: Elena Díaz Batista  
__Enlace a video explicativo__: https://drive.google.com/file/d/1_A4Na4022G9G_Ja7xAm5CnqugJl4Vey4/view?usp=sharing

---

## 1. Objetivo de la entrega
El objetivo principal de esta kata es comprobar que un buen diseño permite sustituir
un origen textual, remoto o en memoria por SQLite sin reescribir toda la aplicación. Otro objetivo
es encapsular la infrastructura.

---

## 2. Requisitos y configuración
### Dependencias y entorno de desarrollo
__JDK__: Oracle OpenJDK 25.0.1  
__IDE Recomendado__: IntelliJ IDEA  
__Sistema de Construcción__: Maven  
__Sistema de Control de Versiones__: Git    
__depencias usadas__: sqlite-jdbc versión 3.54.1.0 y mysql-connector-j versión 26.10.0   
__myadminer__: latest   
__mysql__: 8.4

### Paquete base
El código fuente se encuentra en el paquete:   
software.ulpgc.katas

### Requisito
Antes de ejecutar el código se debe crear el directorio /db/sqlite a partir de la raíz del proyecto

---

## 3. Estructura del proyecto y clases principales

- __Main__: guarda datos de ejemplo en una base de datos SQLite y después los copia a una base de datos MySQL

### architecture
- __Person__: record que modela a una persona con un id, nombre y cumpleaños
- __PersonStore__: interfaz con los métodos para trabajar con las bases de datos

### infrastructure
- __SqlPersonStore__: implementación de PersonStore para establecer la conexión y trabajar con la base de datos. Define la interfaz SqlDialect
- __MySqlDialect__: adaptador que define sentencias para manipular la base de datos SQLite, implementa la interfaz SqlDialect
- __SqliteDialect__: adaptador que define sentencias para manipular la base de datos MySQL, implementa la interfaz SqlDialect

---

## 4. Compilación y ejecución
Desde IntelliJ IDEA:
1. Abrir Docker desktop
2. Ejecutar en una terminal el comando: docker compose up -d
3. Crear el directorio /db/sqlite
5. Ejecutar la clase Main del proyecto
6. Opcionalmente se puede entrar en Adminer para ver el resultado
  
---

## 5. Flujo Git y repetición
La kata se ha repetido 3 veces, visibles en las distintas ramas develop_numeroDeRepeticion

---

## 6. Verificación de funcionamiento
Fotos del estado de la tabla people de la base de datos MySQL antes y después de haber ejecutado la clase Main, como podemos observar los registros se copian correctamente.

<img width="878" height="295" alt="image" src="https://github.com/user-attachments/assets/8783f40b-ec9d-4eff-b7c0-fcc510ed6e6b" />

<img width="851" height="648" alt="image" src="https://github.com/user-attachments/assets/dfd179df-14a3-4c20-b815-f2ecbdf85681" />
