package springmvc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springmvc.dao.ProductDao;
import springmvc.model.Product;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductDao dao;

    public void save(Product p){
        dao.save(p);
    }

    public List<Product> getAll(){
        return dao.getAll();
    }
    public void update(Product p){
        dao.update(p);
    }
    public void delete(int id){
        dao.delete(id);
    }
}
