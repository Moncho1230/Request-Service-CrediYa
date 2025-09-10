package co.com.pragma.r2dbc.state.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.UUID;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table("states")
public class StateEntity {
    @Id
    @Column("id")
    private UUID id;
    @Column("name")
    private String name;
    @Column("description")
    private String description;

}