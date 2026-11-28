# DS.3E2--Ejercicio-5-Generador-de-Enemigos-para-Videojuego-de-Accion

Explicación y Razonamiento de la Solución
En este ejercicio, el videojuego de disparos necesita generar dinámicamente diferentes tipos de enemigos con sus propios atributos (salud, daño de ataque y velocidad) y activar su comportamiento táctico inicial sin recurrir a estructuras condicionales en el código principal. Para resolver esta necesidad, apliqué el patrón Factory Method.

El razonamiento de la solución fue el siguiente:

 La interfaz (Enemigo): Define el contrato común que incluye los métodos para consultar los atributos del enemigo, mostrar su información e iniciar su comportamiento táctico. De esta forma, el sistema maneja cualquier enemigo mediante una misma abstracción.
Los productos concretos (SoldadoRaso y DronCombate): Implementan la interfaz fijando sus atributos iniciales específicos (salud, daño y velocidad) dentro de sus constructores y definiendo la lógica de su comportamiento táctico inicial.
El Creador Abstracto (CreadorEnemigo): Contiene el método abstracto crearEnemigo y el método aparecerEnemigo. Este último llama al método de fábrica para instanciar el enemigo, muestra sus atributos y ejecuta automáticamente su rutina táctica inicial.
Las factorías concretas (CreadorSoldadoRaso y CreadorDronCombate): Sobrescriben el método de fábrica para instanciar el tipo de enemigo adecuado.

De esta manera, la asignación de atributos y la configuración inicial de los comportamientos quedan encapsuladas dentro de las clases concretas, cumpliendo con la restricción de evitar condicionales en el código cliente.

<img width="928" height="657" alt="image" src="https://github.com/user-attachments/assets/257afeac-ae95-4cde-bb7e-bb2f1fb4ce92" />
