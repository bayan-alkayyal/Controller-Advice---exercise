package com.example.Home.Service.System.Repository;

import com.example.Home.Service.System.Model.Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProviderRepository extends JpaRepository<Provider,Integer> {

    Provider findProviderById(Integer id);

    @Query("select p from Provider p where p.isAvailable=true and p.categoryId=?1")
    List<Provider> getAvailableProviderByCategory(Integer categoryId);

    @Query("select p from Provider p where p.pricePerHour<=?2 and p.categoryId=?1")
    List<Provider> getProvidersByPrice(Integer categoryId , Double pricePerHour);

    @Query("select p from Provider p where p.categoryId = ?1 order by p.pricePerHour asc")
    List<Provider> sortProvidersByPriceAsc(Integer categoryId);


}
