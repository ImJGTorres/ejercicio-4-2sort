# Ejercicio 4 – 2^Sort (Codeforces 1692G)

Este repositorio contiene dos soluciones al problema [2^Sort - Codeforces 1692G](https://codeforces.com/problemset/problem/1692/G) de la plataforma Codeforces.

## 🧠 Enunciado Resumido

Dado un arreglo de longitud `n` y un entero `k`, se debe encontrar cuántos subarreglos contiguos de longitud `k+1` cumplen con la siguiente propiedad:

Si se multiplican sus elementos por potencias sucesivas de 2, es decir:  
`2^0 * a[i], 2^1 * a[i+1], ..., 2^k * a[i+k]`,  
entonces la secuencia resultante debe estar estrictamente en orden creciente.

**Entrada:**
- Un número `t` (número de casos de prueba)
- Para cada caso de prueba:
  - Dos enteros `n` y `k` (tamaño del arreglo y número de desigualdades)
  - Un arreglo de `n` enteros positivos

**Salida:**
- Por cada caso de prueba, un entero: la cantidad de índices que cumplen con la propiedad descrita.

## 🚀 Soluciones Implementadas

### ✅ Solución Cándida

- **Enfoque:** Doble bucle que verifica para cada subarreglo de tamaño `k+1` si se cumple la propiedad.
- **Complejidad:** `O(n * k)`
- **Ventaja:** Fácil de entender y verificar.
- **Desventaja:** Puede volverse lenta con valores grandes de `n` y `k`.

### ⚡ Solución Óptima

- **Enfoque:** Recorre el arreglo una sola vez llevando un contador acumulado de comparaciones válidas consecutivas.
- **Complejidad:** `O(n)`
- **Ventaja:** Eficiente incluso con grandes volúmenes de datos.
- **Desventaja:** Requiere un poco más de lógica para entenderla inicialmente.

## 🧪 Ejemplo de Entrada
2   
4 2      
20 22 19 84   
5 1   
9 5 3 2 1

## ➡️Salida esperada
2         
3

## ⚙️ Tecnologías utilizadas

- *Apache NetBeans IDE*: 23  ![NetBeans](https://img.shields.io/badge/Apache_NetBeans-23-orange.svg)
- *Java Development Kit (JDK)*: 21  ![Java](https://img.shields.io/badge/Java-21-blue.svg)
- *Lenguaje*: Java
