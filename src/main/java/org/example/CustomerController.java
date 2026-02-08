package org.example;
import org.example.exception.NotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerDAO customerDAO = new CustomerDAO();


    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    @PostMapping
    public String addCustomer(@RequestBody Customer customer) {
        customerDAO.addCustomer(customer);
        return "Customer added";
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable int id) {
        customerDAO.deleteCustomer(id);
        return "Customer deleted";
    }

    @PutMapping("/{id}")
    public String updateCustomer(
            @PathVariable int id,
            @RequestBody Customer customer
    ) {
        customerDAO.updateCityById(id, customer.getCity());
        return "Customer updated";
    }


    public String updateCustomerCity(
            @PathVariable int id,
            @RequestParam String city
    ) {
        customerDAO.updateCityById(id, city);
        return "Customer updated";
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable int id) {
        return customerDAO.getAllCustomers().stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new NotFoundException("к сожалению, пользователя нет: " + id)
                );
    }

}
