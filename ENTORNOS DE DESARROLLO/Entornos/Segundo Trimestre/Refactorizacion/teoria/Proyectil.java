class NormalProjectile extends Proyectil {

    @Override
    float calculateShootDamage() {
        return initialPower * caliber + quality;
    }

}

class IncendiaryProyectil extends Proyectil {

    @Override
    float calculateShootDamage() {
        return initialPower * 8 * caliber + quality;
    }

}

class SilcerProjectile extends Proyectil {

    @Override
    float calculateShootDamage() {
        return initialPower * 20 * caliber + quality;
    }

}

// enum TipoProyectil {NORMAL, INCENDIARIO, PLATA};
public abstract class Proyectil {
    private boolean isUsed = false;
    float caliber = 100; // Calibre de la bala //cambiar el nombre de la variable de c a calibre
    float initialPower = 40;
    // TipoProyectil tipoBala;
    int quality = 10;

    boolean getIsUsed() {
        return isUsed;
    }

    void setUsed() {// tiene que ir junto a esta usado
        isUsed = true;
    }

    abstract float calculateShootDamage();
    // float calculadañodisparo() { //esta mal
    // switch(tipoBala) {
    // case NORMAL: return potenciaInicio * calibre + calidad;
    // case INCENDIARIO: return potenciaInicio * 8 * calibre+calidad;
    // case PLATA: return potenciaInicio * 20 * calibre+calidad;
    // default: return 0;
    // }
    // }

}