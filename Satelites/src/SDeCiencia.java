
public abstract class SDeCiencia extends Satelite{
	private int medidorCiencia = 0;
	
	
	public SDeCiencia(MetodoPropulsion metodoPropulsion, int cantidadAntenas, Long cargaActual,
			PanelSolar panelsolar, int x, int y, int z) {
		super(metodoPropulsion, cantidadAntenas, cargaActual, panelsolar, x, y, z);
		
	}
	
	
	public void generarCiencia(){
		medidorCiencia += (10 * (getCargaActual() / 3000000000l));
	}
	public boolean estaExperimentando(){
		if(medidorCiencia > 1000000000 && hibernando() == false){
			return true;
		}
		else{
			return false;
		}
	}
	public int conseguirDistanciaDeLaTierra(){
		return (getZ() + 6378);
	}
	
	@Override
	public float cargarCelulasDeEnergia(){
		if(estaExperimentando()){
			return ((1000000000l * getPanelsolar().multi) *0.4f);
		}
		else{
			return ((1000000000l * getPanelsolar().multi) * 1);
		}
		
		}
	
	public int getMedidorCiencia() {
		return medidorCiencia;
	}

}
