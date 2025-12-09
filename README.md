# 🍽️ Sistema Comedor UNSCH

## ¿Qué es?

**ComedorUNSCH** es un sistema de gestión de ventas para el comedor universitario de la Universidad Nacional de San Cristóbal de Huamanga. Permite a estudiantes comprar servicios de alimentación (desayuno, almuerzo, cena, pases semanales) a través de una interfaz gráfica intuitiva, y a administradores registrar ventas presenciales y generar reportes diarios.

**En pocas palabras:** Una solución digital completa para vender comidas universitarias sin dependencia de servidores externos. Almacenamiento local, transaccional, seguro.

---

## 🚀 Instalación

### Requisitos previos

- **Java Development Kit (JDK) 11+** (probado con JDK 24)
  - Descarga desde [oracle.com](https://www.oracle.com/java/technologies/downloads/) o usa una distribución libre como OpenJDK

### Pasos de instalación

1. **Clona o descarga el proyecto:**
   ```bash
   git clone <repo-url>
   cd ComedorUNSCH
   ```

2. **Compila el proyecto:**
   ```powershell
   # Windows (PowerShell)
   & 'C:\Program Files\Java\jdk-24\bin\javac.exe' -d bin src\comedorunsch\*.java
   ```
   
   ```bash
   # Linux/macOS
   javac -d bin src/comedorunsch/*.java
   ```

3. **Verifica la carpeta bin/:**
   - Se creará automáticamente si no existe.
   - Contendrá las clases compiladas.

---

## 📖 Cómo usar

### Ejecutar la aplicación

```powershell
# Windows (PowerShell)
& 'C:\Program Files\Java\jdk-24\bin\java.exe' -cp bin comedorunsch.GUI
```

```bash
# Linux/macOS
java -cp bin comedorunsch.GUI
```

### Flujo de usuario

#### 👨‍🎓 **Modo Estudiante**
1. Selecciona **"Estudiante"** en la pantalla de inicio.
2. Ingresa tu **código universitario** (8 dígitos).
3. (Opcional) Escribe tu nombre; si no, se registra automáticamente.
4. Elige un servicio:
   - **Desayuno** (S/ 0.50)
   - **Almuerzo** (S/ 1.50)
   - **Cena** (S/ 1.00)
   - **Pase Semanal** (S/ 10.00)
5. Haz clic en **"Comprar"**.
6. **Visualiza y opcionalmente imprime tu ticket** (con QR incluido).

**Límites:**
- Un servicio por tipo y por día (ej: no puedes comprar 2 desayunos el mismo día).
- Un pase semanal máximo por semana.

#### 🔐 **Modo Administrador**
1. Selecciona **"Administrador"** en la pantalla de inicio.
2. Ingresa credenciales (usuarios predefinidos):
   - **Usuario:** zenit | **Contraseña:** tr201104
   - **Usuario:** templar | **Contraseña:** 123abc
   - **Usuario:** goku | **Contraseña:** papitaconhuevo
3. Accede al menú:
   - **Registrar Venta Presencial:** Ingresa código, nombre, servicio y medio de pago (Efectivo/Yape).
   - **Generar Reporte del Día:** Visualiza resumen de ventas del día (cantidad y total por servicio).

---

## 📦 Dependencias

**El proyecto NO tiene dependencias externas.** Usa únicamente:
- **Java Swing** (incluido en JDK): Para la interfaz gráfica.
- **Java I/O y NIO:** Para almacenamiento en CSV.
- **Java Time API:** Para fechas y horas.

**No requiere:**
- Bases de datos externas (SQL Server, MySQL, etc.).
- Servidores de aplicación.
- Librerías de terceros.

---

## 📁 Estructura del proyecto

```
ComedorUNSCH/
├── README.md                    # Este archivo
├── .gitignore                   # Archivos a ignorar en Git
├── build.xml                    # Configuración NetBeans (opcional)
├── manifest.mf                  # Metadatos del JAR (opcional)
│
├── src/comedorunsch/            # Código fuente principal
│   ├── GUI.java                 # Interfaz gráfica (Swing)
│   ├── SistemaComedor.java      # Punto de entrada consola (legacy)
│   ├── Administrador.java       # Lógica de administrador
│   ├── Estudiante.java          # Modelo de estudiante
│   ├── MenuComedor.java         # Modelo de menú/servicio
│   ├── Pago.java                # Modelo de pago
│   ├── Ticket.java              # Generación de tickets
│   ├── Venta.java               # Modelo de venta
│   ├── LocalStorage.java        # Persistencia en CSV (sin JDBC)
│   ├── RegistroCompras.java     # Control de compras diarias
│   ├── Reporte.java             # Generación de reportes
│   ├── QRGenerator.java         # Generación de códigos QR
│   ├── Usuario.java             # Clase base (no usada actualmente)
│   └── ConexionBD.java          # OBSOLETO (marcado Deprecated)
│
├── bin/                         # Clases compiladas (generado al compilar)
│   └── comedorunsch/
│       ├── GUI.class
│       └── ... (otros .class)
│
├── data/                        # Almacenamiento local (generado al ejecutar)
│   ├── students.csv             # Registro de estudiantes
│   ├── tickets.csv              # Historial de tickets vendidos
│   ├── ventas.csv               # Registro de ventas
│   ├── registro_compras.csv     # Control de compras diarias
│   └── pases_semanal.csv        # Pases semanales activos
│
├── nbproject/                   # Configuración NetBeans (opcional)
│
└── test/                        # Pruebas (vacío, listo para agregar)
```

### Descripción de archivos clave

| Archivo | Propósito |
|---|---|
| GUI.java | Punto de entrada principal; interfaz gráfica completa (Swing) |
| LocalStorage.java | Gestor de persistencia en CSV; todas las operaciones de lectura/escritura |
| Ticket.java | Generación de tickets con datos de venta |
| RegistroCompras.java | Control de límites diarios por estudiante |
| Reporte.java | Generación de reportes diarios |
| SistemaComedor.java | Interfaz consola (legacy; usa GUI.java en su lugar) |
| ConexionBD.java | Obsoleto; antiguo acceso a SQL Server (no se usa) |

---

## 💾 Almacenamiento de datos

### Archivos CSV

La carpeta `data/` se crea automáticamente al ejecutar. Contiene 5 archivos CSV:

**students.csv:** Registro de estudiantes
```
codigo,nombre,dni,correo
27220111,zeus,,
27110211,pepe,,
```

**tickets.csv:** Historial de compras (incluyendo pases)
```
id,codigo,tipo,precio,fecha,hora,medio,canal,usuario,qr
1,27220111,Almuerzo,1.5,2025-12-08,19:43:59,Yape,Digital,Compra Digital,TICKET|27220111|...
```

**registro_compras.csv:** Control de compras diarias (evita duplicados)
```
codigo,fecha,tipo
27220111,2025-12-08,Almuerzo
```

**pases_semanal.csv:** Pases semanales activos
```
codigo,fecha_compra,fecha_inicio,fecha_fin,id_ticket,qr,estado
27220111,2025-12-08,2025-12-08,2025-12-15,1,PASE|...,Vigente
```

**ventas.csv:** Índice de transacciones
```
id_ticket
1
2
```

### Resetear datos

Para limpiar todo el almacenamiento:

```powershell
# Windows PowerShell
Remove-Item -Recurse -Force data
```

```bash
# Linux/macOS
rm -rf data
```

Al ejecutar nuevamente, se recrearán los CSV vacíos automáticamente.

---

## 🎨 Características principales

- **Interfaz gráfica moderna:** Login interactivo, formularios amigables, navegación por pestañas.
- **Tickets visuales:** Con QR en ASCII art y opción de imprimir directamente.
- **Almacenamiento local:** CSV en carpeta `data/` (sin servidor externo, sin JDBC).
- **Validación inteligente:** 
  - Límites de 1 servicio por tipo y por día.
  - Pases semanales con fechas de vigencia.
  - Código de 8 dígitos requerido.
- **Sin dependencias externas:** Solo Java Swing (incluido en JDK).

---

## 🔄 Flujo de datos

```
Interfaz Gráfica (GUI.java)
    ↓
Lógica de negocio (Estudiante, MenuComedor, Ticket)
    ↓
LocalStorage (Lee/escribe CSV)
    ↓
Archivos CSV en data/
```

Sin intermediarios: el almacenamiento es directo en archivos de texto para máxima portabilidad.

---

## 🔧 Cambios desde versiones anteriores

### De SQL Server a CSV
- **Antes:** Conexión JDBC a SQL Server (requería servidor externo).
- **Ahora:** LocalStorage.java usa archivos CSV en data/ (portátil, sin dependencias).
- ConexionBD.java fue marcada como obsoleta (@Deprecated).

### Interfaz de usuario
- **Antes:** Consola en SistemaComedor.java.
- **Ahora:** GUI gráfica en GUI.java con pantallas elegantes y tickets visuales.

---

## 🎯 Mejoras futuras (roadmap)

- [ ] Migrar a SQLite para mejor rendimiento (opcional).
- [ ] Generar QR real (imagen PNG).
- [ ] Exportar reportes a PDF o Excel.
- [ ] Autenticación con código de barras/RFID.
- [ ] Módulo de inventario de alimentos.
- [ ] Pruebas unitarias completas.
- [ ] API REST para integraciones.

---

## 📝 Notas técnicas

- **Lenguaje:** Java 11+ (JDK 24 probado)
- **GUI:** Swing (incluido en JDK, sin dependencias)
- **Persistencia:** CSV + Java NIO (sin ORM)
- **Thread-safety:** Métodos synchronized en LocalStorage
- **Encoding:** UTF-8 para caracteres especiales

---

## 🤝 Contribuir

Para reportar bugs o proponer mejoras, crea un issue o pull request.

---

## ✨ Información

- **Desarrollo:** YASSER RAMIREZ: yesramirez684@gmail.com
- **Última actualización:** 8 de diciembre de 2025
- **Licencia:** Uso universitario

---

**¿Preguntas?** Revisa el código en `src/comedorunsch/` o consulta la sección de Cómo usar.
