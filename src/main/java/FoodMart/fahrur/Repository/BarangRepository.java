package FoodMart.fahrur.Repository;

import FoodMart.fahrur.Model.Barang;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarangRepository extends JpaRepository <Barang,Integer> {
}
