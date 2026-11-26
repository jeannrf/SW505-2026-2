# Laboratorio: Pruebas de integración – Documentación de casos

Ejecución: `pytest tests/ --html=reporte_completo_integracion.html --self-contained-html --cov=app --cov-report=html`
Resultado: **5 pruebas, 5 aprobadas**. Cobertura de `app/`: 90 % (ver `htmlcov/index.html`). `servicio_pedidos.py` y `repositorio_pedidos.py` están al 100 %. `notificador.py` está al 0 % porque es el servicio externo real y en todas las pruebas se reemplaza por un stub o un mock, tal como pide el enunciado.

| Campo | CI-001 | CI-002 | CI-003 | CI-004 | CI-005 |
|---|---|---|---|---|---|
| Tipo | Stub | Mock | BD real | BD temporal | Integración con error |
| Componentes integrados | ServicioPedidos + StubNotificador | ServicioPedidos + MockNotificador | ServicioPedidos + RepositorioPedidos (SQLite) | RepositorioPedidos + SQLite (archivo temporal) | ServicioPedidos + RepositorioPedidos |
| Descripción | Crear un pedido válido y verificar que retorna un ID | Verificar que el notificador recibe exactamente (cliente, pedido_id) | Crear un pedido y recuperarlo de la BD | Verificar que el registro persiste entre conexiones | Un total inválido no debe llegar al repositorio ni al notificador |
| Precondición | Repositorio con BD en memoria | Repositorio con BD en memoria | BD SQLite en memoria con tabla `pedidos` | Archivo de BD creado por `tmp_path` | Mock del repositorio y mock del notificador |
| Datos de entrada | cliente="Ana", total=150.0 | cliente="Luis", total=200.0 | cliente="María", total=300.0 | cliente="Pedro", total=50.0 | total=0 |
| Resultado esperado | Entero > 0 | `enviar_confirmacion` llamado una vez con ("Luis", id) | Registro con cliente="María", total=300.0, estado="pendiente" | Al reabrir, el registro sigue existiendo | ValueError; `guardar` y `enviar_confirmacion` NO llamados |
| Resultado actual | ID = 1 | Llamado 1 vez con ("Luis", 1) | ("María", 300.0, "pendiente") | cliente="Pedro" recuperado | ValueError; ninguno de los dos fue llamado |
| Estado | Aprobado | Aprobado | Aprobado | Aprobado | Aprobado |

Nota técnica: con `":memory:"`, SQLite crea una BD vacía en cada conexión nueva. Por eso `RepositorioPedidos` mantiene una sola conexión abierta y tiene un método `cerrar()`. Con el código tal cual del enunciado (abrir una conexión nueva en cada método), CI-003 falla con "no such table".

## Respuesta breve
CI-002 (mock) verifica la **interacción**: que el servicio llame al notificador una vez y con los argumentos correctos (el contrato entre componentes).
No detecta errores de persistencia, porque no revisa qué se guardó.
CI-003 (BD real) verifica que los datos **realmente se guardan y se recuperan**: SQL, esquema, tipos y el valor por defecto `estado='pendiente'`.
Un mock no puede detectar esos errores porque no ejecuta SQL.
A su vez, CI-003 usa un stub y no detectaría que el notificador se llamó con un ID equivocado o que no se llamó.
En la ejecución, ambos pasaron. CI-002 confirmó `assert_called_once_with("Luis", 1)` y CI-003 recuperó la fila `("María", 300.0, "pendiente")`.
Por eso los dos tipos de prueba se complementan.
