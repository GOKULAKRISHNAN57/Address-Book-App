package AdressBookingSystem_.Repository;

import AdressBookingSystem_.Model.AddressBookData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressBookRepository
        extends JpaRepository<AddressBookData, Integer> {
}