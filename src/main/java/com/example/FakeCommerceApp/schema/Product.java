//In this class spring data jpa will create automatically a table using our variables

package com.example.FakeCommerceApp.schema;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.web.ErrorResponse;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "products")
@SQLDelete(sql = "UPDATE products SET deleted_at = CURRENT_TIMESTAMP WHERE id = ?")
@SQLRestriction("deleted_at IS NULL")
public class Product extends BaseEntity{
    // primary key
     @Column(nullable = false) //make the colum not null means without value cant insert data
    private String title;
     @Column(columnDefinition = "text") // change the datatype varchar to text so we can write more
    private String description;
//     @Column(nullable = true)
//    private String image;
    @Column(nullable = false)
    private BigDecimal price;
    private String rating;

    @ManyToOne(fetch = FetchType.LAZY) //it can be read as many products can have one category
    //FetchTpye.LAZY is tells that after load all the page then load things
    @JoinColumn(name = "categoryId",nullable = false)
    private Category category;

}
