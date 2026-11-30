class Cashier {
    public int n, dis, c = 0;
    Map<Integer, Integer> price = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.dis = discount;
        for (int i = 0; i < products.length; i++)
            price.put(products[i], prices[i]);
    }

    public double getBill(int[] product, int[] amount) {
        c++;
        long bill = 0;
        for (int j = 0; j < product.length; j++)
            bill += price.get(product[j]) * amount[j];
        if (c % n == 0)
            return bill * (100 - dis) / 100.0;
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */