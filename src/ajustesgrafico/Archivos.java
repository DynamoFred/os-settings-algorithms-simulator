
package ajustesgrafico;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.util.prefs.Preferences;


public class Archivos {
    
    private final Preferences preferences;
    private final ArrayList<ProcesoContiguo> proceso;
    private final ArrayList<ElemTablaVirtual> tablaVirtual;
    private final ArrayList<ElemTablaContigua> tablaContiguo;
    private final int numMarcos;
    
    public Archivos(ArrayList<ProcesoContiguo> proceso, ArrayList<ElemTablaContigua> tablaContiguo, ArrayList<ElemTablaVirtual> tablaVirtual, int numMarcos) {
        preferences = Preferences.userNodeForPackage(this.getClass());
        this.proceso = proceso;
        this.tablaContiguo = tablaContiguo;
        this.tablaVirtual = tablaVirtual;
        this.numMarcos = numMarcos;
    }
    
    public void guardarContiguo() {
        JFileChooser selectarch = new JFileChooser(preferences.get("lastSaveLocation", "C:\\Users\\USER\\Desktop"));
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("*.agj", "agj");
        selectarch.setFileFilter(filtro);
        PrintWriter pw;
        int select = selectarch.showSaveDialog(null);
        if (select == JFileChooser.APPROVE_OPTION) {
            File savearch = selectarch.getSelectedFile();
            try ( FileWriter archivo = new FileWriter(savearch);) {
                pw = new PrintWriter(archivo);
                for (ProcesoContiguo p : proceso) {
                    pw.println(p.getTamanoProceso());
                }
                pw.println("+");
                for (ElemTablaContigua eltc : tablaContiguo) {
                    pw.println(eltc.getTamanoBloque());
                }
                JOptionPane.showMessageDialog(null, "Ejercicio Contiguo Guardado");
                // Guarda la ubicación seleccionada en las preferencias
                preferences.put("lastSaveLocation", savearch.getParentFile().getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public void guardarVirtual() {
        JFileChooser selectarch = new JFileChooser(preferences.get("lastSaveLocation", "C:\\Users\\USER\\Desktop"));
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("*.agj", "agj");
        selectarch.setFileFilter(filtro);
        PrintWriter pw;
        int select = selectarch.showSaveDialog(null);
        if (select == JFileChooser.APPROVE_OPTION) {
            File savearch = selectarch.getSelectedFile();
            try ( FileWriter archivo = new FileWriter(savearch);) {
                pw = new PrintWriter(archivo);
                pw.println(numMarcos);
                for (ElemTablaVirtual eltv : tablaVirtual) {
                    pw.println(eltv.getReferencia());
                    pw.println(eltv.getTiempo());
                }
                JOptionPane.showMessageDialog(null, "Ejercicio Virtual Guardado");
                // Guarda la ubicación seleccionada en las preferencias
                preferences.put("lastSaveLocation", savearch.getParentFile().getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void cargarContiguo() {
        File archselect;
        JFileChooser selectarch = new JFileChooser(preferences.get("lastSaveLocation", "C:\\Users\\USER\\Desktop"));
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("*.agj", "agj");
        selectarch.setFileFilter(filtro);
        selectarch.showOpenDialog(null);
        archselect = selectarch.getSelectedFile();
        BufferedReader br = null;
        String tamanoProceso;
        String tamanoBloque;
        try {
            br = new BufferedReader(new FileReader(archselect));
            while (!"+".equals(tamanoProceso = br.readLine())) {
                ProcesoContiguo p = new ProcesoContiguo();
                p.setTamanoProceso(Integer.parseInt(tamanoProceso));
                proceso.add(p);
            }
            while ((tamanoBloque = br.readLine()) != null) {
                ElemTablaContigua eltc = new ElemTablaContigua();
                eltc.setTamanoBloque(Integer.parseInt(tamanoBloque));
                tablaContiguo.add(eltc);
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error " + e.getMessage());
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void cargarVirtual() {
        File archselect;
        JFileChooser selectarch = new JFileChooser(preferences.get("lastSaveLocation", "C:\\Users\\USER\\Desktop"));
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("*.agj", "agj");
        selectarch.setFileFilter(filtro);
        selectarch.showOpenDialog(null);
        archselect = selectarch.getSelectedFile();
        BufferedReader br = null;
        String Referencia;
        int n_marcos;
        try {
            br = new BufferedReader(new FileReader(archselect));
            n_marcos = Integer.parseInt(br.readLine());
            System.out.println("n_marcos archivo "+n_marcos);
            while ( (Referencia=br.readLine()) != null) {
                ElemTablaVirtual eltv = new ElemTablaVirtual(n_marcos);
                eltv.setReferencia(Referencia);
                eltv.setTiempo(Integer.parseInt(br.readLine()));
                tablaVirtual.add(eltv);
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error " + e.getMessage());
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
