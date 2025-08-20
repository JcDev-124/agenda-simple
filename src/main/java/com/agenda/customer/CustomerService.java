package com.agenda.customer;

import com.agenda.exceptions.CustomerNotFoundException;
import com.agenda.exceptions.CustomerAlreadyExistsException;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer saveCustomer(Customer customer) {
        // Verifica se já existe um cliente com o mesmo documento
        if (customerRepository.existsById(customer.getDocument())) {
            throw new CustomerAlreadyExistsException(customer.getDocument());
        }
        
        return customerRepository.save(customer);
    }

    public Customer getCustomerByDocument(String document) {
        return customerRepository.findById(document)
                .orElseThrow(() -> new CustomerNotFoundException(document));
    }
}
