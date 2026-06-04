package ra.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;
import ra.demo.model.entity.Product;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    boolean findByCategory_CateId(String categoryCateId);

    @Query("select p from Product p where p.category.cateId=:cateId")
    List<Product> getProductByCategory(@RequestParam("cateId")String cateId);
}
