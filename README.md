# Sistema de Asesorías Académicas

## Tabla de Contenidos (ToC)
* [Resumen Ejecutivo](#resumen-ejecutivo)
  * [Descripción](#descripción)
  * [Problema Identificado](#problema-identificado)
  * [Solución](#solución)
  * [Arquitectura](#arquitectura)
* [Requerimientos](#requerimientos)
* [Instalación](#instalación)
  * [Ambiente de Desarrollo](#ambiente-de-desarrollo)
  * [Ejecución de Pruebas Manuales](#ejecución-de-pruebas-manuales)
  * [Despliegue en Producción](#despliegue-en-producción)
* [Configuración](#configuración)
* [Uso](#uso)
  * [Manual de Usuario Final](#manual-de-usuario-final)
  * [Manual de Administrador](#manual-de-administrador)
* [Contribución](#contribución)
* [Roadmap](#roadmap)

---

## Resumen Ejecutivo

### Descripción
El **Sistema de Asesorías** es una aplicación web dinámica orientada a la gestión integral de un centro de tutorías. Permite administrar la información de los estudiantes, estructurar la oferta académica en grupos y vincular la logística de asignación de cursos.

### Problema Identificado
Las instituciones de tutorías suelen gestionar la inscripción, asignación de cursos y pagos de manera manual o descentralizada. Esto genera incoherencias en las inscripciones (alumnos en niveles educativos no correspondientes) y falta de control centralizado sobre la disponibilidad de los grupos.

### Solución
Una plataforma Java Web basada en la arquitectura Model-View-Controller (MVC) que centraliza el registro de alumnos, valida la compatibilidad entre el nivel académico del estudiante y el curso, organiza los grupos ofertados y permite la captura de pagos.

### Arquitectura
El proyecto aplica el patrón **MVC**:
* **Model**: Clases del dominio (`Alumno`, `Grupo`, `NivelEscolar`, `TipoCurso`).
* **Controller**: Servlets (`RegistrarAlumnoController`, `CrearGrupoController`, `AsignarGrupoController`, `CapturarPagoController`, `CargarOpcionesController`) y lógica de negocio (`AsignadorGrupo`).
* **View**: Interfaz interactiva construida con HTML5, CSS3 y JavaScript mediante peticiones dinámicas (`fetch`).

---

## Requerimientos

* **Servidor de Aplicaciones:** Apache Tomcat v10.1 (Soporte para Jakarta EE).
* **Entorno de Ejecución (JDK):** Java Development Kit (JDK) 17 o superior (JavaSE-21 compatible).
* **IDE Recomendado:** Eclipse IDE for Enterprise Java and Web Developers.
* **Paquetes / Dependencias Adicionales:** 
  * `jakarta.servlet-api` (v6.0.0+)
  * `jakarta.servlet.jsp-api`
* **Navegador Web:** Google Chrome, Mozilla Firefox o Microsoft Edge actualizado.

---

## Instalación

### Ambiente de Desarrollo
1. **Clonar el repositorio:**
   ```bash
   git clone [ https://github.com/ericktrios-dev/Sistema-Asesorias.git](https://github.com/ericktrios-dev/Sistema-Asesorias.git )  


### Ejecución de Pruebas Manuales
* Inicia el servidor Tomcat desde Eclipse (Clic derecho en el servidor -> Start).
* Abre el navegador y dirígete a http://localhost:8080/SistemaAsesorias/.
* Flujo de prueba sugerido:
    * Inicia sesión con admin / 12345.
    * Ve a Registrar Alumno y añade un alumno con nivel PREPARATORIA.
    * Ve a Crear Grupo y genera un grupo tipo CURSO_PREPA.
    * Ve a Asignar Grupo para verificar que los combos se carguen dinámicamente y realiza la asignación.
    * Ve a Capturar Pagos para probar el registro de un concepto y monto.

###Despliegue en Producción
1.	Ambiente Local (Tomcat Standalone)
2.	Genera el archivo distribuible .war ejecutando mvn package o desde Eclipse (Export -> WAR File).
3.	Copia el archivo SistemaAsesorias.war dentro del directorio webapps/ de tu servidor Tomcat local.
4.	Inicia el servicio de Tomcat mediante ./bin/startup.sh (Linux/Mac) o bin/startup.bat (Windows).


### Ambiente en la Nube (Heroku / PaaS)
* Asegúrate de incluir un archivo Procfile en la raíz indicando la ejecución del contenedor web:
    * web: java $JAVA_OPTS -jar target/dependency/webapp-runner.jar target/*.war
* Conecta tu cuenta de Heroku con el repositorio de GitHub y activa el despliegue automático (Automatic Deploys) desde la rama main o development.


## Configuración
* Archivos de Configuración del Producto:
    * src/main/webapp/WEB-INF/web.xml: Descriptor de despliegue web (mapeo de servlets y filtros).
    * pom.xml: Configuración de dependencias Maven y versión del compilador Java.
* Configuración de Requerimientos:
    * Asegúrate de que la variable de entorno JAVA_HOME apunte a la instalación del JDK 17+.


## Uso

### **Manual de Usuario Final**
1.	El usuario final (Personal Recepcionista / Operativo) puede realizar las siguientes acciones desde la navegación principal:
2.	Registrar Alumno: Captura datos personales, escuela de procedencia y nivel educativo del candidato.
3.	Crear Grupo: Define claves y nombres de grupo asociados a la oferta de cursos disponible.
4.	Asignar Grupo: Asocia a los alumnos matriculados con sus respectivos grupos, validando compatibilidades.
5.	Capturar Pagos: Registra cobros parciales o totales asociándolos directamente a la ficha del estudiante.

### **Manual de Administrador**
El administrador del sistema cuenta con acceso preferencial para:
1.	Validar credenciales de acceso al panel principal.
2.	Supervisar la consistencia de los datos en memoria (DataStore).
3.	Monitorear los logs de ejecución del servidor Servlet en console.log para depuración de reglas de negocio.

## Contribución

**¡Las contribuciones son bienvenidas! Sigue estos pasos para colaborar en el proyecto:**

1.	Clonar el repositorio:
2.	Crear una rama para tu funcionalidad/corrección:
3.	Guardar los cambios con Conventional Commits:
4.	Enviar los cambios a tu rama remota:
5.	Crear un Pull Request (PR):


## Roadmap


*  **1era Fase** - 2 meses – creación del código y el entorno, y pruebas de funcionamiento
     * Sem1 – Estructura Base y Entidades – Clase implementadas (Alumno, Tutor, Inscripción, Cliente)
     * Sem2 – Captura de Pago y estado de cuenta – Modulo de pago creado y sigue pendiente el módulo para generar histórico de pagos.
     * Sem3 – Persistencia en Memoria y Módulos de Búsqueda.
     * Sem4 – Estabilización, Pruebas 

* **2da Fase** 
       * Agregar un módulo para obtener la lista de alumnos inscritos en un curso para poder realizar prospectación  
        * Integrar modulo de facturación en caso de ser requerido.
