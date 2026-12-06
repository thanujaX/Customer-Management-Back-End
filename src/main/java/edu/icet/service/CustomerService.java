
package edu.icet.service;

import edu.icet.dto.Customer;
import java.util.List;

public interface CustomerService {

    Customer saveCustomer(Customer customer);

    List<Customer> getAllCustomers();

    Customer getCustomerById(Integer id);

    Customer updateCustomer(Customer customer);

    void deleteCustomer(Integer id);
}
