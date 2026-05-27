package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import controller.ClienteController;

public class TelaCliente {
	private JLabel lblId;
    private JLabel lblNome;
    private JLabel lblSobrenome;
    private JLabel lblNome_mae;
    private JLabel lblNome_pai;
    private JLabel lblCpf;
    private JLabel lblCep;
    private JLabel lblEndereco;
    private JLabel lblData_nasc;

    private JTextField txtId;
    private JTextField txtNome;
    private JTextField txtSobrenome;
    private JTextField txtNome_mae;
    private JTextField txtNome_pai;
    private JTextField txtCpf;
    private JTextField txtCep;
    private JTextField txtEnderco;
    private JTextField txtData_nasc;

    private JButton btnNovo;
    private JButton btnSalvar;
    private JButton btnExcluir;
    private JButton btnLimpar;

    private JTable tabelaClientes;
    private DefaultTableModel modeloTabela;

    private ClienteController controller;

    public TelaCliente() {
    	setTitle("Desafio Hardcore de Java");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        criarComponentes();

        controller = new ClienteController(this);
        configurarEventos();
        controller.carregarTabela();
    }
    private void criarComponentes() {
        JPanel painelFormulario = new JPanel(new GridLayout(3, 2, 10, 10));
        painelFormulario.setBorder(BorderFactory.createTitledBorder("Dados do Cliente"));

        lblId = new JLabel("ID:");
        txtId = new JTextField();
        txtId.setEditable(false);

        lblNome = new JLabel("Nome:");
        txtNome = new JTextField();

        lblSobrenome = new JLabel("Sobrenome:");
        txtSobrenome = new JTextField();

        lblNome_mae = new JLabel("Nome da mãe:");
        txtNome_mae = new JTextField();
        
        lblNome_pai = new JLabel("Nome do pai:");
        txtNome_pai = new JTextField();
        
        lblCpf = new JLabel("CPF:");
        txtCpf = new JTextField();
        
        lblCep = new JLabel("Cep:");
        txtCep = new JTextField();
        
        lblEndereco = new JLabel("Endereço:");
        txtEndereco = new JTextField();
     
        lblData_nasc = new JLabel("Data de nascimento:");
        txtData_nasc = new JTextField();
        
        painelFormulario.add(lblId);
        painelFormulario.add(txtId);
        painelFormulario.add(lblNome);
        painelFormulario.add(txtNome);
        painelFormulario.add(lblSobrenome);
        painelFormulario.add(txtSobrenome);
        painelFormulario.add(lblNome_mae);
        painelFormulario.add(txtNome_mae);
        painelFormulario.add(lblNome_pai);
        painelFormulario.add(txtNome_pai);
        painelFormulario.add(lblCpf);
        painelFormulario.add(txtCpf);
        painelFormulario.add(lblCep);
        painelFormulario.add(txtCep);
        painelFormulario.add(lblEndereco);
        painelFormulario.add(txtEndereco);
        painelFormulario.add(lblData_nasc);
        painelFormulario.add(txtData_nasc);

        add(painelFormulario, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(new Object[] { "ID", "Nome", "Sobrenome", "Nome_mae", "Nome_pai", "Cpf", "Cep", "Endereco", "Data_Nasc" }, 0) {
        	private static final long serialVersionUID = 1L;
        	
        	public boolean isCellEditable(int row, int column) {
            	return false;
            }
        };
        
        tabelaCadCli = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(Cad_Cli);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Clientes"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        btnNovo = new JButton("Novo");
        btnSalvar = new JButton("Salvar");
        btnExcluir = new JButton("Excluir");
        btnLimpar = new JButton("Limpar");

        painelBotoes.add(btnNovo);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);

        add(painelBotoes, BorderLayout.SOUTH);
    }
    
    private void configurarEventos() {
        btnNovo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.limpar();
            }
        });

        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.salvar();
            }
        });

        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.excluir();
            }
        });

        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                controller.limpar();
            }
        });

        tabelaCadCli.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                controller.preencherFormulario();
            }
        });
    }

    public JTextField getTxtId() {
        return txtId;
    }

    public JTextField getTxtNome() {
        return txtNome;
    }

    public JTextField getTxtSobrenome() {
        return txtSobrenome;
    }

    public JTextField getTxtNome_mae() {
        return txtNome_mae;
    }
    
    public JTextField getTxtNome_pai() {
        return txtNome_pai;
    }
    
    public JTextField getTxtCpf() {
        return txtCpf;
    }
    
    public JTextField getTxtCep() {
        return txtCep;
    }
    
    public JTextField getTxtEndereco() {
        return txtEndereco;
    }
    
    public JTextField getTxtData_nasc() {
        return txtData_nasc;
    }
    
    public JTable getTabelaCadCli() {
        return tabelaCadCli;
    }
}