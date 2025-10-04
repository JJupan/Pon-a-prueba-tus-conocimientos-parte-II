package service;

public class Telefono {
    private int codArea;
    private int num;

    public Telefono(int codArea, int num) {
        this.codArea = codArea;
        this.num = num;
    }

    public int getCodArea() {
        return codArea;
    }

    public void setCodArea(int codArea) {
        this.codArea = codArea;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String toString() {
        return "(" + codArea + ") " + num;
    }
}
