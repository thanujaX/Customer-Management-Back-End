
package edu.icet.service.impl;

import edu.icet.dto.Customer;
import edu.icet.entity.CustomerEntity;
import edu.icet.repository.CustomerRepository;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    public Customer saveCustomer(Customer customer) {
        CustomerEntity entity = modelMapper.map(customer, CustomerEntity.class);
        entity.setId(null);
        CustomerEntity savedEntity = repository.save(entity);
        return modelMapper.map(savedEntity, Customer.class);
    }

    @Override
    public List<Customer> getAllCustomers() {
        Iterable<CustomerEntity> all = repository.findAll();
        List<Customer> customerList = new ArrayList<>();

        all.forEach(entity -> {
            customerList.add(modelMapper.map(entity, Customer.class));
        });

        return customerList;
    }

    @Override
    public Customer getCustomerById(Integer id) {
        CustomerEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found"));

        return modelMapper.map(entity, Customer.class);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        if (customer.getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Customer ID is required");
        }

        CustomerEntity entity = repository.findById(customer.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found"));

        entity.setName(customer.getName());
        entity.setAddress(customer.getAddress());

        CustomerEntity updatedEntity = repository.save(entity);

        return modelMapper.map(updatedEntity, Customer.class);
    }

    @Override
    public void deleteCustomer(Integer id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Customer not found");
        }

        repository.deleteById(id);
    }
}
