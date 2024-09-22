package com.fitPass.demo.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.fitPass.demo.model.dto.UserDTO;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="type", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("USER")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String email;


    @Column(nullable = false)
    private String password;


    @Column()
    private String name;

    @Column()
    private String surname;


    @Column(nullable = false)
    private LocalDate createdAt;

    @Column()
    private String phoneNumber;

    @Column()
    private LocalDate birthday;

    @Column()
    private String address;

    @Column()
    private String city;

    @Column()
    private String zipCode;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "image_id", referencedColumnName = "id")
    private Image image;

    @OneToMany(mappedBy = "user" , fetch = FetchType.LAZY , cascade = CascadeType.MERGE)
    private Set<Manages> manages = new HashSet<Manages>();

    @OneToMany(mappedBy = "wentBy" , fetch = FetchType.LAZY , cascade = CascadeType.MERGE)
    private Set<Exercise> exercises = new HashSet<Exercise>();

    @OneToMany(mappedBy = "madeBy" , fetch = FetchType.LAZY , cascade = CascadeType.MERGE)
    private Set<Review> reviews = new HashSet<Review>();


    public String getRole() {
        DiscriminatorValue discriminator = this.getClass().getAnnotation(DiscriminatorValue.class);
        return discriminator != null ? discriminator.value() : "UNKNOWN";
    }

    public User(UserDTO userDTO) {
        this.id = userDTO.getId();
        this.email = userDTO.getEmail();
        this.password = userDTO.getPassword();
        this.name = userDTO.getName();
        this.surname = userDTO.getSurname();
        this.phoneNumber = userDTO.getPhoneNumber();
        this.birthday = userDTO.getBirthday();
        this.address = userDTO.getAddress();
        this.city = userDTO.getCity();
        this.zipCode = userDTO.getZipCode();
    }
}
