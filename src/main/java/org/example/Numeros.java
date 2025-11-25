package org.example;

public class Numeros {

    private int[] ints;

    public Numeros(int[] ints) {
        this.ints = ints;
    }

    public int[] getInts() {
        return ints;
    }

    public void setInts(int[] ints) {
        this.ints = ints;
    }

    // Función iterativa
    public int suma() {
        int total = 0;
        for (int i = 0; i < ints.length; i++) {
            total += ints[i];
        }
        return total;
    }

    // Función recursiva
    public int sumaRecursiva(int position) {
        if (position == 0) {
            return ints[0];
        }
        return ints[position] + sumaRecursiva(position - 1);
    }

    // Función para determinar el máximo elemento recursiva
    public int maxElementRecursivo(int l, int r)
    {
        if (l == r)
            return ints[l];

        int mid = (l + r) / 2;
        int left = maxElementRecursivo(l, mid);
        int right = maxElementRecursivo(mid + 1, r);

        return Math.max(left, right);
    }

    // Función para determinar el máximo elemento iterativa
    public int maxElmenet()
    {
        int max = ints[0];
        for (int i = 0; i < ints.length; i++) {
            if (ints[i] > max) {
                max = ints[i];
            }
        }

        return max;
    }
}
