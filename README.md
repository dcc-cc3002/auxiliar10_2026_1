# Auxiliar 10: Patrones de Diseño II


Vamos a simular un entrenamiento muy simple con cartas: el jugador tiene una mano de cartas, cada carta hace cierta cantidad de daño, y existe un dummy de entrenamiento que recibe daño cuando se juega una carta.


## Actividad

En el repo hay un modelo base con cartas, una fuente externa de cartas, un dummy de entrenamiento y una batalla simple. A partir de esto, se trabajarán tres patrones:

* **Adapter**
* **Observer**
* **Proxy**

## Problema 1: Adapter

Inicialmente, las cartas vienen desde una API antigua que entrega la información en un formato poco cómodo para nuestro programa.

El sistema no quiere trabajar directamente con ese formato externo, sino con objetos propios del modelo. Para resolver esto, se usará el patrón **Adapter**, adaptando la API antigua a la interfaz que espera nuestro sistema.

## Problema 2: Observer

Luego, la batalla debe poder avisar cuando ocurren eventos importantes, como jugar una carta, hacer daño o derrotar al dummy.

Para esto, se usará el patrón **Observer**. En esta actividad habrá dos observers principales:

* `ConsoleObserver`: se encarga de imprimir los eventos en consola.
* `AchievementObserver`: se encarga de revisar los eventos de daño y desbloquear logros cuando se alcanza cierta cantidad de daño acumulado.

La gracia es que la batalla no sabe si los eventos se imprimen, se usan para logros o se procesan de otra forma. La batalla solo notifica que algo ocurrió, y los observers deciden qué hacer con esa información.

## Problema 3: Proxy

Finalmente, se quiere agregar control sobre las acciones de la batalla sin modificar directamente la clase principal.

Para esto, se usará el patrón **Proxy**. La idea es envolver la batalla real con objetos que tengan la misma interfaz, pero que agreguen comportamiento extra, como validar índices o imprimir cuándo se llama a una acción.

De esta forma, la batalla puede mantenerse enfocada en su lógica principal, mientras que los proxys se encargan de responsabilidades adicionales.



