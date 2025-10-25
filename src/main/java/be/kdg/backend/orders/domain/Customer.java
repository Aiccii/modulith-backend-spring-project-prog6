package be.kdg.backend.orders.domain;

public class Customer {

    private CustomerId id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Address address;
    private CustomerType customerType;

    // for new customers (REGISTERED)
    public Customer(CustomerId id, String firstName, String lastName, String email, String password, Address address) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.address = address;
        this.customerType = CustomerType.REGISTERED;
    }

    // for guest customers
    public Customer(CustomerId id, String firstName, String lastName, String email, Address address) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = null;
        this.address = address;
        this.customerType = CustomerType.GUEST;
    }

    // for restoring from persistence
    public Customer(CustomerId id, String firstName, String lastName, String email, String password, Address address, CustomerType customerType) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.address = address;
        this.customerType = customerType;
    }

    public void updateProfile(String firstName, String lastName, String email) {
        if (firstName != null && !firstName.trim().isEmpty()) {
            this.firstName = firstName;
        }
        if (lastName != null && !lastName.trim().isEmpty()) {
            this.lastName = lastName;
        }
        if (email != null && !email.trim().isEmpty()) {
            this.email = email;
        }
    }

    public void updateAddress(Address address) {
        if (address != null) {
            this.address = address;
        }
    }

    public void updatePassword(String password) {
        if (customerType == CustomerType.GUEST) {
            throw new IllegalStateException("Cannot set password for guest customers");
        }
        if (password != null && !password.trim().isEmpty()) {
            this.password = password;
        }
    }


    public CustomerId getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Address getAddress() {
        return address;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }
}
