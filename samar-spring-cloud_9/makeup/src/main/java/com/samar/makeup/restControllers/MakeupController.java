package com.samar.makeup.restControllers;


import com.samar.makeup.dto.APIResponseDto;
import com.samar.makeup.dto.MakeupDto;
import com.samar.makeup.service.MakeupService;
import lombok.AllArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/makeups")
@AllArgsConstructor
public class MakeupController {

    private MakeupService makeupService;

    @GetMapping("/{id}")
    public ResponseEntity<APIResponseDto> getMakeupById(@PathVariable("id") Long idMakeup) {
        return new ResponseEntity<>(makeupService.getMakeupById(idMakeup), HttpStatus.OK);
    }
}
