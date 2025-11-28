
public class oculosSol {

	String corLente;
	
	//
	public oculosSol(String cor, float preco, String pigmentacao){
		super(cor, preco);
		
		this.corLente = pigmentacao;
	}
	
	public void setCorLente(String pigmento){

		this.corLente = pigmento;
	}
	
	public Strig getCorLente(String pigmento){

		return corLente;
	}
	
}
