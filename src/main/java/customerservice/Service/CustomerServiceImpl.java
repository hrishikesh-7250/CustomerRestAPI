package customerservice.Service;

import customerservice.Dto.CustomerRequest;
import customerservice.Entity.Customer;
import customerservice.Repository.CustomerRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    private static final Logger log = LoggerFactory.getLogger(CustomerServiceImpl.class);
    @Override
    public Customer createCustomer(CustomerRequest request) {

        // Check duplicate using Java 8 Optional
        customerRepository.findByEmail(request.getEmail()).ifPresent(c -> {
            log.error("Duplicate customer found with email: {}", request.getEmail());
            throw new RuntimeException("Duplicate Customer EMAIL-ID");
        });

        // Create Customer object without Builder
        Customer c = new Customer();
        c.setName(request.getName());
        c.setEmail(request.getEmail());
        c.setMobile(request.getMobile());
        c.setAddress(request.getAddress());
        c.setCity(request.getCity());
        c.setState(request.getState());


        log.info("Customer Created: {}", request.getName());

        return customerRepository.save(c);
    }


    @Override
    public Customer getCustomer(Long id) {
        log.info("Fetching customer with id {}", id);
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    @Override
    public List<Customer> getAllCustomers() {
        log.info("Fetching all customers");
        return customerRepository.findAll();
    }

    @Override
    public Customer updateCustomer(Long id, CustomerRequest request) {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));

        existingCustomer.setName(request.getName());
        existingCustomer.setEmail(request.getEmail());
        existingCustomer.setMobile(request.getMobile());
        existingCustomer.setAddress(request.getAddress());
        existingCustomer.setCity(request.getCity());
        existingCustomer.setState(request.getState());


        log.info("Customer Updated: {}", id);
        return customerRepository.save(existingCustomer);
    }

    @Override
    public String deleteCustomer(Long id) {
        Customer customer = getCustomer(id);
        customerRepository.delete(customer);
        log.warn("Customer deleted with id: {}", id);
        return "Customer Deleted Successfully!";
    }
}
