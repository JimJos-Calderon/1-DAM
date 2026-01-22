package objetos;

public class EncuentraCaracteres {
    // Encuentra caracteres uso de indexOf y lastIndexOf

    public static void main(String[] args) {
        String ezequiel = "El camino del hombre recto está por todos lados rodeado por las injusticias de los"
                + " égoistas y la tirania de los hombres malos. Bendito sea aquel pastor que en nombre"
                + " de la caridad y de la buena voluntad saque a los debiles del Valle de la Oscuridad"
                + " porque es el autentico guardian de su hermano y el descubridor de los niños perdidos."
                + " Y os aseguro que vendre a castigar con gran venganza y furiosa colera a aquellos"
                + " que pretendan envenenar y destruir a mis hermanos, y tu sabras que mi nombre es"
                + " Yave cuando caiga mi venganza sobre ti.";

        int pos = ezequiel.indexOf("c");
        System.out.println("Encontrado en: " + pos);
        int ultPos = ezequiel.lastIndexOf("c");
        System.out.println("Encontrado en (final): " + ultPos);
    }

}
