# Java Condicionales — Mercería Mayorista

Ejercicio de práctica en Java (`ProyectoMerceria.java`) para trabajar lectura por consola con `Scanner` y estructuras condicionales (`if` / `else if` / `else`) aplicadas a reglas de venta y envío.

## Reglas evaluadas
- **Cantidad menor o igual a 0:** indica que la cantidad no es válida.
- **Menos de 5 paquetes (1 a 4):** informa que no se permiten ventas minoristas.
- **Entre 5 y 15 paquetes (inclusive):** el costo de envío es de 10 USD.
- **Más de 15 paquetes:** el envío no tiene costo.

## Casos de prueba sugeridos
- Entrada inválida: `0`, `-2`
- Venta minorista rechazada: `1`, `4`
- Envío de 10 USD: `5`, `10`, `15`
- Envío gratis: `16`, `25`

## Limitaciones actuales
- Si se ingresa texto o caracteres no enteros al pedir la cantidad, el programa lanza excepción porque aún no hay manejo de errores de entrada.
