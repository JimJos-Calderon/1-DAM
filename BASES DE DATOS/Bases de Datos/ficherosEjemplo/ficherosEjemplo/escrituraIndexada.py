import struct
import pickle

# Definir el formato del registro: DNI (10s), nombre (20s), puesto (15s), fecha contratación (10s)
formato = '10s20s15s10s'
tamaño_registro = struct.calcsize(formato)

# Datos de empleados
empleados = [
    (b'45678901X', b"Juan", b"Gerente", b"01/01/2020"),
    (b'78901234A', b"Maria", b"Ingeniera", b"15/03/2021"),
    (b'12345678B', b"Pedro", b"Analista", b"20/06/2019")
]

# Crear un índice: DNI -> posición
indice = {}

# Escritura en un fichero binario y creación del índice
with open('empleados_indexado.dat', 'wb') as f:
    for pos, empleado in enumerate(empleados):
        f.write(struct.pack(formato, *empleado))
        indice[empleado[0].decode('utf-8')] = pos

# Guardar el índice en un archivo separado
with open('indice_empleados.pkl', 'wb') as f:
    pickle.dump(indice, f)