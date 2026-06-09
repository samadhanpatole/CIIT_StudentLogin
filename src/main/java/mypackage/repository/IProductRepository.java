package mypackage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.model.ProductModel;

public interface IProductRepository extends JpaRepository<ProductModel, Integer> {

}
