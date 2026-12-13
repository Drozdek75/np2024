package np.np2024.np2024.services.customer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import np.np2024.np2024.models.Customer;
import np.np2024.np2024.repository.CustomerRepository;

@Service
public class customerService {

    @Autowired
    private CustomerRepository customerRepo;

    public np.np2024.np2024.models.Customer createNewCustomer(Customer customer) {
        String phoneNumber = customer.getTelephoneNumber().replaceAll("\\s+", "");
        customer.setTelephoneNumber(phoneNumber);

        if (customerRepo.existsByTelephoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Il numero di telefono esiste già nel sistema");
        }
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomer() {
        return customerRepo.findAll(Sort.by(Sort.Direction.ASC, "shortName"));
    }

}
