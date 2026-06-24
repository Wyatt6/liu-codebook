package top.liuweiming.liu.codebook.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author WyattLau
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "code", indexes = {
        @Index(columnList = "description", unique = true)
})
public class Code {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String description;

    @Column
    private String username;

    @Column
    private String password;

    @Column
    private String secretKey;

    @Column
    private String keyHint;

    @Column
    private Boolean twoFactor;

    @Column
    private String phone;

    @Column
    private String email;

    @Column
    private String thirdParty;

    @Column
    private String address;

    @Column
    private String remark;
}
