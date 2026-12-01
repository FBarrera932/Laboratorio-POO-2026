
public class App {

	public static void main(String[] args) {
		Satelite s;
		CMPA cmpa = new CMPA();
		
		for(int au = 0; au < 17; au++){
			AuroraAstral Voyagers = new AuroraAstral(MetodoPropulsion.TI, 4, 5781464416l, 
					PanelSolar.RB_PSEUDO_TRANSFERENCIA, 4000, -3400, 700);
			Voyagers.generarCiencia();
			
			s =(Satelite) Voyagers ;
			cmpa.agregarSatelites(s);
		}
		
		for(int ch = 0; ch < 6; ch++){
			ChacraProfunda je1 = new ChacraProfunda(MetodoPropulsion.CICLO_OTTO_ESPACIAL, 7, 2147483649l, 
					PanelSolar.PV_MAGNETICA_TEJIDA, 1080, -1068, 500);
			
			s = (Satelite) je1;
			cmpa.agregarSatelites(s);
		}
		
		for(int cp = 0; cp < 15; cp++){
			Pampa32 pp = new Pampa32(MetodoPropulsion.RP, 7, 426861544l, 
					PanelSolar.PV_MAGNETICA_TEJIDA, 35, 56, 200);
			
			s = (Satelite) pp;
			cmpa.agregarSatelites(s);
		}
		
		System.out.println(cmpa.acumulacionEnergetica());
		System.out.println(cmpa.cuantosCCHibernan());
		System.out.println(cmpa.calcularCienciaAcumulada());
	}

}
