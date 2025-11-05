package kz.lab7.lab7.ServiceImpl;

import kz.lab7.lab7.Dto.PhoneDto;
import kz.lab7.lab7.Entity.Phone;
import kz.lab7.lab7.Repository.PhoneRepository;
import kz.lab7.lab7.Service.PhoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PhoneServiceImpl implements PhoneService {
    private final PhoneRepository phoneRepository;

    private PhoneDto toDto(Phone phone){
        PhoneDto phoneDto= PhoneDto.builder()
                .id(phone.getId())
                .brand(phone.getBrand())
                .model(phone.getModel())
                .year(phone.getYear())
                .price(phone.getPrice())
                .build();
        return  phoneDto;
    }

    private Phone toEntity(PhoneDto phoneDto){
        Phone phone = new Phone();
        phone.setId(phoneDto.getId());
        phone.setBrand(phoneDto.getBrand());
        phone.setModel(phoneDto.getModel());
        phone.setYear(phoneDto.getYear());
        phone.setPrice(phoneDto.getPrice());
        return phone;
    }


    @Override
    public List<PhoneDto> getPhones() {
        List<Phone> phoneList = phoneRepository.findAll();
        List<PhoneDto> phoneDtoList = new ArrayList<>();

        phoneList.forEach(phone -> {
            PhoneDto phoneDto = toDto(phone);
            phoneDtoList.add(phoneDto);
        });
        return phoneDtoList;
    }

    @Override
    public PhoneDto addPhone(PhoneDto phoneDto) {
        Phone phone = toEntity(phoneDto);

        Phone created = phoneRepository.save(phone);
        PhoneDto phoneDto1 = toDto(created);
        return phoneDto1;
    }

    @Override
    public PhoneDto getPhone(Long id) {
        Phone phone = phoneRepository.findById(id).orElse(null);
        if(Objects.isNull(phone)){
            return null;
        }
        PhoneDto phoneDto = toDto(phone);
        return phoneDto;
    }

    @Override
    public PhoneDto updatePhone( PhoneDto phoneDto) {
        Phone phone = toEntity(phoneDto);
        Phone newPhone = phoneRepository.save(phone);
        PhoneDto phoneDto1 = toDto(newPhone);
        return phoneDto1;
    }

    @Override
    public boolean deletePhone(Long id) {
        PhoneDto phoneDto = getPhone(id);
        if(Objects.isNull(phoneDto)){
            return false;
        }
        phoneRepository.deleteById(id);
        return true;
    }
}
