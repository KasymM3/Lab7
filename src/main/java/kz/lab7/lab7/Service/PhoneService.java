package kz.lab7.lab7.Service;

import kz.lab7.lab7.Dto.PhoneDto;

import java.util.List;

public interface PhoneService {
    List<PhoneDto> getPhones();
    PhoneDto addPhone(PhoneDto phoneDto);
    PhoneDto getPhone(Long id);
    PhoneDto updatePhone(PhoneDto phoneDto);
    boolean deletePhone(Long id);

}
