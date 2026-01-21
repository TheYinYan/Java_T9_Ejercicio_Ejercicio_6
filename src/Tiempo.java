public class Tiempo {
    protected int segundos;

    public Tiempo(int horas, int minutos, int segundos) {
        this.segundos = (horas * 3600) + (minutos * 60) + segundos;
    }

    public Tiempo(int segundos) {
        this.segundos = segundos;
    }

    public int getHoras() {
        return segundos / 3600;
    }

    public int getMinutos() {
        return (segundos % 3600) / 60;
    }

    public int getSegundos() {
        return segundos % 60;
    }

    @Override
    public String toString() {
        if (getSegundos() < 0) {
            return "-("+Math.abs(getHoras()) + "h " + Math.abs(getMinutos()) + "m " + Math.abs(getSegundos()) + "s"+")";

        }
        return getHoras() + "h " + getMinutos() + "m " + getSegundos() + "s";
    }

    public int suma(int s1) {
        return this.segundos + s1;
    }

    public int resta(int s1) {
        return this.segundos - s1;
    }
}
