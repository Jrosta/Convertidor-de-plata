# 💱 Conversor de Monedas en Java

Aplicación de escritorio desarrollada en **Java** que permite convertir monedas en tiempo real utilizando una **API externa**, arquitectura por capas y buenas prácticas de desarrollo.

---

## 🚀 Funcionalidades

✔ Conversión de monedas en tiempo real  
✔ Consumo de API REST con **API Key**  
✔ Deserialización de JSON usando **Gson**  
✔ Interfaz gráfica con **Swing**  
✔ Historial de conversiones en pantalla  
✔ Registro con **fecha y hora (java.time)**  
✔ Guardado automático del historial en archivo  
✔ Botón para limpiar historial  
✔ Uso de variables de entorno para seguridad

---

## 🧠 Tecnologías utilizadas

- Java
- Swing (GUI)
- Gson
- API REST (ExchangeRate API)
- java.time
- Arquitectura en capas (UI / Service / Model)
- Manejo de archivos
- Variables de entorno

---

## 🔐 Seguridad

La API Key **no está en el código**. Esto evita exponer credenciales en GitHub. Se gestiona mediante variable de entorno: EXCHANGE_API_KEY

---


## ▶️ Cómo ejecutar

1. Clonar repositorio
2. Configurar variable de entorno con tu API Key
3. Ejecutar `Main.java`

---

## 🎯 Objetivo del proyecto

Este proyecto fue desarrollado como práctica de:

- Consumo de APIs REST
- Backend básico en Java
- Arquitectura por capas
- Manejo de datos y persistencia
- Buenas prácticas de seguridad

---

## 👨‍💻 Autor

Desarrollado por **[Joaquin R.]** 
Perfil orientado a **Java Backend Development**

