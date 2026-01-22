interface DispositivoImpresor {
    void imprimir();
}

interface DispositivoEscaneador {
    

    void escanear();
}

class Impresora implements DispositivoImpresor,DispositivoEscaneador {

    @Override
    public void escanear() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'escanear'");
    }

    @Override
    public void imprimir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'imprimir'");
    }

}
