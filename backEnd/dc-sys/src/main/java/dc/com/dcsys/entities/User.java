package dc.com.dcsys.entities;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "name") private String username;
    @Column(name = "pwd")private String password;
    @Column(name = "email")private String email;
    @Column(name = "phone")private String phone;
    @Column(name = "createdAt") private Date createTime;
    @Column(name = "updatedAt") private Date updateTime;


}
