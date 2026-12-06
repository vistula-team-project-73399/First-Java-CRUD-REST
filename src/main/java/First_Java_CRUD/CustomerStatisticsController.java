package First_Java_CRUD;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerStatisticsController {

    private final CustomerRepository repository;

    public CustomerStatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        List<Customer> customers = repository.findAll();
        long uniqueLastNames = customers.stream()
                .map(Customer::getLastName)
                .filter(name -> name != null && !name.isBlank())
                .map(String::toLowerCase)
                .distinct()
                .count();

        return Map.of(
                "totalCustomers", customers.size(),
                "uniqueLastNames", uniqueLastNames,
                "contributorStudentId", "73687"
        );
    }
}