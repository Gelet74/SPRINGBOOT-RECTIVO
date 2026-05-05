package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	@Autowired
	private PedidoRepository pedidoRepository;
	@Autowired
	private PedidoLineaRepository pedidoLineaRepository;
	@Autowired
	private OrdenRepository ordenRepository;
	@Autowired
	private OrdenFaseRepository ordenFaseRepository;
	@Autowired
	private ArticuloRepository articuloRepository;
	@Autowired
	private ClienteRepository clienteRepository;

	@PostMapping
	public ResponseEntity<?> crearPedido(@RequestBody PedidoRequest request) {

		// 1. Buscar artículo
		Optional<Articulo> articuloOpt = articuloRepository.findByCodigo(request.getCodigoArticulo());
		if (articuloOpt.isEmpty()) {
			return ResponseEntity.status(404).body("Artículo no encontrado: " + request.getCodigoArticulo());
		}
		Articulo articulo = articuloOpt.get();

		// 2. Crear pedido con FechaEntrega elegida por el cliente (mínimo 7 días)
		Pedido pedido = new Pedido();
		pedido.setIdCliente(request.getIdCliente());
		pedido.setFechaPedido(LocalDate.now());

		LocalDate fechaEntrega = LocalDate.parse(request.getFechaEntrega());
		if (fechaEntrega.isBefore(LocalDate.now().plusDays(7))) {
		    return ResponseEntity.status(400).body("La fecha de entrega debe ser al menos 7 días después de hoy");
		}
		pedido.setFechaEntrega(fechaEntrega);

		pedido.setEstado("Pendiente");
		double total = (articulo.getPvp() != null ? articulo.getPvp() : 0.0) * request.getCantidad();
		pedido.setTotal(total);
		Pedido pedidoGuardado = pedidoRepository.save(pedido);

		// 3. Crear línea del pedido
		PedidoLinea linea = new PedidoLinea();
		linea.setIdPedido(pedidoGuardado.getId());
		linea.setCodigoArticulo(request.getCodigoArticulo());
		linea.setCantidad(request.getCantidad());
		linea.setPrecioUnitario(BigDecimal.valueOf(articulo.getPvp() != null ? articulo.getPvp() : 0.0));
		pedidoLineaRepository.save(linea);

		// 4. Crear orden de producción
		Orden orden = new Orden();
		orden.setCodigo(request.getCodigoArticulo());
		orden.setCantidad(request.getCantidad());
		orden.setIdEmpleado(1);
		orden.setIdArticulo(articulo.getId());
		orden.setEstado("Pendiente");
		orden.setFechaFin(fechaEntrega);
		Orden ordenGuardada = ordenRepository.save(orden);

		// 5. Crear la fase de agrupamiento de componentes
		OrdenFase fase = new OrdenFase();
		fase.setIdOrden(ordenGuardada.getId());
		fase.setCodigoFase("AGRUPAMIENTO");
		fase.setNumeroFase(1);
		fase.setCantidadEntrada(request.getCantidad());
		fase.setEstado("Pendiente");
		ordenFaseRepository.save(fase);

		// 6. Incrementar NUM_PEDIDO del cliente
		clienteRepository.findById(request.getIdCliente()).ifPresent(cliente -> {
			int numPedido = cliente.getNumPedido() != null ? cliente.getNumPedido() : 0;
			cliente.setNumPedido(numPedido + 1);
			clienteRepository.save(cliente);
		});

		return ResponseEntity.ok(pedidoGuardado);
	}

	@GetMapping("/cliente/{idCliente}")
	public List<Pedido> getPedidosByCliente(@PathVariable int idCliente) {
		return pedidoRepository.findAll().stream().filter(p -> p.getIdCliente() == idCliente).toList();
	}
}