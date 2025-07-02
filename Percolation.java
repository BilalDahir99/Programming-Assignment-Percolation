import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private final int n;
    private boolean[][] grid;
    private final WeightedQuickUnionUF uf;
    private final WeightedQuickUnionUF ufFull;
    private int openSites;
    private final int virtualTop;
    private final int virtualBottom;


    public Percolation(int n) {
        if (n <= 0) throw new IllegalArgumentException("n must be positive");
        this.n = n;
        grid = new boolean[n][n];
        openSites = 0;
        uf = new WeightedQuickUnionUF(n * n + 2);
        ufFull = new WeightedQuickUnionUF(n * n + 1);
        virtualTop = n * n;
        virtualBottom = n * n + 1;
    }


    public void open(int row, int col) {
        validate(row, col);
        if (!isOpen(row, col)) {
            grid[row - 1][col - 1] = true;
            openSites++;
            int p = xyTo1D(row, col);

            if (row == 1) {
                uf.union(p, virtualTop);
                ufFull.union(p, virtualTop);
            }
            if (row == n) {
                uf.union(p, virtualBottom);
            }
            if (row > 1 && isOpen(row - 1, col)) {
                uf.union(p, xyTo1D(row - 1, col));
                ufFull.union(p, xyTo1D(row - 1, col));
            }
            if (row < n && isOpen(row + 1, col)) {
                uf.union(p, xyTo1D(row + 1, col));
                ufFull.union(p, xyTo1D(row + 1, col));
            }
            if (col > 1 && isOpen(row, col - 1)) {
                uf.union(p, xyTo1D(row, col - 1));
                ufFull.union(p, xyTo1D(row, col - 1));
            }
            if (col < n && isOpen(row, col + 1)) {
                uf.union(p, xyTo1D(row, col + 1));
                ufFull.union(p, xyTo1D(row, col + 1));
            }
        }
    }


    public boolean isOpen(int row, int col) {
        validate(row, col);
        return grid[row - 1][col - 1];
    }


    public boolean isFull(int row, int col) {
        validate(row, col);
        return isOpen(row, col) && ufFull.find(xyTo1D(row, col)) == ufFull.find(virtualTop);
    }


    public int numberOfOpenSites() {
        return openSites;
    }


    public boolean percolates() {
        return uf.find(virtualTop) == uf.find(virtualBottom);
    }


    private void validate(int row, int col) {
        if (row < 1 || row > n || col < 1 || col > n) {
            throw new IllegalArgumentException("row and col must be between 1 and " + n);
        }
    }


    private int xyTo1D(int row, int col) {
        return (row - 1) * n + (col - 1);
    }


    public static void main(String[] args) {
        Percolation perc = new Percolation(3);
        perc.open(1, 1);
        perc.open(2, 1);
        perc.open(3, 1);
        System.out.println("Percolates: " + perc.percolates());
        System.out.println("IsFull(3,1): " + perc.isFull(3, 1));
        System.out.println("Open sites: " + perc.numberOfOpenSites());
        perc.open(3, 3);
        System.out.println("IsFull(3,3): " + perc.isFull(3, 3));
    }
}
