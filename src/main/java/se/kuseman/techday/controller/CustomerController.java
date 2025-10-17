package se.kuseman.techday.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.stream.IntStream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api")
@RestController
class CustomerController {

	private static final String[] NAMES = {
	        "John Doe", "Jane Smith", "Alice Brown", "Bob Johnson", "Charlie Davis",
	        "Emily Clark", "Michael Scott", "Dwight Schrute", "Pam Beesly", "Jim Halpert",
	        "Angela Martin", "Stanley Hudson", "Kevin Malone", "Oscar Martinez", "Phyllis Vance",
	        "Ryan Howard", "Kelly Kapoor", "Creed Bratton", "Meredith Palmer", "Toby Flenderson"
	    };

	    private static final String[] EMAILS = {
	        "john@example.com", "jane@example.com", "alice@example.com", "bob@example.com", "charlie@example.com",
	        "emily@example.com", "michael@example.com", "dwight@example.com", "pam@example.com", "jim@example.com",
	        "angela@example.com", "stanley@example.com", "kevin@example.com", "oscar@example.com", "phyllis@example.com",
	        "ryan@example.com", "kelly@example.com", "creed@example.com", "meredith@example.com", "toby@example.com"
	    };

	    private static final String[] ADDRESSES = {
	        "123 Main St", "456 Oak St", "789 Pine St", "101 Maple Ave", "202 Birch Rd",
	        "303 Cedar Ln", "404 Walnut Blvd", "505 Chestnut Dr", "606 Aspen Ct", "707 Redwood Pl",
	        "808 Elm St", "909 Spruce Ave", "111 Magnolia Way", "222 Palm St", "333 Cypress Rd",
	        "444 Willow Ln", "555 Sycamore Blvd", "666 Hickory Dr", "777 Poplar Ct", "888 Fir Pl"
	    };    private final Random random = new Random();

    record CustomerNumbers(List<String> customerNumbers) {
    }

    @PostMapping("/customers/search")
    public CustomerNumbers searchCustomers(@RequestBody Map<String, Object> filter) {
    	int size = 60;//random.nextInt(22);
    	return new CustomerNumbers(IntStream.range(0, size).mapToObj(i -> UUID.randomUUID()).map(Object::toString).toList());
    }

    @GetMapping("/customers/{customerNumbers}")
    public List<Customer> getCustomerData(@PathVariable("customerNumbers") List<String> customerNumbers) {
        List<Customer> customers = new ArrayList<>(customerNumbers.size());

        try {
			Thread.sleep(66);
		} catch (InterruptedException e) {
		}

        for (String customerNumber : customerNumbers) {
            // Randomly generate customer data
            String name = NAMES[random.nextInt(NAMES.length)];
            String email = EMAILS[random.nextInt(EMAILS.length)];
            String address = ADDRESSES[random.nextInt(ADDRESSES.length)];

            // Create a new Customer object and add it to the list
            customers.add(new Customer(customerNumber, name, email, address));
        }

        return customers;
    }
}
