package kz.lab7.lab7.Controller;

import kz.lab7.lab7.Dto.PhoneDto;
import kz.lab7.lab7.Service.PhoneService;
import kz.lab7.lab7.ServiceImpl.PhoneServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/phones/")
public class PhoneController {
    private final PhoneServiceImpl phoneService;

    @GetMapping("/")
    public ResponseEntity<?> getPhones(){
        List<PhoneDto> phoneDtoList=  phoneService.getPhones();
        if(Objects.isNull(phoneDtoList)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(phoneDtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPhone(@PathVariable Long id){
        PhoneDto phoneDto= phoneService.getPhone(id);
        if (Objects.isNull(phoneDto)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(phoneDto);
    }

    @PostMapping("/")
    public ResponseEntity<?> addPhone(@RequestBody PhoneDto phoneDto){
       PhoneDto phoneDto1 =  phoneService.addPhone(phoneDto);

        return ResponseEntity.ok(phoneDto1);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePhone(@RequestBody PhoneDto phoneDto){
        if(Objects.isNull(phoneDto)){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        PhoneDto phoneDto1 = phoneService.updatePhone(phoneDto);

        return  ResponseEntity.ok(phoneDto1);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePhone(@PathVariable Long id){
        boolean result =  phoneService.deletePhone(id);
        if(!result){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
