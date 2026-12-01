
public class CMPA {

	Satelite [] cmpa = new Satelite[1000];
	private int contadorSatelites = 0;
	
	public CMPA(){
		
	}

	//Se va agregando uno por uno los satelites al contador de satelites...
	public void agregarSatelites (Satelite satelite){
		cmpa[contadorSatelites] = satelite;
		contadorSatelites += 1 ;
	}
	
	public Long calcularCienciaAcumulada(){
		Long cienciaAcumulada = 0l;
		
	for(int i = 0; i < contadorSatelites; i++){
			Satelite s = cmpa[i];
			
			if(s instanceof AuroraAstral){
				AuroraAstral aa = (AuroraAstral) s;
				cienciaAcumulada += aa.getMedidorCiencia();
			}
		}
	return cienciaAcumulada;
	}
	public Long acumulacionEnergetica(){
		Long energiaAcumulada = 0l;
		
		for(int i = 0; i < contadorSatelites; i++){
			Satelite s = cmpa[i];
				energiaAcumulada += s.getCargaActual();
			}
		return energiaAcumulada;
	}
	
	public int cuantosCCHibernan(){
		int contador = 0;
		
		for(int i = 0; i < contadorSatelites; i++){
			Satelite s = cmpa[i];
			
			if(s instanceof ChacraProfunda){
				ChacraProfunda ch = (ChacraProfunda) s;
				if(ch.hibernando()){
					contador ++;
				}
			}
			if(s instanceof Pampa32){
				Pampa32 p = (Pampa32) s;
				if(p.hibernando()){
					contador ++;
				}
			}
		}
		return contador;
	}
	
}
