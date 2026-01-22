package Libros;

public class Novela extends Libro {
    /* Atributo tipo que sera un enum */


    enum tipo {
        HISTORICA, ROMANTICA, POLICIACA, REALISTA, CIENCIAFICCION, AVENTURAS
    }

    private tipo tipoNovela;

    /* Constructor */
    public Novela(String titulo, String autor, tipo name) {
        super(titulo, autor);
        this.tipoNovela = name;
    }

    /* Getter Setter */
    public tipo getTipoNovela() {
        return tipoNovela;
    }

    public void setTipoNovela(tipo tipoNovela) {
        this.tipoNovela = tipoNovela;
    }

    /* ToString */
    @Override
    public String toString() {
        return "Novela [tipoNovela=" + tipoNovela + ", titulo=" + titulo + ", autor=" + autor + ", precio=" + precio
                + "]";
    }

    

    

    
}
