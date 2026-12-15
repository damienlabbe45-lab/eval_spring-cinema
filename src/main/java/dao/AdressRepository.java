package dao;

import entities.Adress;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AdressRepository extends JpaRepository<Adress,Long> {

    Adress findByAddressId(long id);

    @Transactional
    @Modifying
    void deleteByAddressId(long id);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE adress SET city = :city, street = :street, " +
            "postal_code = :postal_code WHERE address_id = :id")
    void updateAdressById(@Param("id") long id, @Param("city") String city,
                          @Param("street") String street, @Param("postal_code") String postalCode);

    @Transactional
    @Modifying
    @Query(nativeQuery = true, value = "INSERT IGNORE INTO adress(city, street, postal_code) " +
            "VALUES(:city, :street, :postal_code);")
    void insertAdress(@Param("city") String city, @Param("street") String street,
                      @Param("postal_code") String postalCode);

}
