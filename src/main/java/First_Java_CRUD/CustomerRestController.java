package First_Java_CRUD;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

    private final CustomerRepository repository;

    public CustomerRestController(CustomerRepository repository) {
        this.repository = repository;
    }

    // GET /api/customers  и  GET /api/customers?name=John
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers(@RequestParam(required = false) String name) {
        if (name != null && !name.isBlank()) {
            return ResponseEntity.ok(
                    repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name)
            );
        }
        return ResponseEntity.ok(repository.findAll());
    }

    // GET /api/customers/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = repository.findById(id);
        return customer.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/customers
    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        if (customer.getFirstName() == null || customer.getFirstName().isBlank()
                || customer.getLastName() == null || customer.getLastName().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Customer saved = repository.save(new Customer(customer.getFirstName(), customer.getLastName()));
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/customers/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer updatedData) {
        if (updatedData.getFirstName() == null || updatedData.getFirstName().isBlank()
                || updatedData.getLastName() == null || updatedData.getLastName().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        return repository.findById(id)
                .map(existingCustomer -> {
                    existingCustomer.setFirstName(updatedData.getFirstName());
                    existingCustomer.setLastName(updatedData.getLastName());
                    Customer saved = repository.save(existingCustomer);
                    return ResponseEntity.ok(saved);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE /api/customers/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}