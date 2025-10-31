package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * CatalogoDispositivos - Model
 * Gestiona la lista polimórfica de dispositivos del sistema.
 */
public class CatalogoDispositivos {
    private List<Dispositivo> dispositivos;

    public CatalogoDispositivos() {
        this.dispositivos = new ArrayList<>();
    }

    public void init() {
        dispositivos.add(new SensorSuelo("SS001", "SoilSense Pro", "AgroTech",
                5.0, "Parcela A1", 30.0));

        dispositivos.add(new SensorHumedad("SH002", "HydroMonitor", "GreenTech",
                3.5, "Parcela B2", "Tomates"));

        dispositivos.add(new SensorTemperatura("ST003", "TempGuard", "ClimaTech",
                4.0, "Invernadero 1", -10.0, 50.0));

        dispositivos.add(new ValvulaRiego("VR004", "AquaValve Pro", "IrrigationSys",
                12.0, "Sector Norte", 45.0, "Zona A"));

        dispositivos.add(new DronPulverizador("DP005", "SprayDrone X200", "SkyAgro",
                850.0, "Base Central", 15.0, 5.5));

        dispositivos.add(new EstacionMeteorologica("EM006", "WeatherStation Elite", "MeteoTech",
                25.0, "Torre Central", 1000));

        dispositivos.add(new Dron("DR007", "AquaDrone Mk3", "FlyTech",
                750.0, "Hangar Principal", 45.0));

        dispositivos.add(new CamaraMultiespectral("CM008", "MultiSpec Vision", "ImagingPro",
                18.0, "Torre Observación", 24, 7));

        dispositivos.add(new ActuadorRiego("AR009", "SmartFlow Controller", "WaterTech",
                15.0, "Sector Sur", 60.0));

        dispositivos.add(new EstacionAvanzada("EA010", "AgriHub Master", "TotalAgro",
                45.0, "Centro de Control"));

        dispositivos.add(new SensorSuelo("SS011", "SoilAnalyzer v2", "GroundSense",
                6.5, "Parcela C3", 45.0));

        dispositivos.add(new SensorTemperatura("ST012", "MicroClimate Sensor", "EnviroTech",
                3.0, "Invernadero 2", 0.0, 40.0));
    }

    public void agregarDispositivo(Dispositivo dispositivo) {
        dispositivos.add(dispositivo);
    }

    public List<Dispositivo> getDispositivos() {
        return new ArrayList<>(dispositivos);
    }

    public Dispositivo buscarPorId(String id) {
        for (Dispositivo d : dispositivos) {
            if (d.getId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }

    public List<Dispositivo> buscarPorNombre(String nombre) {
        List<Dispositivo> resultados = new ArrayList<>();
        for (Dispositivo d : dispositivos) {
            if (d.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(d);
            }
        }
        return resultados;
    }

    public void ordenarPorConsumoElectrico() {
        Collections.sort(dispositivos);
    }

    public int getCantidadDispositivos() {
        return dispositivos.size();
    }
}
