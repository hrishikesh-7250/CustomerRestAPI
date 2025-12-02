package customerservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Entity
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    @NotBlank(message = "Customer name is required")
    private String name;

    @Email(message = "EMail is invalid")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Mobile Number required")
    @Size(min = 10,max = 10,message = "Mobile should be required")
    private String mobile;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "State is required")
    private String state;

    public Customer() {
    }

    public Customer(Long id, String name, String email, String mobile, String address, String city, String state) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.address = address;
        this.city = city;
        this.state = state;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank(message = "Customer name is required") String getName() {
        return name;
    }

    public void setName(@NotBlank(message = "Customer name is required") String name) {
        this.name = name;
    }

    public @Email(message = "EMail is invalid") @NotBlank(message = "Email is required") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "EMail is invalid") @NotBlank(message = "Email is required") String email) {
        this.email = email;
    }

    public @NotBlank(message = "Mobile Number required") @Size(min = 10, max = 10, message = "Mobile should be required") String getMobile() {
        return mobile;
    }

    public void setMobile(@NotBlank(message = "Mobile Number required") @Size(min = 10, max = 10, message = "Mobile should be required") String mobile) {
        this.mobile = mobile;
    }

    public @NotBlank(message = "Address is required") String getAddress() {
        return address;
    }

    public void setAddress(@NotBlank(message = "Address is required") String address) {
        this.address = address;
    }

    public @NotBlank(message = "City is required") String getCity() {
        return city;
    }

    public void setCity(@NotBlank(message = "City is required") String city) {
        this.city = city;
    }

    public @NotBlank(message = "State is required") String getState() {
        return state;
    }

    public void setState(@NotBlank(message = "State is required") String state) {
        this.state = state;
    }
}
