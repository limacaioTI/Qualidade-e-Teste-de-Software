package carrinho;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

public class CarrinhoTest {

	private Carrinho carrinho;
	private Produto borracha;
	private Produto lapis;

	@BeforeEach
	public void inicializa() {
		carrinho = new Carrinho();
		borracha = new Produto("Borracha", 3.00);
		lapis = new Produto("Lapis", 1.50);
	}

	@Test
	public void testeCarrinhoIniciaVazio() {
		assertEquals(0, carrinho.getQtdeItems());
	}

	@Test
	public void testeQtdeItems() {
		carrinho.addItem(borracha);
		assertEquals(1, carrinho.getQtdeItems());
	}

	@Test
	public void testeGetValorTotal() {
		carrinho.addItem(borracha);
		carrinho.addItem(lapis);
		assertEquals(4.50, carrinho.getValorTotal());
	}

	@Test
	public void testeRemoveItem() throws ProdutoNaoEncontradoException {
		carrinho.addItem(borracha);
		carrinho.removeItem(borracha);
		assertEquals(0, carrinho.getQtdeItems());
	}

	@Test
	public void testeRemoveItemInexistente() {
		assertThrows(ProdutoNaoEncontradoException.class,
				() -> carrinho.removeItem(borracha));
	}

	@Test
	public void testeEsvazia() {
		carrinho.addItem(borracha);
		carrinho.addItem(lapis);
		carrinho.esvazia();
		assertEquals(0, carrinho.getQtdeItems());
	}
}
