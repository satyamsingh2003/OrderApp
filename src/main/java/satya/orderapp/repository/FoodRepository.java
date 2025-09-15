package satya.orderapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import satya.orderapp.entity.Food;

public interface FoodRepository extends JpaRepository<Food, Integer> {

}
