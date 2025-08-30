package com.example.YInsumosService.Service;

import com.example.YInsumosService.JPA.Cargo;
import com.example.YInsumosService.JPA.Contrato;
import com.example.YInsumosService.JPA.Kardex;
import com.example.YInsumosService.JPA.NodoComercial;
import com.example.YInsumosService.JPA.NodoEntrega;
import com.example.YInsumosService.JPA.NodoRecepcion;
import com.example.YInsumosService.JPA.ResultValidaDatos;
import com.example.YInsumosService.JPA.Tarifa;
import com.example.YInsumosService.JPA.Usuario;
import com.example.YInsumosService.JPA.ZonaTarifaria;
import com.example.YInsumosService.Respository.CargoRepository;
import com.example.YInsumosService.Respository.ContratoRepository;
import com.example.YInsumosService.Respository.KardexRepository;
import com.example.YInsumosService.Respository.NodoComercialRepository;
import com.example.YInsumosService.Respository.NodoEntregaRepository;
import com.example.YInsumosService.Respository.NodoRecepcionRepository;
import com.example.YInsumosService.Respository.TarifaRepository;
import com.example.YInsumosService.Respository.UsuarioRepository;
import com.example.YInsumosService.Respository.ZonaTarifariaRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.ArrayList;
import java.io.InputStream;
import java.util.Iterator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import static com.example.YInsumosService.JPA.ExcelUtils.*;

@Service
public class CargaMasivaService {

    @Autowired
    private CargoRepository cargoRepository;
    @Autowired
    private ContratoRepository contratoRepository;
    @Autowired
    private KardexRepository kardexRepository;
    @Autowired
    private NodoComercialRepository nodoComercialRepository;
    @Autowired
    private NodoEntregaRepository nodoEntregaRepository;
    @Autowired
    private NodoRecepcionRepository nodoRecepcionRepository;
    @Autowired
    private TarifaRepository tarifaRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ZonaTarifariaRepository zonaTarifariaRepository;

    public CargaMasivaService(UsuarioRepository usuarioRepository,
            ContratoRepository contratoRepository,
            ZonaTarifariaRepository zonaTarifariaRepository,
            NodoComercialRepository nodoComercialRepository,
            NodoRecepcionRepository nodoRecepcionRepository,
            NodoEntregaRepository nodoEntregaRepository,
            TarifaRepository tarifaRepository,
            CargoRepository cargoRepository,
            KardexRepository kardexRepository) {
        this.usuarioRepository = usuarioRepository;
        this.contratoRepository = contratoRepository;
        this.zonaTarifariaRepository = zonaTarifariaRepository;
        this.nodoComercialRepository = nodoComercialRepository;
        this.nodoRecepcionRepository = nodoRecepcionRepository;
        this.nodoEntregaRepository = nodoEntregaRepository;
        this.tarifaRepository = tarifaRepository;
        this.cargoRepository = cargoRepository;
        this.kardexRepository = kardexRepository;
    }

