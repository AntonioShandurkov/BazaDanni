package bg.antonioshandurkov.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "transport_companies")
public class TransportCompany {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String name;

    @Size(max = 255)
    @Column(length = 255)
    private String address;

    @Size(max = 20)
    @Column(length = 20)
    private String bulstat;

    public TransportCompany() { }

    public TransportCompany(String name, String address, String bulstat) {
        this.name = name;
        this.address = address;
        this.bulstat = bulstat;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getBulstat() { return bulstat; }

    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setBulstat(String bulstat) { this.bulstat = bulstat; }
}
