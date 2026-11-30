class Cashier { 
    int n, discount, customerCount = 0;
    HashMap<Integer, Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i = 0; i < products.length; i++) map.put(products[i], prices[i]);
    }
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double total = 0;
        for(int i = 0; i < product.length; i++) {
            int price = map.get(product[i]);
            total += price * amount[i];
        }
        if(customerCount % n == 0) total = total * (100 - discount) / 100;
        return total;
    }
}