# Laboratorio: Pruebas unitarias – Documentación de casos

Ejecución: `pytest tests/ --html=reporte_completo.html --self-contained-html --cov=calculadora --cov-report=html`
Resultado: **10 pruebas, 10 aprobadas**. Cobertura de `calculadora.py`: **100 %** (ver `htmlcov/index.html`).

| Campo | CP-001 | CP-002 | CP-003 | CP-004 | CP-005 |
|---|---|---|---|---|---|
| Tipo | Camino normal | Valor límite | Excepción | Entrada inválida | Parametrizada |
| Descripción | Sumar dos enteros positivos | Verificar edad exactamente en el límite (18 y 17) | Dividir por cero debe lanzar ValueError | Edad negativa debe lanzar ValueError | Sumar varios pares de números |
| Precondición | Ninguna | Ninguna | Ninguna | Ninguna | Ninguna |
| Datos de entrada | a=2, b=3 | edad=18 / edad=17 | a=10, b=0 | edad=-5 | (1,1), (-1,1), (0,0), (100,200) |
| Resultado esperado | 5 | True / False | ValueError "No se puede dividir por cero" | ValueError "La edad no puede ser negativa" | 2, 0, 0, 300 |
| Resultado actual | 5 | True / False | ValueError con el mensaje esperado | ValueError con el mensaje esperado | 2, 0, 0, 300 |
| Estado | Aprobado | Aprobado | Aprobado | Aprobado | Aprobado (4/4) |
| Test | `test_sumar_positivos` | `test_mayor_edad_limite_inferior`, `test_menor_edad_limite_superior` | `test_dividir_por_cero` | `test_edad_negativa` | `test_sumar_parametrizado` |

Nota: con solo los casos del enunciado la cobertura daba 90 %, porque faltaba la línea 12 (`return a / b`, la división normal). Para cubrirla se agregó `test_dividir_normal` (10 / 4 = 2.5) dentro del camino normal.

## Respuesta breve
Si se elimina `test_edad_negativa`, queda sin cubrir la **línea 19** de `calculadora.py`: `raise ValueError("La edad no puede ser negativa")`.
Lo comprobé ejecutando `pytest tests/ -k "not edad_negativa" --cov=calculadora --cov-report=term-missing`. La cobertura baja de 100 % a 90 % y el reporte muestra `Missing: 19`.
Ningún otro test envía una edad menor que 0, así que esa rama nunca se ejecuta y en `htmlcov` aparece en rojo.
