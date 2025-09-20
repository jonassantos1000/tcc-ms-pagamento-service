package com.usp.esalq.tcc.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.usp.esalq.tcc.domain.entity.PedidoEntity;
import com.usp.esalq.tcc.domain.model.pedido.StatusPedido;
import com.usp.esalq.tcc.repository.PedidoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {
	
	private final PedidoRepository pedidoRepository;
	

	@Transactional(readOnly = true) 
	protected PedidoEntity getById(Long pedidoId) {
		return pedidoRepository.getReferenceById(pedidoId);
	}
	
	@Transactional
	protected void confirmarPagamento(PedidoEntity pedido) {
		pedido.setStatus(StatusPedido.PAGAMENTO_EFETUADO);
		pedidoRepository.save(pedido);
	}
	
	@Transactional
	protected void estornarPagamento(PedidoEntity pedido) {
		pedido.setStatus(StatusPedido.PAGAMENTO_ESTORNADO);
		pedidoRepository.save(pedido);
	}
}
