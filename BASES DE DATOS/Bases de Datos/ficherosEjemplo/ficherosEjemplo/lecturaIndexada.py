import struct
import pickle

# Definir el formato del registro: DNI (10s), nombre (20s), puesto (15s), fecha contratación (10s)
formato = '10s20s15s10s'
tamaño_registro = struct.calcsize(formato)


# Función para leer un empleado por su DNI usando el índice
def leer_empleado_por_dni(dni_buscado):
    # Cargar el índice
    with open('indice_empleados.pkl', 'rb') as f:
        indice = pickle.load(f)
    
    pos = indice.get(dni_buscado)
    print(pos)
    if pos is None:
        print("Empleado no encontrado.")
        return
    
    with open('empleados_indexado.dat', 'rb') as f:
        f.seek(pos * tamaño_registro)
        datos = f.read(tamaño_registro)
        dni, nombre, puesto, fecha = struct.unpack(formato, datos)
        dni = dni.decode('utf-8').strip()
        nombre = nombre.decode('utf-8').strip()
        puesto = puesto.decode('utf-8').strip()
        fecha = fecha.decode('utf-8').strip()
        print(f"Empleado encontrado: DNI={dni}, Nombre={nombre}, Puesto={puesto}, FechaContratación={fecha}")

# Buscar un empleado por DNI
leer_empleado_por_dni("12345678B")