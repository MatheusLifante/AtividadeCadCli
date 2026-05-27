package model;

public class Cliente {
	
	private int id;
	private String nome;
	private String sobrenome;
	private String nome_mae;
	private String nome_pai;
	private String cpf;
	private String cep;
	private String endereco;
	private String data_nasc;
	
	
	public Cliente() {	
	}
	
	public Cliente(String nome, String sobrenome) {
		this.nome = nome;
		this.sobrenome = sobrenome;
	}
	
	public Cliente(String nome, String sobrenome, int id) {
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.id = id;
		
	}
	
	public Cliente(String nome, String sobrenome, int id, String nome_mae) {
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.id = id;
		this.nome_mae = nome_mae;
		
	}
	
	public Cliente(String nome, String sobrenome, int id, String nome_mae, String nome_pai) {
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.id = id;
		this.nome_mae = nome_mae;
		this.nome_pai = nome_pai;
		
	}
	
	public Cliente(String nome, String sobrenome, int id, String nome_mae, String nome_pai, String cpf) {
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.id = id;
		this.nome_mae = nome_mae;
		this.nome_pai = nome_pai;
		this.cpf = cpf;
		
	}
	
	public Cliente(String nome, String sobrenome, int id, String nome_mae, String nome_pai, String cpf, String cep) {
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.id = id;
		this.nome_mae = nome_mae;
		this.nome_pai = nome_pai;
		this.cpf = cpf;
		this.cep = cep;
		
	}
	
	public Cliente(String nome, String sobrenome, int id, String nome_mae, String nome_pai, String cpf, String cep, String endereco) {
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.id = id;
		this.nome_mae = nome_mae;
		this.nome_pai = nome_pai;
		this.cpf = cpf;
		this.cep = cep;
		this.endereco = endereco;
		
	}
	
	public Cliente(String nome, String sobrenome, int id, String nome_mae, String nome_pai, String cpf, String cep, String endereco, String data_nasc) {
		this.nome = nome;
		this.sobrenome = sobrenome;
		this.id = id;
		this.nome_mae = nome_mae;
		this.nome_pai = nome_pai;
		this.cpf = cpf;
		this.cep = cep;
		this.endereco = endereco;
		this.data_nasc = data_nasc;
		
	}
	
	
	 public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public void setNome(String nome) {
	        this.nome = nome;
	    }

	    public String getNome_mae() {
	        return nome_mae;
	    }

	    public void setNome_mae(String nome_mae) {
	        this.nome_mae = nome_mae;
	    }
	    
	    public String getNome_pai() {
	        return nome_pai;
	    }

	    public void setNome_pai(String nome_pai) {
	        this.nome_pai = nome_pai;
	    }

	    public String getSobrenome() {
	        return sobrenome;
	    }

	    public void setSobrenome(String sobrenome) {
	        this.sobrenome = sobrenome;
	    }
	    
	    public String getCpf() {
	        return cpf;
	    }

	    public void setCpf(String cpf) {
	        this.cpf = cpf;
	    }
	    
	    public String getCep() {
	        return cep;
	    }

	    public void setCep(String cep) {
	        this.cep = cep;
	    }
	    
	    public String getEndereco() {
	        return endereco;
	    }

	    public void setEndereco(String endereco) {
	        this.endereco = endereco;
	    }
	    
	    public String getData_nasc() {
	        return data_nasc;
	    }

	    public void setData_nasc(String data_nasc) {
	        this.data_nasc = data_nasc;
	    }






}
