
package edu.icet.controller;

import edu.icet.dto.Customer;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
@CrossOrigin
@Slf4j
public class CustomerController {

    private final CustomerService service;

    @PostMapping("/save")
    public Customer save(@RequestBody Customer dto) {
        String time = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        log.info("SAVE | TIME: {} | DETAILS: {}", time, dto);
        return service.saveCustomer(dto);
    }

    @GetMapping("/get-all")
    public List<Customer> getAll() {
        return service.getAllCustomers();
    }

    @GetMapping("/get-by-id/{id}")
    public Customer getById(@PathVariable Integer id) {
        return service.getCustomerById(id);
    }

    @PutMapping("/update")
    public Customer update(@RequestBody Customer dto) {
        return service.updateCustomer(dto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteCustomer(id);
    }
}
