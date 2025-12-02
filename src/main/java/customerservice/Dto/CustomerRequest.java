package customerservice.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public class CustomerRequest {

    @NotBlank
    private String name;


    @Email
    private String email;


    @Size(min = 10, max = 10)
    private String mobile;


    private String address;


    private String city;


    private String state;

    public CustomerRequest() {
    }

    public CustomerRequest(String name, String email, String mobile, String address, String city, String state) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.address = address;
        this.city = city;
        this.state = state;
    }

    public @NotBlank String getName() {
        return name;
    }

    public void setName(@NotBlank String name) {
        this.name = name;
    }

    public @Email String getEmail() {
        return email;
    }

    public void setEmail(@Email String email) {
        this.email = email;
    }

    public @Size(min = 10, max = 10) String getMobile() {
        return mobile;
    }

    public void setMobile(@Size(min = 10, max = 10) String mobile) {
        this.mobile = mobile;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
