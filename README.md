# 🎟️ RegistroParticipante

<div align="center">

**[🇺🇸 English](#-english) · [🇪🇸 Español](#-español)**

</div>

---

<a name="-english"></a>
# 🇺🇸 English

> A console-based Java application that registers event participants, validates access by age, and automatically assigns ticket type and wristband color.

---

## 📋 Description

**RegistroParticipante** is a Java console application that streamlines participant registration for events. It collects basic participant data, checks age-based access eligibility, and automatically assigns a ticket type with its corresponding wristband color.

---

## ✨ Features

| Feature | Details |
|---|---|
| 📝 **Name Registration** | Captures and displays the name in uppercase |
| 🎂 **Age Validation** | Determines whether the participant can access the event |
| 🎫 **Ticket Types** | 4 categories, each with a unique wristband color |
| 📊 **Detailed Summary** | Displays all participant data at the end |

---

## 🎫 Ticket Types & Wristbands

```
┌─────────────────────────┬──────────────────┐
│       Ticket Type       │  Wristband Color │
├─────────────────────────┼──────────────────┤
│  1. General Admission   │  🔵 Blue         │
│  2. Student             │  🟢 Green        │
│  3. VIP                 │  🟡 Gold         │
│  4. Senior Citizen      │  ⚪ Silver       │
└─────────────────────────┴──────────────────┘
```

---

## 🔐 Access Rules by Age

- **Under 18** → ❌ Access denied
- **18 to 60** → ✅ Access granted (adult)
- **Over 60** → ✅ Access granted (senior citizen)

---

## 🚀 How to Run

### Requirements
- Java JDK 8 or higher
- Terminal / CMD

### Steps

```bash
# 1. Compile the file
javac RegistroParticipante.java

# 2. Run the program
java RegistroParticipante
```

---

## 💻 Usage Example

```
Enter participant name: Juan Pérez
Enter participant age: 25

Ticket types:
1. General Admission
2. Student
3. VIP
4. Senior Citizen
Select ticket type (1-4): 3

----Participant Registration----
Name: JUAN PÉREZ
Age: 25
Ticket type: 3
Registration successful!

--- SUMMARY ---
Name: JUAN PÉREZ
Character count: 10
First letter: J
Age: 25
Ticket type: VIP
Wristband color: Gold
Access: Access granted. Participant is an adult.
```

---

## 📁 Project Structure

```
RegistroParticipante/
│
├── RegistroParticipante.java     # Main source code
├── RegistroParticipante.class    # Compiled bytecode
└── README.md                     # Documentation
```

---

## 🛠️ Technologies Used

- **Java** — Main language
- **Scanner** — Console input handling
- **Switch / If-Else** — Validation and assignment logic

---

## 👨‍💻 Author

Developed as a Java programming exercise — control structures, String handling, and console input.

---

> *"Every participant matters — register them right."* 🎪

---
---

<a name="-español"></a>
# 🇪🇸 Español

> Aplicación de consola en Java que registra participantes en eventos, valida el acceso por edad y asigna automáticamente el tipo de entrada y color de pulsera.

---

## 📋 Descripción

**RegistroParticipante** es una aplicación de consola en Java que permite registrar participantes en un evento de manera rápida y organizada. El sistema solicita datos básicos del participante, verifica su elegibilidad de acceso según la edad, y asigna automáticamente el tipo de entrada con su respectivo color de pulsera.

---

## ✨ Funcionalidades

| Función | Detalle |
|---|---|
| 📝 **Registro de nombre** | Captura y muestra el nombre en mayúsculas |
| 🎂 **Validación por edad** | Determina si el participante puede acceder al evento |
| 🎫 **Tipos de entrada** | 4 categorías con pulseras de colores distintos |
| 📊 **Resumen detallado** | Muestra todos los datos del participante al finalizar |

---

## 🎫 Tipos de Entrada y Pulseras

```
┌─────────────────────────┬──────────────────┐
│     Tipo de Entrada     │  Color Pulsera   │
├─────────────────────────┼──────────────────┤
│  1. Entrada General     │  🔵 Azul         │
│  2. Estudiante          │  🟢 Verde        │
│  3. Entrada VIP         │  🟡 Dorado       │
│  4. Adulto Mayor        │  ⚪ Plata        │
└─────────────────────────┴──────────────────┘
```

---

## 🔐 Reglas de Acceso por Edad

- **Menor de 18 años** → ❌ Acceso denegado
- **18 a 60 años** → ✅ Acceso permitido (mayor de edad)
- **Mayor de 60 años** → ✅ Acceso permitido (adulto mayor)

---

## 🚀 Cómo Ejecutar

### Requisitos
- Java JDK 8 o superior instalado
- Terminal / CMD

### Pasos

```bash
# 1. Compilar el archivo
javac RegistroParticipante.java

# 2. Ejecutar el programa
java RegistroParticipante
```

---

## 💻 Ejemplo de Uso

```
Ingrese el nombre del participante: Juan Pérez
Ingrese la edad del participante: 25

Tipos de entrada:
1. Entrada General
2. Estudiante
3. Entrada VIP
4. Entrada Adulto Mayor
Seleccione el tipo de entrada (1-4): 3

----Registro del Participante----
Nombre: JUAN PÉREZ
Edad: 25
Tipo de entrada: 3
¡Registro exitoso!

--- RESUMEN ---
Nombre: JUAN PÉREZ
Cantidad de caracteres: 10
Primera letra: J
Edad: 25
Tipo de entrada: Entrada VIP
Color de pulsera: Dorado
Acceso: Acceso permitido. El participante es mayor de edad.
```

---

## 📁 Estructura del Proyecto

```
RegistroParticipante/
│
├── RegistroParticipante.java     # Código fuente principal
├── RegistroParticipante.class    # Bytecode compilado
└── README.md                     # Documentación
```

---

## 🛠️ Tecnologías Usadas

- **Java** — Lenguaje principal
- **Scanner** — Entrada de datos por consola
- **Switch / If-Else** — Lógica de validación y asignación

---

## 👨‍💻 Autor

Desarrollado como práctica de programación en Java — estructuras de control, manejo de Strings y entrada por consola.

---

> *"Cada participante importa — regístralo bien."* 🎪


Código revisado y optimizado con asistencia de Claude (claude.ai) — Anthropic, 2025.
