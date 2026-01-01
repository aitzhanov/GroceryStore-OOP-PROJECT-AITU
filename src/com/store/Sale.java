package com.store;

public class Sale {


    private int saleId;
    private Product product;
    private Customer customer;
    private int quantity;


    public Sale() {
        setSaleId (0);
        setProduct (null);
        setCustomer (null);
        setQuantity (0);
    }


    public Sale (int saleId, Product product, Customer customer, int quantity) {
        setSaleId(saleId);
        setProduct(product);
        setCustomer(customer);
        setQuantity(quantity);
    }


    public int getSaleId() {
        return saleId;
    }
    public Product getProduct() {
        return product;
    }
    public Customer getCustomer() {
        return customer;
    }
    public int getQuantity() {
        return quantity;
    }


    public void setSaleId(int saleId) {
        if (saleId <= 0) {
            System.out.println("Warning: Sale ID must be positive. Setting to 0.");
            this.saleId = 0;
        } else {
            this.saleId = saleId;
        }
    }
    public void setProduct(Product product) {
        if (product == null) {
            System.out.println("Warning: Product cannot be null.");
            this.product = null;
        } else {
            this.product = product;
        }
    }
    public void setCustomer(Customer customer) {
        if (customer == null) {
            System.out.println("Warning: Customer cannot be null.");
            this.customer = null;
        } else {
            this.customer = customer;
        }
    }
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            System.out.println("Warning: Quantity must be greater than 0. Setting to 0.");
            this.quantity = 0;
        } else {
            this.quantity = quantity;
        }
    }


    public double calculateTotalPrice () {
        if (product == null) {
            return 0;
        }
        return product.getPrice () * quantity;
    }


    public boolean processSale () {
        if (product == null || customer == null) {
            System.out.println("Warning: Sale cannot be processed. Missing product or customer.");
            return false;
        }

        double total = calculateTotalPrice ();

        if (product.reduceStock (quantity) && customer.canAfford(total)) {
            customer.pay(total);
            return true;
        }
        return false;
    }


    @Override
    public String toString () {
        return "Sale{saleId=" + saleId +
                ", product=" + product.getName() +
                ", customer=" + customer.getName() +
                ", quantity=" + quantity +
                '}';
    }
}