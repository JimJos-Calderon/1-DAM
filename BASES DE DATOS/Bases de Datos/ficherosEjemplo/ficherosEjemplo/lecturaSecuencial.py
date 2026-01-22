# Lectura secuencial para encontrar un cliente específico
def encontrar_cliente_secuencial(nombre_buscado):
    with open('clientes_secuencial.txt', 'r', encoding='utf-8') as f:
        for linea in f:
            if nombre_buscado.lower() in linea.lower():
                print(f"Cliente encontrado: {linea.strip()}")
                return
    print("Cliente no encontrado.")

# Buscar "Laura García"
encontrar_cliente_secuencial("Laura García")