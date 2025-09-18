class SumVarargs {
    int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    public static void main(String[] args) {
        SumVarargs s = new SumVarargs();
        System.out.println("Sum: " + s.sum(1, 2, 3, 4, 5));
    }
}
