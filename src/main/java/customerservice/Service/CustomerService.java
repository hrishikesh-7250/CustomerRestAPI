package customerservice.Service;

import customerservice.Dto.CustomerRequest;
import customerservice.Entity.Customer;

import java.util.List;

public interface CustomerService {

    Customer createCustomer(CustomerRequest request);
    Customer getCustomer(Long id);
    List<Customer> getAllCustomers();
    Customer updateCustomer(Long id, CustomerRequest request);
    String deleteCustomer(Long id);
}
