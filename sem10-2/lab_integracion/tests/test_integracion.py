import pytest

from app.repositorio_pedidos import RepositorioPedidos
from app.servicio_pedidos import ServicioPedidos


class StubNotificador:
    def enviar_confirmacion(self, cliente, pedido_id):
        pass


def test_integracion_con_stub_crea_pedido():
    repo = RepositorioPedidos(db_path=":memory:")
    servicio = ServicioPedidos(repo, StubNotificador())
    pedido_id = servicio.crear_pedido("Ana", 150.0)
    repo.cerrar()
    assert isinstance(pedido_id, int)
    assert pedido_id > 0


def test_integracion_con_mock_notificador(mocker, repo_memoria):
    mock_notif = mocker.MagicMock()
    servicio = ServicioPedidos(repo_memoria, mock_notif)

    pedido_id = servicio.crear_pedido("Luis", 200.0)

    mock_notif.enviar_confirmacion.assert_called_once_with("Luis", pedido_id)


def test_integracion_bd_real_persiste_datos(stub_notificador):
    repo = RepositorioPedidos(db_path=":memory:")
    servicio = ServicioPedidos(repo, stub_notificador)

    pedido_id = servicio.crear_pedido("María", 300.0)
    fila = repo.obtener(pedido_id)
    repo.cerrar()

    assert fila is not None
    assert fila[1] == "María"
    assert fila[2] == 300.0
    assert fila[3] == "pendiente"


def test_integracion_bd_temporal_persiste_entre_conexiones(tmp_path):
    db_file = tmp_path / "test_pedidos.db"
    repo = RepositorioPedidos(db_path=str(db_file))
    servicio = ServicioPedidos(repo, StubNotificador())

    pedido_id = servicio.crear_pedido("Pedro", 50.0)
    repo.cerrar()

    repo2 = RepositorioPedidos(db_path=str(db_file))
    fila = repo2.obtener(pedido_id)
    repo2.cerrar()
    assert fila[1] == "Pedro"


def test_integracion_error_no_persiste_ni_notifica(mocker):
    mock_repo = mocker.MagicMock()
    mock_notif = mocker.MagicMock()
    servicio = ServicioPedidos(mock_repo, mock_notif)

    with pytest.raises(ValueError, match="El total debe ser mayor a cero"):
        servicio.crear_pedido("Error", 0)

    mock_repo.guardar.assert_not_called()
    mock_notif.enviar_confirmacion.assert_not_called()
