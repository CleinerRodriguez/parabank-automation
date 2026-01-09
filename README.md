# ParaBank Automation – QA Automation Challenge
## Overview
 Este repositorio contiene una solución de automatización robusta para la plataforma ParaBank, desarrollada como parte de un desafío técnico. La solución demuestra habilidades en integración de pruebas de API y    UI, siguiendo estándares de la industria para mantenibilidad y escalabilidad. 

## La solución cubre:
   * API Automation: Flujos de negocio de extremo a extremo (E2E) utilizando Karate DSL. 
   * UI Automation: Automatización de flujos de registro e inicio de sesión utilizando Selenium WebDriver con Java. 
   * Arquitectura: Proyecto multi-módulo en Maven con patrón Page Object Model (POM).

## Project Architecture
El proyecto está estructurado para separar las responsabilidades de API y UI, facilitando la ejecución independiente y el mantenimiento.

```text
parabank-automation
│
├── api-tests (Karate DSL)
│   ├── src/test/java/.../runners/ApiTestRunner.java    # Ejecutor de Karate
│   └── src/test/resources
│       ├── features/customer_financial_flow.feature    # Flujo E2E de la API
│       ├── data/account_data.json                      # Datos de prueba para API
│        
│
├── ui-tests (Selenium + Java)
│   ├── src/test/java/com/parabank/ui
│   │   ├── base/BaseTest.java                          # Configuración de WebDriver
│   │   ├── pages/                                      # Page Object Model (POM)
│   │   │   ├── LoginPage.java
│   │   │   └── RegisterPage.java
│   │   ├── tests/LoginTest.java                        # Scripts de prueba
│   │
│   └── src/test/resources/data/ui_data.json            # Datos de prueba para UI
│
└── pom.xml (Root)
```

## Implementación Técnica. 
### API Automation (Karate DSL)
Se implementó un User Journey completo en un solo archivo .feature para mantener la trazabilidad de los datos dinámicos (como el accountId generado). 
   
   * Validaciones: Se validan esquemas JSON, tipos de datos, códigos de estado HTTP 200 y lógica de negocio (saldos $\ge 0$). 
   
   * Flujo: Creación de cuenta $\rightarrow$ Consulta de cuenta $\rightarrow$ Transferencia $\rightarrow$ Validación de transacciones en el historial.
### UI Automation (Selenium + Java)
Se diseñó un script que cumple con el requisito de ser ejecutable múltiples veces sin intervención manual. 
## Precondiciones y Configuración
Para que las pruebas se ejecuten correctamente, se deben considerar los siguientes puntos basados en los requerimientos del reto:
  * Registro Manual: Se debe haber creado al menos un usuario manualmente en ParaBank para obtener el customerId y la cuenta de fondeo inicial necesaria para las pruebas de API. 
  * Datos de Configuración: Los archivos account_data.json y ui_data.json deben actualizarse con las credenciales y IDs generados durante el registro manual.
  * Idempotencia: El script genera un uniqueUsername utilizando un timestamp (System.currentTimeMillis()), garantizando que cada registro sea único.
## Cómo ejecutar los tests
### Requisitos previos
   * Java 11 o superior. 
   * Maven instalado. 
   * Chrome Browser (configurado para el WebDriver).

### Ejecución total
   Desde la raíz del proyecto:
   ```text
   mvn clean test
```
### Ejecución por módulos
```text
# Para correr solo API
mvn test -pl api-tests

# Para correr solo UI
mvn test -pl ui-tests
```
## Decisiones de Diseño 
  *  Manejo de Sesiones en UI: Tras el registro exitoso, el sistema realiza un logout automático (o forzado vía URL) para validar que el proceso de inicio de sesión (Login) funcione de manera independiente con las credenciales recién creadas. 

  * Validación de Transacciones: En la API, se valida no solo que la transacción exista, sino que el monto, el tipo (Debit/Credit) y el timestamp sean correctos en el historial.
Data-Driven Testing: Todos los datos (nombres, direcciones, contraseñas) se gestionan externamente desde un archivo JSON para desacoplar la lógica del test de los datos. 
