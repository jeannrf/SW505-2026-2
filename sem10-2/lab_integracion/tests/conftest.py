import os
import sys

import pytest

sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), "..")))

from app.repositorio_pedidos import RepositorioPedidos  # noqa: E402


@pytest.fixture
def repo_memoria():
    repo = RepositorioPedidos(db_path=":memory:")
    yield repo
    repo.cerrar()


@pytest.fixture
def stub_notificador():
    class Stub:
        def enviar_confirmacion(self, cliente, pedido_id):
            pass
    return Stub()
