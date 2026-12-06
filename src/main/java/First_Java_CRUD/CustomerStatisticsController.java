package First_Java_CRUD;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        return Map.of(
                "totalCustomers", repository.count(),
                "contributorStudentId", "73687"
        );
    }
    
}