    @Transactional
    public List<ResultValidaDatos> procesarArchivoExcel(MultipartFile archivo) {
        List<ResultValidaDatos> listaErrores = new ArrayList<>();

        try (InputStream inputStream = archivo.getInputStream(); Workbook workbook = new XSSFWorkbook(inputStream)) {

            Sheet hoja = workbook.getSheetAt(0);
            Iterator<Row> filas = hoja.iterator();
            boolean primeraFila = true;
            int numeroFila = 0;
            int contadorFlush = 0;

            while (filas.hasNext()) {
                Row fila = filas.next();
                numeroFila++;

                if (primeraFila) { // Saltar encabezado
                    primeraFila = false;
                    continue;
                }

                try {
                    // -------------------------
                    // 1. Usuario
                    // -------------------------
                    String nombreUsuario = getStringValue(fila.getCell(2));
                    if (nombreUsuario == null || nombreUsuario.isEmpty()) {
                        listaErrores.add(new ResultValidaDatos(numeroFila, "", "Usuario vacío"));
                        continue;
                    }

                    Usuario usuario = usuarioRepository.findByNombreUsuario(nombreUsuario)
                            .orElseGet(() -> {
                                Usuario u = new Usuario();
                                u.setNombreUsuario(nombreUsuario);
                                return usuarioRepository.save(u);
                            });

                    // -------------------------
                    // 2. Contrato
                    // -------------------------
                    String numeroContrato = getStringValue(fila.getCell(1));
                    if (numeroContrato == null || numeroContrato.isEmpty()) {
                        listaErrores.add(new ResultValidaDatos(numeroFila, nombreUsuario, "Contrato vacío"));
                        continue;
                    }

                    Contrato contrato = contratoRepository.findByNumeroContrato(numeroContrato)
                            .orElseGet(() -> {
                                Contrato c = new Contrato();
                                c.setNumeroContrato(numeroContrato);
                                c.setUsuario(usuario);
                                return contratoRepository.save(c);
                            });

                    // -------------------------
                    // 3. Zonas
                    // -------------------------
                    String zonaInyeccion = getStringValue(fila.getCell(7));
                    String zonaExtraccion = getStringValue(fila.getCell(8));

                    ZonaTarifaria zonaIn = zonaTarifariaRepository.findByNombreZona(zonaInyeccion)
                            .orElseGet(() -> zonaTarifariaRepository.save(new ZonaTarifaria(zonaInyeccion)));

                    ZonaTarifaria zonaOut = zonaTarifariaRepository.findByNombreZona(zonaExtraccion)
                            .orElseGet(() -> zonaTarifariaRepository.save(new ZonaTarifaria(zonaExtraccion)));

                    // -------------------------
                    // 4. Nodos Comerciales
                    // -------------------------
                    String codigoNodoRecep = getStringValue(fila.getCell(3));
                    String descNodoRecep = getStringValue(fila.getCell(4));
                    NodoComercial nodoRecep = nodoComercialRepository.findByCodigoNodo(codigoNodoRecep)
                            .orElseGet(() -> nodoComercialRepository.save(new NodoComercial(codigoNodoRecep, descNodoRecep)));

                    String codigoNodoEnt = getStringValue(fila.getCell(5));
                    String descNodoEnt = getStringValue(fila.getCell(6));
                    NodoComercial nodoEnt = nodoComercialRepository.findByCodigoNodo(codigoNodoEnt)
                            .orElseGet(() -> nodoComercialRepository.save(new NodoComercial(codigoNodoEnt, descNodoEnt)));

                    // -------------------------
                    // 5. Nodo Recepción / Entrega
                    // -------------------------
                    NodoRecepcion nodoR = nodoRecepcionRepository
                            .findByNodoComercialAndZonaTarifaria(nodoRecep, zonaIn)
                            .orElseGet(() -> nodoRecepcionRepository.save(new NodoRecepcion(nodoRecep, zonaIn)));

                    NodoEntrega nodoE = nodoEntregaRepository
                            .findByNodoComercialAndZonaTarifaria(nodoEnt, zonaOut)
                            .orElseGet(() -> nodoEntregaRepository.save(new NodoEntrega(nodoEnt, zonaOut)));

                    // -------------------------
                    // 6. Tarifa
                    // -------------------------
                    Double tarifaExceso = getDoubleValue(fila.getCell(14));
                    Double tarifaInterrumpible = getDoubleValue(fila.getCell(15));
                    Tarifa tarifa = new Tarifa();
                    tarifa.setTarifaExcesoFirme(tarifaExceso);
                    tarifa.setTarifaUsoInterrumpible(tarifaInterrumpible);
                    tarifa = tarifaRepository.save(tarifa);

                    // -------------------------
                    // 7. Cargo
                    // -------------------------
                    Double cargoUso = getDoubleValue(fila.getCell(16));
                    Double cargoGasExceso = getDoubleValue(fila.getCell(17));
                    Double totalFacturar = getDoubleValue(fila.getCell(18));
                    Cargo cargo = new Cargo();
                    cargo.setCargoUso(cargoUso);
                    cargo.setCargoGasExceso(cargoGasExceso);
                    cargo.setTotalFacturar(totalFacturar);
                    cargo = cargoRepository.save(cargo);

                    // -------------------------
                    // 8. Kardex
                    // -------------------------
                    Kardex kardex = new Kardex();
                    kardex.setFecha(getDateValue(fila.getCell(0)));
                    kardex.setCantidadNominadaRecepcion(getDoubleValue(fila.getCell(9)));
                    kardex.setCantidadAsignadaRecepcion(getDoubleValue(fila.getCell(10)));
                    kardex.setCantidadNominadaEntrega(getDoubleValue(fila.getCell(11)));
                    kardex.setCantidadAsignadaEntrega(getDoubleValue(fila.getCell(12)));
                    kardex.setGasExceso(getDoubleValue(fila.getCell(13)));
                    kardex.setUsuario(usuario);
                    kardex.setContrato(contrato);
                    kardex.setNodoRecepcion(nodoR);
                    kardex.setNodoEntrega(nodoE);
                    kardex.setTarifa(tarifa);
                    kardex.setCargo(cargo);

                    kardexRepository.save(kardex);

                    contadorFlush++;
                    if (contadorFlush % 500 == 0) {
                        kardexRepository.flush();
                    }

                } catch (Exception filaEx) {
                    System.err.println("Error en fila " + numeroFila + ": " + filaEx.getMessage());
                    listaErrores.add(new ResultValidaDatos(numeroFila, "", filaEx.getMessage()));
                }
            }
            kardexRepository.flush();

        } catch (Exception ex) {
            listaErrores.add(new ResultValidaDatos(0, "", "Error general: " + ex.getMessage()));
        }

        return listaErrores;
    }

}
