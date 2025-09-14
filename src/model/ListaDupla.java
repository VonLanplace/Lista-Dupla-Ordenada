package model;

public class ListaDupla<T extends Comparable<T>> {
	private NoDuplo<T> primeiro;
	private NoDuplo<T> ultimo;
	private int total;

	public ListaDupla() {
		this.primeiro = null;
		this.ultimo = null;
		this.total = 0;
	}

	// Método inserir na ordem;
	// Método imprimir ascendente;
	// Método imprimir desendente;
	// Método remover;

	public void append(T content) throws Exception {
		if (content == null)
			throw new IllegalArgumentException("O conteudo não pode ser nulo.");

		NoDuplo<T> oldNode = this.ultimo;
		NoDuplo<T> newNode = new NoDuplo<T>(oldNode, content);

		if (oldNode != null)
			oldNode.setNext(newNode);

		this.ultimo = newNode;
		if (this.primeiro == null) {
			this.primeiro = newNode;
		}

		this.total++;
	}

	public NoDuplo<T> get(int index) throws Exception {
		if (index < 0 || index >= this.total)
			throw new IllegalAccessException("Index out of Bounds.\n\tindex: " + index);

		NoDuplo<T> node = this.primeiro;
		for (int i = 0; i < index; i++) {
			node = node.getNext();
		}
		return node;
	}

	public void insert(int index, T content) throws Exception {
		if (index < 0 || index > this.total)
			throw new IllegalAccessException("Index out of Bounds.\n\tindex: " + index);

		if (content == null)
			throw new IllegalArgumentException("O conteudo não pode ser nulo.");

		if (index == 0 || this.primeiro == null) {
			prepend(content);
		} else if (index == total) {
			append(content);
		} else {
			NoDuplo<T> oldNode = this.get(index);
			NoDuplo<T> newNode = new NoDuplo<T>(oldNode.getPrevious(), content, oldNode);
			oldNode.getPrevious().setNext(newNode);
			oldNode.setPrevious(newNode);
			this.total++;
		}

	}

	public void insert(T content) throws Exception {
		if (content == null)
			throw new IllegalArgumentException("O conteudo não pode ser nulo.");

		if (this.primeiro == null || content.compareTo(primeiro.getContent()) < 0) {
			prepend(content);
		} else {
			NoDuplo<T> oldNode = this.primeiro;

			while (oldNode != null && oldNode.getContent().compareTo(content) < 0) {
				oldNode = oldNode.getNext();
			}

			if (oldNode == null) {
				append(content);
			} else {
				NoDuplo<T> newNode = new NoDuplo<T>(oldNode.getPrevious(), content, oldNode);
				if (oldNode.getPrevious() != null)
					oldNode.getPrevious().setNext(newNode);
				oldNode.setPrevious(newNode);
				this.total++;
			}
		}

	}

	public void prepend(T content) throws Exception {
		if (content == null)
			throw new IllegalArgumentException("O conteudo não pode ser nulo.");

		NoDuplo<T> oldNode = this.primeiro;
		NoDuplo<T> newNode = new NoDuplo<T>(content, oldNode);

		if (oldNode != null)
			oldNode.setPrevious(newNode);

		this.primeiro = newNode;
		if (this.ultimo == null) {
			this.ultimo = newNode;
		}

		this.total++;
	}

	public void printCres() {
		StringBuilder text = new StringBuilder();
		text.append("[");
		NoDuplo<T> node = this.primeiro;
		while (node != null) {
			text.append("\n\t").append(node.toString());
			node = node.getNext();
		}
		text.append("\n]");
		System.out.println(text.toString());
	}

	public void printDecr() {
		StringBuilder text = new StringBuilder();
		text.append("[");
		NoDuplo<T> node = this.ultimo;
		while (node != null) {
			text.append("\n\t").append(node.toString());
			node = node.getPrevious();
		}
		text.append("\n]");
		System.out.println(text.toString());
	}

	public NoDuplo<T> getPrimeiro() {
		return primeiro;
	}

	public void setPrimeiro(NoDuplo<T> primeiro) {
		this.primeiro = primeiro;
	}

	public NoDuplo<T> getUltimo() {
		return ultimo;
	}

	public void setUltimo(NoDuplo<T> ultimo) {
		this.ultimo = ultimo;
	}

	public int getTotal() {
		return total;
	}
}
