package controller;

import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import DAO.ClienteDAO;
import model.Cliente;
import view.TelaCliente;

public class ClienteController {

	private TelaCliente tela;
	private ClienteDAO clienteDAO;

	public ClienteController(TelaCliente tela) {
    this.tela = tela;
    this.clienteDAO = new ClienteDAO();
    }
	public void salvar() {
	String nome = tela.getTxtNome().getText().trim();
    String sobrenome = tela.getTxtSobrenome().getText().trim();
    String nome_mae = tela.getTxtNome_mae().getText().trim();
    String nome_pai = tela.getTxtNome_pai().getText().trim();
    String cpf = tela.getTxtCpf().getText().trim();
    String cep = tela.getTxtCep().getText().trim();
    String endereco = tela.getTxtEndereco().getText().trim();
    String data_nasc = tela.getTxtData_nasc().getText().trim();
    
	if (nome.isEmpty() || sobrenome.isEmpty() || nome_mae.isEmpty() || cpf.isEmpty()|| cep.isEmpty() || endereco.isEmpty() || data_nasc.isEmpty()) {
        JOptionPane.showMessageDialog(
        		tela,
                "Preencha todos os campos (Pai não obrigatório).",
                "Atenção",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
	
	try {
        String idTexto = tela.getTxtId().getText().trim();

        if (idTexto.isEmpty()) {
            Cliente cliente = new Cliente(nome, sobrenome, nome_mae, nome_pai, cpf, cep, endereco, data_nasc);
            clienteDAO.salvar(cliente);
            JOptionPane.showMessageDialog(tela, "Cliente salvo com sucesso.");
        } else {
            Cliente cliente = new Cliente(Integer.parseInt(idTexto), nome, sobrenome, nome_mae, nome_pai, cpf, cep, endereco, data_nasc);
            clienteDAO.atualizar(cliente);
            JOptionPane.showMessageDialog(tela, "Cliente atualizado com sucesso.");
        }
        
        limpar();
        carregarTabela();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(
            tela,
            "Erro ao salvar: " + e.getMessage(),
            "Erro",
            JOptionPane.ERROR_MESSAGE
        );  
      }
	}
	public void excluir() {
        int linha = tela.getTabelaCadCli().getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(
                tela,
                "Selecione um cliente na tabela para excluir.",
                "Atenção",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        int confirmacao = JOptionPane.showConfirmDialog(
                tela,
                "Deseja realmente excluir o cliente selecionado?",
                "Confirmação",
                JOptionPane.YES_NO_OPTION
            );

            if (confirmacao != JOptionPane.YES_OPTION) {
                return;
            }

            try {
                int id = Integer.parseInt(tela.getTxtId().getText());
                clienteDAO.excluir(id);
                JOptionPane.showMessageDialog(tela, "Cliente excluído com sucesso.");
                limpar();
                carregarTabela();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    tela,
                    "Erro ao excluir: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }

        public void limpar() {
            tela.getTxtId().setText("");
            tela.getTxtNome().setText("");
            tela.getTxtSobrenome().setText("");
            tela.getTxtNome_mae().setText("");
            tela.getTxtNome_pai().setText("");
            tela.getTxtCpf().setText("");
            tela.getTxtCep().setText("");
            tela.getTxtEndereco().setText("");
            tela.getTxtData_nasc().setText("");
            tela.getTxtNome().requestFocus();
            tela.getTabelaCadCli().clearSelection();
        }

        public void carregarTabela() {
            DefaultTableModel modelo = (DefaultTableModel) tela.getTabelaCadCli().getModel();
            modelo.setRowCount(0);

            try {
                List<Cliente> clientes = clienteDAO.listar();

                int i;
                for (i = 0; i < clientes.size(); i++) {
                    Cliente c = clientes.get(i);
                    modelo.addRow(new Object[] {
                        c.getId(),
                        c.getNome(),
                        c.getSobrenome(),
                        c.getNome_mae(),
                        c.getNome_pai(),
                        c.getCpf(),
                        c.getCep(),
                        c.getEndereco(),
                        c.getData_nasc()
                    });
                }

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    tela,
                    "Erro ao carregar tabela: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }

        public void preencherFormulario() {
            int linha = tela.getTabelaCadCli().getSelectedRow();

            if (linha != -1) {
                tela.getTxtId().setText(tela.getTabelaCadCli().getValueAt(linha, 0).toString());
                tela.getTxtNome().setText(tela.getTabelaCadCli().getValueAt(linha, 1).toString());
                tela.getTxtSobrenome().setText(tela.getTabelaCadCli().getValueAt(linha, 2).toString());
                tela.getTxtNome_mae().setText(tela.getTabelaCadCli().getValueAt(linha, 3).toString());
                tela.getTxtNome_pai().setText(tela.getTabelaCadCli().getValueAt(linha, 4).toString());
                tela.getTxtCpf().setText(tela.getTabelaCadCli().getValueAt(linha, 5).toString());
                tela.getTxtCep().setText(tela.getTabelaCadCli().getValueAt(linha, 6).toString());
                tela.getTxtEndereco().setText(tela.getTabelaCadCli().getValueAt(linha, 7).toString());
                tela.getTxtData_nasc().setText(tela.getTabelaCadCli().getValueAt(linha, 8).toString());
            }
        }
    }