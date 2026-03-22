package ap1.leandro.cahuana.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table(name = "product")
public class Product {
    
    @Id
    @Column(value = "id")
    private Long id;

    @Column(value = "name_product")
    private String nameProduct;

    @Column(value = "description_product")
    private String descriptionProduct;

    @Column(value = "supplier_id")
    private String supplierId;

    @Column(value = "amount")
    private Long amount;

    @Column(value = "price")
    private Double price;

    @Column(value = "category")
    private String category;

    @Column(value = "status")
    private Boolean status;
}
