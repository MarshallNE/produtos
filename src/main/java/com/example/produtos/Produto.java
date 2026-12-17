package com.example.produtos;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Produto {
	
	@Id
	private int codigo;
	
	private String nome;
	
	private double preco;
	
	private String marca;
	
	
	public String getNome() {
		return nome;
		
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

}
