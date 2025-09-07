package ProjetoElétrica.src.com.produtos.acoes;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;

import ProjetoElétrica.src.com.entities.Clientes;
import ProjetoElétrica.src.com.entities.Produtos;

import java.io.FileNotFoundException;

public class CriarPDF {

    /**
     * Gera PDF com dados de um cliente e um produto específicos
     * @param cliente Objeto Cliente
     * @param produto Objeto Produto
     * @param caminhoArquivo Caminho do arquivo PDF
     */
    public static void gerarRelatorio(Clientes cliente, Produtos produto, String caminhoArquivo) {
        try {
            PdfWriter writer = new PdfWriter(caminhoArquivo);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // Título
            document.add(new Paragraph("RELATÓRIO DO SISTEMA").setBold());
            document.add(new Paragraph("\n"));

            // Dados do Cliente
            document.add(new Paragraph("Cliente:").setBold());
            float[] larguraCliente = {50F, 200F, 150F};
            Table tabelaCliente = new Table(larguraCliente);

            tabelaCliente.addCell("ID");
            tabelaCliente.addCell("Nome");
            tabelaCliente.addCell("Telefone");

            tabelaCliente.addCell(String.valueOf(cliente.getId()));
            tabelaCliente.addCell(cliente.getNome());
            tabelaCliente.addCell(cliente.getTelefone());

            document.add(tabelaCliente);
            document.add(new Paragraph("\n"));

            // Dados do Produto
            document.add(new Paragraph("Produto:").setBold());
            float[] larguraProduto = {50F, 200F, 100F};
            Table tabelaProduto = new Table(larguraProduto);

            tabelaProduto.addCell("ID");
            tabelaProduto.addCell("Produto");
            tabelaProduto.addCell("Preço");

            tabelaProduto.addCell(String.valueOf(produto.getId()));
            tabelaProduto.addCell(produto.getProduto());
            tabelaProduto.addCell(String.valueOf(produto.getPreco()));

            document.add(tabelaProduto);

            document.close();
            System.out.println("PDF gerado em: " + caminhoArquivo);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
