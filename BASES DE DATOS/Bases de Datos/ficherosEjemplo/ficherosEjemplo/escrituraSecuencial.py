# Escritura de un fichero secuencial
clientes = [
    "1. Ana López, Calle A, Madrid\n",
    "2. Carlos Martínez, Calle B, Barcelona\n",
    "3. José Pérez, Calle C, Sevilla\n",
    "4. Laura García, Calle D, Valencia\n"
]

# Escribir los datos en un archivo secuencial
with open('clientes_secuencial.txt', 'w', encoding='utf-8') as f:
    f.writelines(clientes)