import struct

# Definir el formato del registro: ID (int), nombre (20s), precio (float), stock (bool)
# 'i' = int, '20s' = cadena de 20 bytes, 'f' = float, '?' = bool
formato = 'i20sfi'
tamaño_registro = struct.calcsize(formato)

# Datos de productos
productos = [
    (123, b"Laptop", 1000.0, True),
    (456, b"Mouse", 25.0, False),
    (789, b"Teclado", 50.0, True)
]

# Escritura en un fichero binario de acceso directo
with open('productos_directo.dat', 'wb') as f:
    for producto in productos:
        # Asegurarse de que el nombre tiene exactamente 20 bytes
        nombre_padded = producto[1].ljust(20, b' ')
        f.write(struct.pack(formato, producto[0], nombre_padded, producto[2], producto[3]))