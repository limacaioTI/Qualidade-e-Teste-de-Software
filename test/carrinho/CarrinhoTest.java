package carrinho;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

@DisplayName("Testes da classe Carrinho")
public class CarrinhoTest {

    private Carrinho carrinho;
    private Produto produto1;
    private Produto produto2;

    @BeforeEach
    public void inicializa() {
        carrinho = new Carrinho();

        produto1 = new Produto("Produto 1", 10.0);
        produto2 = new Produto("Produto 2", 20.0);
    }

    // =========================
    // TESTES DO CONSTRUTOR
    // =========================

    @Test
    @DisplayName("Carrinho deve ser criado vazio")
    public void testCarrinhoInicialmenteVazio() {
        assertEquals(0, carrinho.getQtdeItems());
        assertEquals(0.0, carrinho.getValorTotal());
    }

    // =========================
    // TESTES DE ADIÇÃO
    // =========================

    @Test
    @DisplayName("Deve adicionar um produto ao carrinho")
    public void testAdicionarProduto() {
        carrinho.addItem(produto1);

        assertEquals(1, carrinho.getQtdeItems());
    }

    @Test
    @DisplayName("Deve adicionar dois produtos ao carrinho")
    public void testAdicionarDoisProdutos() {
        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        assertEquals(2, carrinho.getQtdeItems());
    }

    @Test
    @DisplayName("Deve permitir adicionar o mesmo produto mais de uma vez")
    public void testAdicionarMesmoProduto() {
        carrinho.addItem(produto1);
        carrinho.addItem(produto1);

        assertEquals(2, carrinho.getQtdeItems());
    }

    // =========================
    // TESTES DO VALOR TOTAL
    // =========================

    @Test
    @DisplayName("Carrinho vazio deve ter valor total igual a zero")
    public void testValorTotalCarrinhoVazio() {
        assertEquals(0.0, carrinho.getValorTotal());
    }

    @Test
    @DisplayName("Deve calcular o valor total de um produto")
    public void testValorTotalUmProduto() {
        carrinho.addItem(produto1);

        assertEquals(10.0, carrinho.getValorTotal());
    }

    @Test
    @DisplayName("Deve calcular o valor total de dois produtos")
    public void testValorTotalDoisProdutos() {
        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        assertEquals(30.0, carrinho.getValorTotal());
    }

    @Test
    @DisplayName("Deve calcular corretamente o valor total com produtos repetidos")
    public void testValorTotalProdutosRepetidos() {
        carrinho.addItem(produto1);
        carrinho.addItem(produto1);

        assertEquals(20.0, carrinho.getValorTotal());
    }

    // =========================
    // TESTES DE REMOÇÃO
    // =========================

    @Test
    @DisplayName("Deve remover um produto existente")
    public void testRemoverProduto() throws ProdutoNaoEncontradoException {
        carrinho.addItem(produto1);

        carrinho.removeItem(produto1);

        assertEquals(0, carrinho.getQtdeItems());
    }

    @Test
    @DisplayName("Deve remover apenas o produto informado")
    public void testRemoverUmProdutoDeDois() throws ProdutoNaoEncontradoException {
        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        carrinho.removeItem(produto1);

        assertEquals(1, carrinho.getQtdeItems());
        assertEquals(20.0, carrinho.getValorTotal());
    }

    @Test
    @DisplayName("Deve lançar exceção ao remover produto inexistente")
    public void testRemoverProdutoInexistente() {
        carrinho.addItem(produto1);

        assertThrows(
            ProdutoNaoEncontradoException.class,
            () -> carrinho.removeItem(produto2)
        );
    }

    @Test
    @DisplayName("Deve lançar exceção ao remover produto de carrinho vazio")
    public void testRemoverProdutoCarrinhoVazio() {
        assertThrows(
            ProdutoNaoEncontradoException.class,
            () -> carrinho.removeItem(produto1)
        );
    }

    // =========================
    // TESTES DA QUANTIDADE
    // =========================

    @Test
    @DisplayName("Quantidade deve aumentar ao adicionar produtos")
    public void testQuantidadeAoAdicionar() {
        assertEquals(0, carrinho.getQtdeItems());

        carrinho.addItem(produto1);
        assertEquals(1, carrinho.getQtdeItems());

        carrinho.addItem(produto2);
        assertEquals(2, carrinho.getQtdeItems());
    }

    @Test
    @DisplayName("Quantidade deve diminuir ao remover produto")
    public void testQuantidadeAoRemover() throws ProdutoNaoEncontradoException {
        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        carrinho.removeItem(produto1);

        assertEquals(1, carrinho.getQtdeItems());
    }

    // =========================
    // TESTES DO ESVAZIA
    // =========================

    @Test
    @DisplayName("Deve esvaziar o carrinho")
    public void testEsvaziaCarrinho() {
        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        carrinho.esvazia();

        assertEquals(0, carrinho.getQtdeItems());
    }

    @Test
    @DisplayName("Valor total deve ser zero após esvaziar o carrinho")
    public void testValorTotalAposEsvaziar() {
        carrinho.addItem(produto1);
        carrinho.addItem(produto2);

        carrinho.esvazia();

        assertEquals(0.0, carrinho.getValorTotal());
    }

    @Test
    @DisplayName("Deve ser possível adicionar produtos novamente após esvaziar")
    public void testAdicionarAposEsvaziar() {
        carrinho.addItem(produto1);
        carrinho.esvazia();

        carrinho.addItem(produto2);

        assertEquals(1, carrinho.getQtdeItems());
        assertEquals(20.0, carrinho.getValorTotal());
    }
}