
public enum PanelSolar {
	DA (1.0f),
	CELULAS_BIORESPONSIVAS(1.4f),
	RB_PSEUDO_TRANSFERENCIA(1.8f),
	PV_MAGNETICA_TEJIDA(0.7f);
	
	float multi;
	
	PanelSolar(float multi){
		this.multi = multi;
	}
	
	
}
