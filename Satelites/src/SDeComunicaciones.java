
public class SDeComunicaciones extends Satelite{

	public SDeComunicaciones(MetodoPropulsion metodoPropulsion, int cantidadAntenas, Long cargaActual,
			PanelSolar panelsolar, int x, int y, int z) {
		super(metodoPropulsion, cantidadAntenas,cargaActual, panelsolar, x, y, z);
	
	}

	@Override
	public float cargarCelulasDeEnergia(){
		float carga;
		carga = 1000000000 * getPanelsolar().multi;
		return carga;
	}
	
	public Long enrutarComunicaciones(){
		return (getCargaActual() / 100000000000l);
	}
	
}
