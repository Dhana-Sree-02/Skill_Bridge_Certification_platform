package dsa;

public class FenwickTree {

    private double[] bit;
    private int n;

    public FenwickTree(int n) {
        this.n = n;
        bit = new double[n + 1];
    }

    public void update(int index, double value) {
        while (index <= n) {
            bit[index] += value;
            index += index & (-index);
        }
    }

    public double query(int index) {
        double sum = 0;
        while (index > 0) {
            sum += bit[index];
            index -= index & (-index);
        }
        return sum;
    }
}