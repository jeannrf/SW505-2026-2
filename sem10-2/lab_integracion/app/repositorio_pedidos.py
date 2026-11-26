import sqlite3


class RepositorioPedidos:
    def __init__(self, db_path=":memory:"):
        self.db_path = db_path
        self._conn = sqlite3.connect(db_path)
        self._crear_tabla()

    def _crear_tabla(self):
        with self._conn as conn:
            conn.execute("""
                CREATE TABLE IF NOT EXISTS pedidos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    cliente TEXT NOT NULL,
                    total REAL NOT NULL,
                    estado TEXT DEFAULT 'pendiente'
                )
            """)

    def guardar(self, cliente, total):
        with self._conn as conn:
            cursor = conn.execute(
                "INSERT INTO pedidos (cliente, total) VALUES (?, ?)",
                (cliente, total),
            )
            return cursor.lastrowid

    def obtener(self, pedido_id):
        row = self._conn.execute(
            "SELECT id, cliente, total, estado FROM pedidos WHERE id = ?",
            (pedido_id,),
        ).fetchone()
        return row

    def cerrar(self):
        self._conn.close()
