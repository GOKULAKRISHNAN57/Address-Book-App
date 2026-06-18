package AdressBookingSystem_.Service;

import AdressBookingSystem_.DTO.AddressBookDTO;
import AdressBookingSystem_.Model.AddressBookData;

import java.util.List;

public interface IAddressBookService {

    List<AddressBookData> getAddressBookData();

    AddressBookData getAddressBookDataById(int id);

    AddressBookData createAddressBookData(AddressBookDTO dto);

    AddressBookData updateAddressBookData(int id, AddressBookDTO dto);

    void deleteAddressBookData(int id);
}