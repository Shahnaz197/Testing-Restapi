package bookstore.service;

import bookstore.dto.Customer;
import bookstore.exception.CustomerNotFoundException;
import bookstore.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class CustomerService {
    private static final Map<Long, Customer> customers = new HashMap<>();
    private static final AtomicLong counter = new AtomicLong();

    static {
       
        long id = counter.incrementAndGet();
        customers.put(id, new Customer(id, "John Doe", "john@example.com", "password123"));
        
        id = counter.incrementAndGet();
        customers.put(id, new Customer(id, "Jane Smith", "jane@example.com", "password456"));
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }

    public Customer getCustomerById(Long id) {
        Customer customer = customers.get(id);
        if (customer == null) {
            throw new CustomerNotFoundException(id);
        }
        return customer;
    }

    public Customer addCustomer(Customer customer) {
        if (customer.getName() == null || customer.getName().isEmpty()) {
            throw new InvalidInputException("Customer name cannot be empty");
        }
        if (customer.getEmail() == null || customer.getEmail().isEmpty()) {
            throw new InvalidInputException("Customer email cannot be empty");
        }
        long id = counter.incrementAndGet();
        customer.setId(id);
        customers.put(id, customer);
        return customer;
    }

    public Customer updateCustomer(Long id, Customer customer) {
        if (!customers.containsKey(id)) {
            throw new CustomerNotFoundException(id);
        }
        if (customer.getName() == null || customer.getName().isEmpty()) {
            throw new InvalidInputException("Customer name cannot be empty");
        }
        if (customer.getEmail() == null || customer.getEmail().isEmpty()) {
            throw new InvalidInputException("Customer email cannot be empty");
        }
        customer.setId(id);
        customers.put(id, customer);
        return customer;
    }

    public void deleteCustomer(Long id) {
        if (!customers.containsKey(id)) {
            throw new CustomerNotFoundException(id);
        }
        customers.remove(id);
    }
}