package dsa;

public class SegmentTree {

    private double[] treeSum;
    private double[] treeMax;
    private int n;

    public SegmentTree(double[] arr) {
        if (arr == null || arr.length == 0) {
            n = 0;
            treeSum = new double[0];
            treeMax = new double[0];
            return;
        }
        n = arr.length;
        treeSum = new double[4 * n];
        treeMax = new double[4 * n];
        build(arr, 1, 0, n - 1);
    }

    private void build(double[] arr, int node, int start, int end) {
        if (start == end) {
            treeSum[node] = arr[start];
            treeMax[node] = arr[start];
        } else {
            int mid = (start + end) / 2;
            build(arr, node * 2, start, mid);
            build(arr, node * 2 + 1, mid + 1, end);
            treeSum[node] = treeSum[node * 2] + treeSum[node * 2 + 1];
            treeMax[node] = Math.max(treeMax[node * 2], treeMax[node * 2 + 1]);
        }
    }

    public void update(int index, double val) {
        if (n > 0) {
            update(1, 0, n - 1, index, val);
        }
    }

    private void update(int node, int start, int end, int index, double val) {
        if (start == end) {
            treeSum[node] = val;
            treeMax[node] = val;
        } else {
            int mid = (start + end) / 2;
            if (index <= mid) {
                update(node * 2, start, mid, index, val);
            } else {
                update(node * 2 + 1, mid + 1, end, index, val);
            }
            treeSum[node] = treeSum[node * 2] + treeSum[node * 2 + 1];
            treeMax[node] = Math.max(treeMax[node * 2], treeMax[node * 2 + 1]);
        }
    }

    public double querySum(int left, int right) {
        if (n == 0 || left > right || left < 0 || right >= n) {
            return 0;
        }
        return querySum(1, 0, n - 1, left, right);
    }

    private double querySum(int node, int start, int end, int left, int right) {
        if (right < start || end < left) {
            return 0;
        }
        if (left <= start && end <= right) {
            return treeSum[node];
        }
        int mid = (start + end) / 2;
        double p1 = querySum(node * 2, start, mid, left, right);
        double p2 = querySum(node * 2 + 1, mid + 1, end, left, right);
        return p1 + p2;
    }

    public double queryMax(int left, int right) {
        if (n == 0 || left > right || left < 0 || right >= n) {
            return 0;
        }
        return queryMax(1, 0, n - 1, left, right);
    }

    private double queryMax(int node, int start, int end, int left, int right) {
        if (right < start || end < left) {
            return -Double.MAX_VALUE;
        }
        if (left <= start && end <= right) {
            return treeMax[node];
        }
        int mid = (start + end) / 2;
        double p1 = queryMax(node * 2, start, mid, left, right);
        double p2 = queryMax(node * 2 + 1, mid + 1, end, left, right);
        return Math.max(p1, p2);
    }

    public double getTotalSum() {
        return n > 0 ? treeSum[1] : 0;
    }

    public double getMax() {
        return n > 0 ? treeMax[1] : 0;
    }
}