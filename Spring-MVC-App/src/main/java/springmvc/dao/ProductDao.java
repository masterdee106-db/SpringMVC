package springmvc.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import springmvc.model.Product;

import java.util.List;

@Repository
public class ProductDao {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public void save(Product p){
        String insertQuery="INSERT INTO product(brand, productName, productPrice, stock) values(?,?,?,?)";
        jdbcTemplate.update(insertQuery,
                p.getBrand(),
                p.getProductName(),
                p.getProductPrice(),
                p.getStock());
    }

    public List<Product> getAll(){
        String getQuery="SELECT * FROM product";
        return jdbcTemplate.query(getQuery, new BeanPropertyRowMapper<>(Product.class));
    }

    public void update(Product p){
        String updateQuery="UPDATE product SET brand=?, productName=?, productPrice=?, stock=? WHERE productId=?";
        jdbcTemplate.update(updateQuery,
                p.getBrand(),
                p.getProductName(),
                p.getProductPrice(),
                p.getStock(),
                p.getProductId());
    }
    public void delete(int id){

        String deleteQuery="DELETE FROM product WHERE productId=?";

        jdbcTemplate.update(deleteQuery,id);
    }
}

