package com.example;

public class CustomerRepositoryImpl implements CustomerRepository {
    @Override
    public Customer findCustomerById(int id) {
        // Simulating a customer lookup
        return new Customer(id, "Customer #" + id);
    }
}
