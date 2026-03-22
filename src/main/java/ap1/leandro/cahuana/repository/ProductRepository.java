package ap1.leandro.cahuana.repository;

import ap1.leandro.cahuana.model.Product;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends ReactiveCrudRepository<Product, String>{
    
}
