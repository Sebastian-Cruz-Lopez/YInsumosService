package com.example.YInsumosService.Controller;

import ch.qos.logback.core.model.Model;
import com.example.YInsumosService.JPA.ResultValidaDatos;
import com.example.YInsumosService.Service.CargaMasivaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/service/carga-masiva")
public class InsumosControllerService {

    @Autowired
    private CargaMasivaService cargaMasivaService;

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<List<ResultValidaDatos>> uploadFile(@RequestParam("archivo") MultipartFile archivo) {
        List<ResultValidaDatos> errores = cargaMasivaService.procesarArchivoExcel(archivo);
        return ResponseEntity.ok(errores);
    }
}
