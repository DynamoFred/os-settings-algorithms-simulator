package ajustesgrafico;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.*;

/**
 * @author T
 * .he Dynamo
 */
public class AjustesGrafico extends JFrame{
    private Archivos archivo;
    private JFrame frame;
    private JPanel canvas;
    private int n_marcos, index;
    private JLabel texto, texto1, texto2, fragInterna, texto4, texto5, texto6, fallas
            , textAlgo, rend, textoMemGraph;
    private JTextField bloques, procesos, cadRef, tMemPrinc, tPag, marcos;
    private JTextArea TAmapaylist;
    private JButton  addMemCont, reset, memVirtual, memContigua, addMemVirt;
    private JScrollPane scrollPaneContigua, scrollPaneVirtual, scrollPaneDefVirtual, SPmapaylist;
    private JMenuBar menus;
    private JMenu algoritmos, cpu, editar, grafview, archivos;
    private JMenuItem primer_ajuste, mejor_ajuste, peor_ajuste, 
            siguiente_ajuste, round_robin, elimproc, mapabits, showList,
            fifo, lru, vistaGrafica, guardarV, guardarC, cargarC, cargarV;
    private JTable tableContigua, tableDefVirtual, tableVirtual;
    private String[] columnNamesContigua, columnDefNamesVirtual;
    private DefaultTableModel modelContigua, modelVirtual, modelDefVirtual; 
    private ArrayList<ElemTablaContigua> tablaContiguo;
    private ArrayList<ProcesoContiguo> proceso;
    private ArrayList<ElemTablaVirtual> tablaVirtual;
    private ArrayList<Rectangulo> rectangulosLlenado;
    
    //--------------------------------------------------------------------------
    AjustesGrafico(){
        initComponents();
    }
    //--------------------------------------------------------------------------
    private void initComponents(){
        //---------------------------
        setSize(900, 700);
        setTitle("Ajustes");
        setResizable(false); // Bloquea el redimensionamiento de la ventana
        setLayout(null);
        this.setLocationRelativeTo(null);//inicia programa en el centro de la pantalla
        //Textos en JFrame
        Font fonttexto = new Font("Arial", Font.BOLD, 15);//Fuente del texto de la pregunta
        canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int y = 80;
                g.setColor(Color.WHITE);
                g.fillRect(25, 25, 300, 500);

                g.setColor(Color.YELLOW);
                g.fillRect(25, 25, 300, 55);

                for (Rectangulo rect : rectangulosLlenado) {
                    g.setColor(rect.getColor());
                    g.fillRect(25, y, rect.getWidth(), rect.getHeight());
                    y += rect.getHeight();
                }
                if ("Primer Ajuste".equals(textAlgo.getText())) {
                    primer_ajuste.doClick();
                }
                if ("Mejor Ajuste".equals(textAlgo.getText())) {
                    mejor_ajuste.doClick();
                }
                if ("Peor Ajuste".equals(textAlgo.getText())) {
                    peor_ajuste.doClick();
                }
                if ("Siguiente Ajuste".equals(textAlgo.getText())) {
                    siguiente_ajuste.doClick();
                }
            }
        };
        
        frame = new JFrame("Memoria");
        texto = new JLabel("Numero de Bloques");
        texto.setFont(fonttexto);
        texto.setBounds(50, 100, 300, 20);
        add(texto);
        
        texto1 = new JLabel("Numero de procesos");
        texto1.setFont(fonttexto);
        texto1.setBounds(50, 160, 300, 20);
        add(texto1);
        
        texto2 = new JLabel("N. Elementos Cad. Referecia");
        texto2.setFont(fonttexto);
        texto2.setBounds(20, 320, 300, 20);
        add(texto2);
        
        fragInterna = new JLabel("Fragmentacion interna: ");
        fragInterna.setFont(fonttexto);
        fragInterna.setBounds(250, 420, 300, 20);
        add(fragInterna);
        
        /*texto4 = new JLabel("Memoria Principal");
        texto4.setFont(fonttexto);
        texto4.setBounds(50, 380, 300, 20);
        add(texto4);
        
        texto5 = new JLabel("Tamaño de Pagina");
        texto5.setFont(fonttexto);
        texto5.setBounds(50, 440, 300, 20);
        add(texto5);*/
        
        texto6 = new JLabel("Numero de Marcos ");
        texto6.setFont(fonttexto);
        texto6.setBounds(50, 380, 300, 20);
        add(texto6);
        
        fallas = new JLabel("Fallas: ");
        fallas.setFont(fonttexto);
        fallas.setBounds(250, 420, 300, 20);
        add(fallas);
                
        textAlgo = new JLabel();
        Font font1 = new Font("Consolas", Font.CENTER_BASELINE, 15);
        textAlgo.setFont(font1);
        textAlgo.setBounds(500, 45, 300, 20);
        add(textAlgo);
        
        rend = new JLabel("Rendimiento: ");
        rend.setFont(fonttexto);
        rend.setBounds(250, 440, 300, 20);
        add(rend);
        
        //Espacios de texto 
        bloques=new JTextField();
        bloques.setBounds(50, 125, 150, 20);
        add(bloques);
        
        procesos=new JTextField();
        procesos.setBounds(50, 185, 150, 20);
        add(procesos);
        
        cadRef=new JTextField();
        cadRef.setBounds(50, 340, 150, 20);
        add(cadRef);
        
        /*tMemPrinc=new JTextField();
        tMemPrinc.setBounds(50, 400, 150, 20);
        add(tMemPrinc);
        
        tPag=new JTextField();
        tPag.setBounds(50, 460, 150, 20);
        add(tPag);*/
        
        marcos=new JTextField();
        marcos.setBounds(50, 400, 150, 20);
        add(marcos);
        
        TAmapaylist = new JTextArea();
        TAmapaylist.setEditable(false);
        SPmapaylist = new JScrollPane(TAmapaylist);
        SPmapaylist.setBounds(250, 480, 600, 150);
        add(SPmapaylist);
        //Botones
        memVirtual = new JButton("Memoria Virtual");
        memVirtual.setBounds(145, 40, 140, 19);
        add(memVirtual);
        
        memContigua = new JButton("Memoria Contigua");
        memContigua.setBounds(5, 40, 140, 19);
        add(memContigua);
        
        reset = new JButton("Reset");
        reset.setBounds(50, 625, 150, 20);
        add(reset);
        
        addMemCont = new JButton("Añadir");
        addMemCont.setBounds(50, 230, 150, 20);
        add(addMemCont);
        
        addMemVirt = new JButton("Añadir");
        addMemVirt.setBounds(50, 560, 150, 20);
        add(addMemVirt);
        //inicializacion de ArrayList
        tablaContiguo = new ArrayList<>();
        proceso = new ArrayList<>();
        tablaVirtual = new ArrayList<>();
        rectangulosLlenado = new ArrayList<>();
        //Tabla*********************************************************************************************************
        
        columnNamesContigua = new String[]{"N. de Proceso", "Tamaño del proceso", "N. de Bloque", "Frag. Interna"};
        modelContigua = new DefaultTableModel(columnNamesContigua, 0);
        tableContigua = new JTable(modelContigua);
        scrollPaneContigua = new JScrollPane(tableContigua);
        scrollPaneContigua.setBounds(250, 65, 600, 340);
        
        columnDefNamesVirtual = new String[]{"Tiempo", "Referencia", "Fallo"};
        modelDefVirtual = new DefaultTableModel(columnDefNamesVirtual, 0);
        tableDefVirtual = new JTable(modelDefVirtual);
        scrollPaneDefVirtual = new JScrollPane(tableDefVirtual);
        scrollPaneDefVirtual.setBounds(250, 65, 600, 340);
        
        modelVirtual = new DefaultTableModel(0,0);
        tableVirtual = new JTable(modelVirtual);
        scrollPaneVirtual = new JScrollPane(tableVirtual);
        scrollPaneVirtual.setBounds(250, 65, 600, 340);
        
        //***************************************************************************************************************
        //MENU-----
        primer_ajuste = new JMenuItem("Primer Ajuste");
        mejor_ajuste = new JMenuItem("Mejor Ajuste");
        peor_ajuste = new JMenuItem("Peor Ajuste");
        siguiente_ajuste = new JMenuItem("Siguiente Ajuste");
        round_robin = new JMenuItem("Round Robin");
        elimproc = new JMenuItem("Eliminar Proceso");
        mapabits = new JMenuItem("Mostrar Mapa de Bits");
        showList = new JMenuItem("Mostrar Lista Ligada");
        vistaGrafica = new JMenuItem("Vista Grafica");
        guardarV = new JMenuItem("Guardar Ejercicio Virtual");
        guardarC = new JMenuItem("Guardar Ejercicio Contiguo");
        cargarC = new JMenuItem("Cargar Ejercicio Contiguo");
        cargarV = new JMenuItem("Cargar Ejercicio Virtual");
        lru = new JMenuItem("LRU");
        fifo = new JMenuItem("FIFO");
        
        algoritmos = new JMenu("Algoritmos");
        algoritmos.add(primer_ajuste);
        algoritmos.add(mejor_ajuste);
        algoritmos.add(peor_ajuste);
        algoritmos.add(siguiente_ajuste);
        algoritmos.add(lru);
        algoritmos.add(fifo);
        
        //cpu = new JMenu("Cpu");
        //cpu.add(round_robin);
        
        archivos = new JMenu("Archivos");
        archivos.add(guardarV);
        archivos.add(cargarV);
        archivos.add(guardarC);
        archivos.add(cargarC);
        
        
        //editar = new JMenu("Editar");
        //editar.add(elimproc);
        
        grafview = new JMenu("Vista Grafica");
        grafview.add(showList);
        grafview.add(mapabits);
        grafview.add(vistaGrafica);
        
        //Agregar JItems a menu
        menus = new JMenuBar();
        menus.add(archivos);
        menus.add(algoritmos);
        //menus.add(cpu);
        //menus.add(editar);
        menus.add(grafview);
        menus.setBounds(0, 0, 900, 30);
        add(menus);
        
        //Inicializacion de parametros del programa
        rend.setVisible(false);
        memVirtual.setEnabled(true);
        memContigua.setEnabled(false);
        showList.setEnabled(true);
        mapabits.setEnabled(true);
        lru.setEnabled(false);
        fifo.setEnabled(false);
        primer_ajuste.setEnabled(true);
        mejor_ajuste.setEnabled(true);
        peor_ajuste.setEnabled(true);
        siguiente_ajuste.setEnabled(true);
        addMemCont.setEnabled(true);
        addMemVirt.setEnabled(false);
        bloques.setEnabled(true);
        procesos.setEnabled(true);
        //tPag.setEnabled(false);
        //tMemPrinc.setEnabled(false);
        cadRef.setEnabled(false);
        marcos.setEnabled(false);
        fallas.setVisible(false);
        fragInterna.setVisible(true);
        add(scrollPaneContigua);
        
        
        //ejecuciones del programa
        //Botones ******************************************************************
        memVirtual.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vistaGrafica.setEnabled(false);
                memContigua.setEnabled(true);
                rend.setVisible(true);
                memVirtual.setEnabled(false);
                showList.setEnabled(false);
                mapabits.setEnabled(false);
                lru.setEnabled(true);
                fifo.setEnabled(true);
                primer_ajuste.setEnabled(false);
                mejor_ajuste.setEnabled(false);
                peor_ajuste.setEnabled(false);
                siguiente_ajuste.setEnabled(false);
                addMemCont.setEnabled(false);
                addMemVirt.setEnabled(true);
                bloques.setEnabled(false);
                procesos.setEnabled(false);
                //tPag.setEnabled(false);//***
                //tMemPrinc.setEnabled(false);//***
                cadRef.setEnabled(true);
                marcos.setEnabled(true);
                fallas.setVisible(true);
                fragInterna.setVisible(false);
                remove(scrollPaneContigua);
                add(scrollPaneDefVirtual);
                if (tableVirtual.getColumnCount() == 0) {
                    add(scrollPaneDefVirtual);
                    remove(scrollPaneVirtual);
                } else {
                    add(scrollPaneVirtual);
                    remove(scrollPaneDefVirtual);
                }
                repaint();
            }
        });

        memContigua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vistaGrafica.setEnabled(true);
                memVirtual.setEnabled(true);
                memContigua.setEnabled(false);
                showList.setEnabled(true);
                mapabits.setEnabled(true);
                lru.setEnabled(false);
                fifo.setEnabled(false);
                primer_ajuste.setEnabled(true);
                mejor_ajuste.setEnabled(true);
                peor_ajuste.setEnabled(true);
                siguiente_ajuste.setEnabled(true);
                addMemCont.setEnabled(true);
                addMemVirt.setEnabled(false);
                bloques.setEnabled(true);
                procesos.setEnabled(true);
                //tPag.setEnabled(false);
                //tMemPrinc.setEnabled(false);
                cadRef.setEnabled(false);
                marcos.setEnabled(false);
                fallas.setVisible(false);
                fragInterna.setVisible(true);
                rend.setVisible(false);
                add(scrollPaneContigua);
                if (tableVirtual.getColumnCount() == 0) {
                    add(scrollPaneDefVirtual);
                    remove(scrollPaneVirtual);
                } else {
                    add(scrollPaneVirtual);
                    remove(scrollPaneDefVirtual);
                }

                repaint();
            }
        });

        addMemCont.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (bloques.getText() != null && procesos.getText() != null) {
                        int t_bloque, t_proceso;

                        for (int i = 0; i < (Integer.parseInt(bloques.getText())); i++) {
                            ElemTablaContigua elem = new ElemTablaContigua();
                            t_bloque = Integer.parseInt(JOptionPane.showInputDialog("Tamaño del bloque " + (i + 1)));
                            elem.setTamanoBloque(t_bloque);
                            tablaContiguo.add(elem);
                        }

                        for (int i = 0; i < (Integer.parseInt(procesos.getText())); i++) {
                            ProcesoContiguo proces = new ProcesoContiguo();
                            t_proceso = Integer.parseInt(JOptionPane.showInputDialog("Tamaño del proceso " + (i + 1)));
                            proces.setTamanoProceso(t_proceso);
                            proceso.add(proces);
                        }
                        archivo = new Archivos(proceso, tablaContiguo, tablaVirtual, n_marcos);
                    }
                } catch (HeadlessException | NumberFormatException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
                bloques.setText("");
                procesos.setText("");
            }
        });

        addMemVirt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (marcos.getText() != null && cadRef.getText() != null) {
                        int t_cadRef /*t_MemPrinc, t_Pag,*/;
                        String ref;
                        n_marcos = Integer.parseInt(marcos.getText());
                        if (n_marcos > 7) {
                            JOptionPane.showMessageDialog(null, "El limite de marcos es 7");
                        } else {
                            t_cadRef = Integer.parseInt(cadRef.getText());
                            if (t_cadRef == 0) {
                                JOptionPane.showMessageDialog(null, "Tamaño de cadena no valido");
                            } else {

                                for (int i = 0; i < t_cadRef; i++) {
                                    ElemTablaVirtual EleV = new ElemTablaVirtual(n_marcos);
                                    EleV.setTiempo(i + 1);
                                    ref = JOptionPane.showInputDialog("Cadena de Referencia " + (i + 1));
                                    EleV.setReferencia(ref);
                                    tablaVirtual.add(EleV);
                                }

                                modelVirtual.addColumn("Tiempo");
                                modelVirtual.addColumn("Referencia");

                                for (int i = 0; i < n_marcos; i++) {
                                    modelVirtual.addColumn("Marco " + i);
                                }

                                modelVirtual.addColumn("Fallo");

                                add(scrollPaneVirtual);
                            }
                        }
                        archivo = new Archivos(proceso, tablaContiguo, tablaVirtual, n_marcos);
                    }
                } catch (HeadlessException | NumberFormatException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
                marcos.setText("");
                //tPag.setText("");
                //tMemPrinc.setText("");
                cadRef.setText("");
            }
        });

        reset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                canvas.removeAll();
                tablaVirtual.clear();
                tablaContiguo.clear();
                rectangulosLlenado.clear();
                proceso.clear();
                textAlgo.setText("");
                TAmapaylist.setText("");
                fallas.setText("Fallas: ");
                fragInterna.setText("Fragmentacion interna: ");
                rend.setText("Rendimiento: ");
                //reiniciar tabla aqui------------------------------------------
                for (int i = 0; i < tableContigua.getRowCount(); i++) {
                    modelContigua.removeRow(i);
                    i -= 1;
                }

                while (tableVirtual.getColumnCount() > 0) {
                    try {
                        modelVirtual.removeRow(0);
                    } catch (ArrayIndexOutOfBoundsException ex) {
                        // No hay más columnas que eliminar
                        break;
                    }
                }

                while (tableVirtual.getColumnCount() > 0) {
                    try {
                        modelVirtual.setColumnCount(tableVirtual.getColumnCount() - 1);
                    } catch (ArrayIndexOutOfBoundsException ex) {
                        // No hay más columnas que eliminar
                        break;
                    }
                }
                remove(scrollPaneVirtual);
                add(scrollPaneDefVirtual);
                memContigua.doClick();
                //repaint();
            }
        });
        
        guardarC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tablaContiguo.isEmpty() && proceso.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos");
                }
                else{
                    archivo = new Archivos(proceso, tablaContiguo, tablaVirtual, n_marcos);
                    archivo.guardarContiguo();
                }
            }
        });
        
        guardarV.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tablaVirtual.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos");
                }
                else{
                    archivo = new Archivos(proceso, tablaContiguo, tablaVirtual, n_marcos);
                    archivo.guardarVirtual();
                }
            }
        });
        
        cargarC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (tablaContiguo.isEmpty() && proceso.isEmpty()) {
                    archivo = new Archivos(proceso, tablaContiguo, tablaVirtual, n_marcos);
                    archivo.cargarContiguo();
                    memContigua.doClick();
                }
                else
                    JOptionPane.showMessageDialog(null, "Ya esta ejecutando un archivo");
            }
        });
        
        cargarV.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                if (tablaVirtual.isEmpty()) {
                    archivo = new Archivos(proceso, tablaContiguo, tablaVirtual, n_marcos);
                    archivo.cargarVirtual();
                    modelVirtual.addColumn("Tiempo");
                    modelVirtual.addColumn("Referencia");
                    System.out.println("size "+tablaVirtual.size());
                    n_marcos = tablaVirtual.get(0).getNumMarcos();
                    System.out.println("Marcos"+ n_marcos);
                    for (int i = 0; i < n_marcos; i++) {
                        modelVirtual.addColumn("Marco " + i);
                    }

                    modelVirtual.addColumn("Fallo");

                    add(scrollPaneVirtual);
                    memVirtual.doClick();
                }
                else
                    JOptionPane.showMessageDialog(null, "Ya esta ejecutando un archivo");
            }
        });

        //Algoritmos y Menu*****************************************************************
        primer_ajuste.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tablaContiguo.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese Datos");
                    } else {
                        //reiniciar tabla aqui------------------------------------------
                        rectangulosLlenado.clear();
                        for (int i = 0; i < tableContigua.getRowCount(); i++) {
                            modelContigua.removeRow(i);
                            i -= 1;
                        }
                        ArrayList<ElemTablaContigua> auxTabla = new ArrayList<>();
                        for (ElemTablaContigua ele : tablaContiguo) {
                            ElemTablaContigua newElem = new ElemTablaContigua();
                            newElem.setFrg_Interna(ele.getFrg_Interna());
                            newElem.setUsado(ele.getUsado());
                            newElem.setTamanoBloque(ele.getTamanoBloque());
                            auxTabla.add(newElem);
                        }

                        ArrayList<ProcesoContiguo> auxProceso = new ArrayList<>();
                        for (ProcesoContiguo prc : proceso) {
                            ProcesoContiguo newProceso = new ProcesoContiguo();
                            newProceso.setPosicion(prc.getPosicion());
                            newProceso.setTamanoProceso(prc.getTamanoProceso());
                            auxProceso.add(newProceso);
                        }
                        textAlgo.setText("Primer Ajuste");

                        int m = auxTabla.size(), n = auxProceso.size();
                        int i, j, frgInt, t_proc, t_Bloque;

                        for (i = 0; i < n; i++) {
                            auxProceso.get(i).setPosicion(-1);
                        }
                        for (i = 0; i < m; i++) {
                            auxTabla.get(i).setFrg_Interna(auxTabla.get(i).tamanoBloque);
                            auxTabla.get(i).setUsado(-1);
                        }
                        for (i = 0; i < n; i++) {
                            for (j = 0; j < m; j++) {
                                if ((auxProceso.get(i).getPosicion() == -1) && (auxTabla.get(j).getTamanoBloque() >= auxProceso.get(i).getTamanoProceso()) && (auxTabla.get(j).getUsado() == -1)) {
                                    auxTabla.get(j).setUsado(1);
                                    auxProceso.get(i).setPosicion(j);
                                    frgInt = auxTabla.get(j).getFrg_Interna();
                                    t_proc = auxProceso.get(i).getTamanoProceso();
                                    frgInt -= t_proc;
                                    auxTabla.get(j).setFrg_Interna(frgInt);
                                    t_Bloque = auxTabla.get(j).getTamanoBloque();
                                    t_Bloque -= t_proc;
                                    auxTabla.get(j).setTamanoBloque(t_Bloque);
                                }
                            }
                        }

                        int sumaFragmentacionInt = 0;
                        //Llenar tabla

                        for (i = 0; i < n; i++) {
                            if (auxProceso.get(i).getPosicion() != -1) {
                                Object[] rowData = {i + 1, auxProceso.get(i).getTamanoProceso(),
                                    auxProceso.get(i).getPosicion() + 1, auxTabla.get(auxProceso.get(i).getPosicion()).getFrg_Interna()};
                                modelContigua.addRow(rowData);
                                sumaFragmentacionInt += auxTabla.get(auxProceso.get(i).getPosicion()).getFrg_Interna();
                            } else {
                                Object[] rowData = {String.valueOf(i + 1), String.valueOf(auxProceso.get(i).getTamanoProceso()), "No Alogado", "--"};
                                modelContigua.addRow(rowData);
                            }
                        }
                        fragInterna.setText("Fragmentacion interna: "+String.valueOf(sumaFragmentacionInt));
                        
//Vista Grafica ====================================================================================0
                        canvas.removeAll();
                        frame.remove(canvas);
                        canvas.setLayout(null);
                        
                        textoMemGraph = new JLabel("SO");
                        textoMemGraph.setBounds(160, 52, 180, 15);
                        canvas.add(textoMemGraph);
                        //Aqui llenar la memoria
                        
                        ArrayList<ElemListLigada> listAux = new ArrayList<ElemListLigada>();
                        int n_bloque = 0, numProcess = 0;
                        
                        
                        for (int p = 0; p < tableContigua.getRowCount(); p++) {
                            Object nProceso = modelContigua.getValueAt(p, 0);
                            Object nBloque = modelContigua.getValueAt(p, 2);

                            if (nProceso instanceof Integer) {
                                numProcess = (int) nProceso;
                            } else if (nProceso instanceof String) {
                                numProcess = Integer.parseInt((String) nProceso);
                            }
                            
                            if (nBloque instanceof Integer) {
                                n_bloque = (int) nBloque;
                            } else if (nBloque instanceof String) {
                                try {
                                    n_bloque = Integer.parseInt((String) nBloque);
                                } catch (NumberFormatException ex) {
                                    n_bloque = -1;
                                }
                            }

                            ElemListLigada elemento = new ElemListLigada();
                            elemento.setNumProcess(numProcess);
                            elemento.setIni_t_bloque(n_bloque);

                            listAux.add(elemento);
                        }
                        //GRAFICO
                        int y = 80;
                        for (int w = 0; w < tablaContiguo.size(); w++) {
                            int rectWidth = 300;
                            int rectHeight = 445 / tablaContiguo.size();
                            int textY = y + (rectHeight / 2) - 7;

                            boolean procesoEncontrado = false; // Flag para verificar si se encontró un proceso.
                            int procesoNumero = -1; // Almacena el número de proceso encontrado.

                            for (int k = 0; k < listAux.size(); k++) {
                                if (listAux.get(k).getIni_t_bloque() == w + 1) {
                                    procesoNumero = listAux.get(k).getNumProcess(); // Almacena el número de proceso.
                                    procesoEncontrado = true;
                                    break; // Sal del bucle interno si se encuentra el proceso.
                                }
                            }

                            if (procesoEncontrado) {
                                System.out.println(procesoNumero); // Imprime el número de proceso encontrado.
                            } else {
                                System.out.println("Libre");
                            }

                            // Agrega el rectángulo y el texto, independientemente de si se encontró un proceso o no.
                            Rectangulo rectangulo = procesoEncontrado
                                    ? new Rectangulo(rectWidth, rectHeight, new Color((int) (Math.random() * 150) + 50, (int) (Math.random() * 150) + 50, (int) (Math.random() * 150) + 50))
                                    : new Rectangulo(rectWidth, rectHeight, Color.WHITE);
                            rectangulosLlenado.add(rectangulo);
                            textoMemGraph = procesoEncontrado
                                    ? new JLabel(String.valueOf(procesoNumero)) // Muestra el número de proceso encontrado.
                                    : new JLabel("Libre");
                            textoMemGraph.setBounds(160, textY, 180, 15);
                            canvas.add(textoMemGraph);
                            y += rectHeight;
                            canvas.repaint();
                        }


                        frame.add(canvas);   
                    }

                } catch (HeadlessException | NumberFormatException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });

        mejor_ajuste.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tablaContiguo.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese Datos");
                    } else {
                        //reiniciar tabla aqui------------------------------------------
                        rectangulosLlenado.clear();
                        for (int i = 0; i < tableContigua.getRowCount(); i++) {
                            modelContigua.removeRow(i);
                            i -= 1;
                        }
                        ArrayList<ElemTablaContigua> auxTabla = new ArrayList<>();
                        for (ElemTablaContigua ele : tablaContiguo) {
                            ElemTablaContigua newElem = new ElemTablaContigua();
                            newElem.setFrg_Interna(ele.getFrg_Interna());
                            newElem.setUsado(ele.getUsado());
                            newElem.setTamanoBloque(ele.getTamanoBloque());
                            auxTabla.add(newElem);
                        }

                        ArrayList<ProcesoContiguo> auxProceso = new ArrayList<>();
                        for (ProcesoContiguo prc : proceso) {
                            ProcesoContiguo newProceso = new ProcesoContiguo();
                            newProceso.setPosicion(prc.getPosicion());
                            newProceso.setTamanoProceso(prc.getTamanoProceso());
                            auxProceso.add(newProceso);
                        }
                        textAlgo.setText("Mejor Ajuste");

                        int m = tablaContiguo.size(), n = proceso.size();
                        int i, j, frgInt, t_proc, t_Bloque;

                        for (i = 0; i < n; i++) {
                            auxProceso.get(i).setPosicion(-1);
                        }
                        for (i = 0; i < m; i++) {
                            auxTabla.get(i).setFrg_Interna(auxTabla.get(i).tamanoBloque);
                        }
                        for (i = 0; i < n; i++) {
                            int mejor = -1;
                            for (j = 0; j < m; j++) {
                                if (auxProceso.get(i).getPosicion() == -1 && auxTabla.get(j).getTamanoBloque() >= auxProceso.get(i).getTamanoProceso()) {
                                    if (mejor == -1) {
                                        mejor = j;
                                    } else {
                                        if (auxTabla.get(mejor).getTamanoBloque() > auxTabla.get(j).getTamanoBloque()) {
                                            mejor = j;
                                        }
                                    }
                                }
                            }
                            if (mejor != -1) {
                                auxProceso.get(i).setPosicion(mejor);
                                frgInt = auxTabla.get(mejor).getFrg_Interna();
                                t_proc = auxProceso.get(i).getTamanoProceso();
                                frgInt -= t_proc;
                                auxTabla.get(mejor).setFrg_Interna(frgInt);
                                t_Bloque = auxTabla.get(mejor).getTamanoBloque();
                                t_Bloque -= t_proc;
                                auxTabla.get(mejor).setTamanoBloque(t_Bloque);
                            }
                        }
                        int sumaFragmentacionInt = 0;
                        //Llenar tabla

                        for (i = 0; i < n; i++) {
                            if (auxProceso.get(i).getPosicion() != -1) {
                                Object[] rowData = {i + 1, String.valueOf(auxProceso.get(i).getTamanoProceso()),
                                    auxProceso.get(i).getPosicion() + 1, auxTabla.get(auxProceso.get(i).getPosicion()).getFrg_Interna()};
                                modelContigua.addRow(rowData);
                                sumaFragmentacionInt += auxTabla.get(auxProceso.get(i).getPosicion()).getFrg_Interna();
                            } else {
                                Object[] rowData = {String.valueOf(i + 1), String.valueOf(auxProceso.get(i).getTamanoProceso()), "No Alogado", "--"};
                                modelContigua.addRow(rowData);
                            }
                        }
                        fragInterna.setText("Fragmentacion interna: "+String.valueOf(sumaFragmentacionInt));
                        // Vista Grafica == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == 0
                        canvas.removeAll();
                        frame.remove(canvas);
                        canvas.setLayout(null);

                        textoMemGraph = new JLabel("SO");
                        textoMemGraph.setBounds(160, 52, 180, 15);
                        canvas.add(textoMemGraph);
                        //Aqui llenar la memoria

                        ArrayList<ElemListLigada> listAux = new ArrayList();
                        int n_bloque = 0, numProcess = 0;

                        for (int p = 0; p < tableContigua.getRowCount(); p++) {
                            Object nProceso = modelContigua.getValueAt(p, 0);
                            Object nBloque = modelContigua.getValueAt(p, 2);

                            if (nProceso instanceof Integer) {
                                numProcess = (int) nProceso;
                            } else if (nProceso instanceof String) {
                                numProcess = Integer.parseInt((String) nProceso);
                            }

                            if (nBloque instanceof Integer) {
                                n_bloque = (int) nBloque;
                            } else if (nBloque instanceof String) {
                                try {
                                    n_bloque = Integer.parseInt((String) nBloque);
                                } catch (NumberFormatException ex) {
                                    n_bloque = -1;
                                }
                            }

                            ElemListLigada elemento = new ElemListLigada();
                            elemento.setNumProcess(numProcess);
                            elemento.setIni_t_bloque(n_bloque);

                            listAux.add(elemento);
                        }
                        //GRAFICO
                        int y = 80;
                        for (int w = 0; w < tablaContiguo.size(); w++) {
                            int rectWidth = 300;
                            int rectHeight = 445 / tablaContiguo.size();
                            int textY = y + (rectHeight / 2) - 7;

                            boolean procesoEncontrado = false; // Flag para verificar si se encontró un proceso.
                            int procesoNumero = -1; // Almacena el número de proceso encontrado.

                            for (int k = 0; k < listAux.size(); k++) {
                                if (listAux.get(k).getIni_t_bloque() == w + 1) {
                                    procesoNumero = listAux.get(k).getNumProcess(); // Almacena el número de proceso.
                                    procesoEncontrado = true;
                                    break; // Sal del bucle interno si se encuentra el proceso.
                                }
                            }

                            if (procesoEncontrado) {
                                System.out.println(procesoNumero); // Imprime el número de proceso encontrado.
                            } else {
                                System.out.println("Libre");
                            }

                            // Agrega el rectángulo y el texto, independientemente de si se encontró un proceso o no.
                            Rectangulo rectangulo = procesoEncontrado
                                    ? new Rectangulo(rectWidth, rectHeight, new Color((int) (Math.random() * 150) + 50, (int) (Math.random() * 150) + 50, (int) (Math.random() * 150) + 50))
                                    : new Rectangulo(rectWidth, rectHeight, Color.WHITE);
                            rectangulosLlenado.add(rectangulo);
                            textoMemGraph = procesoEncontrado
                                    ? new JLabel(String.valueOf(procesoNumero)) // Muestra el número de proceso encontrado.
                                    : new JLabel("Libre");
                            textoMemGraph.setBounds(160, textY, 180, 15);
                            canvas.add(textoMemGraph);
                            y += rectHeight;
                            canvas.repaint();
                        }

                        frame.add(canvas);
                    }
                } catch (HeadlessException | NumberFormatException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });

        peor_ajuste.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tablaContiguo.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese Datos");
                    } else {
                        //reiniciar tabla aqui------------------------------------------
                        rectangulosLlenado.clear();
                        for (int i = 0; i < tableContigua.getRowCount(); i++) {
                            modelContigua.removeRow(i);
                            i -= 1;
                        }
                        textAlgo.setText("Peor Ajuste");
                        ArrayList<ElemTablaContigua> auxTabla = new ArrayList<>();
                        for (ElemTablaContigua ele : tablaContiguo) {
                            ElemTablaContigua newElem = new ElemTablaContigua();
                            newElem.setFrg_Interna(ele.getFrg_Interna());
                            newElem.setUsado(ele.getUsado());
                            newElem.setTamanoBloque(ele.getTamanoBloque());
                            auxTabla.add(newElem);
                        }

                        ArrayList<ProcesoContiguo> auxProceso = new ArrayList<>();
                        for (ProcesoContiguo prc : proceso) {
                            ProcesoContiguo newProceso = new ProcesoContiguo();
                            newProceso.setPosicion(prc.getPosicion());
                            newProceso.setTamanoProceso(prc.getTamanoProceso());
                            auxProceso.add(newProceso);
                        }
                        int m = tablaContiguo.size(), n = proceso.size();
                        int i, j, frgInt, t_proc, t_Bloque;

                        for (i = 0; i < n; i++) {
                            auxProceso.get(i).setPosicion(-1);
                        }
                        for (i = 0; i < m; i++) {
                            auxTabla.get(i).setFrg_Interna(auxTabla.get(i).tamanoBloque);
                        }
                        for (i = 0; i < n; i++) {
                            int peor = -1;
                            for (j = 0; j < m; j++) {
                                if (auxProceso.get(i).getPosicion() == -1 && auxTabla.get(j).getTamanoBloque() >= auxProceso.get(i).getTamanoProceso()) {
                                    if (peor == -1) {
                                        peor = j;
                                    } else {
                                        if (auxTabla.get(peor).getTamanoBloque() < auxTabla.get(j).getTamanoBloque()) {
                                            peor = j;
                                        }
                                    }
                                }
                            }
                            if (peor != -1) {
                                auxProceso.get(i).setPosicion(peor);
                                frgInt = auxTabla.get(peor).getFrg_Interna();
                                t_proc = auxProceso.get(i).getTamanoProceso();
                                frgInt -= t_proc;
                                auxTabla.get(peor).setFrg_Interna(frgInt);
                                t_Bloque = auxTabla.get(peor).getTamanoBloque();
                                t_Bloque -= t_proc;
                                auxTabla.get(peor).setTamanoBloque(t_Bloque);
                            }
                        }
                        int sumaFragmentacionInt = 0;
                        //Llenar tabla

                        for (i = 0; i < n; i++) {
                            if (auxProceso.get(i).getPosicion() != -1) {
                                Object[] rowData = {i + 1, String.valueOf(auxProceso.get(i).getTamanoProceso()),
                                    auxProceso.get(i).getPosicion() + 1, auxTabla.get(auxProceso.get(i).getPosicion()).getFrg_Interna()};
                                modelContigua.addRow(rowData);
                                sumaFragmentacionInt += auxTabla.get(auxProceso.get(i).getPosicion()).getFrg_Interna();
                            } else {
                                Object[] rowData = {String.valueOf(i + 1), String.valueOf(auxProceso.get(i).getTamanoProceso()), "No Alogado", "--"};
                                modelContigua.addRow(rowData);
                            }
                        }
                        fragInterna.setText("Fragmentacion interna: "+String.valueOf(sumaFragmentacionInt));
                        // Vista Grafica == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == 0
                        canvas.removeAll();
                        frame.remove(canvas);
                        canvas.setLayout(null);

                        textoMemGraph = new JLabel("SO");
                        textoMemGraph.setBounds(160, 52, 180, 15);
                        canvas.add(textoMemGraph);
                        //Aqui llenar la memoria

                        ArrayList<ElemListLigada> listAux = new ArrayList();
                        int n_bloque = 0, numProcess = 0;

                        for (int p = 0; p < tableContigua.getRowCount(); p++) {
                            Object nProceso = modelContigua.getValueAt(p, 0);
                            Object nBloque = modelContigua.getValueAt(p, 2);

                            if (nProceso instanceof Integer) {
                                numProcess = (int) nProceso;
                            } else if (nProceso instanceof String) {
                                numProcess = Integer.parseInt((String) nProceso);
                            }

                            if (nBloque instanceof Integer) {
                                n_bloque = (int) nBloque;
                            } else if (nBloque instanceof String) {
                                try {
                                    n_bloque = Integer.parseInt((String) nBloque);
                                } catch (NumberFormatException ex) {
                                    n_bloque = -1;
                                }
                            }

                            ElemListLigada elemento = new ElemListLigada();
                            elemento.setNumProcess(numProcess);
                            elemento.setIni_t_bloque(n_bloque);

                            listAux.add(elemento);
                        }
                        //GRAFICO
                        int y = 80;
                        for (int w = 0; w < tablaContiguo.size(); w++) {
                            int rectWidth = 300;
                            int rectHeight = 445 / tablaContiguo.size();
                            int textY = y + (rectHeight / 2) - 7;

                            boolean procesoEncontrado = false; // Flag para verificar si se encontró un proceso.
                            int procesoNumero = -1; // Almacena el número de proceso encontrado.

                            for (int k = 0; k < listAux.size(); k++) {
                                if (listAux.get(k).getIni_t_bloque() == w + 1) {
                                    procesoNumero = listAux.get(k).getNumProcess(); // Almacena el número de proceso.
                                    procesoEncontrado = true;
                                    break; // Sal del bucle interno si se encuentra el proceso.
                                }
                            }

                            if (procesoEncontrado) {
                                System.out.println(procesoNumero); // Imprime el número de proceso encontrado.
                            } else {
                                System.out.println("Libre");
                            }

                            // Agrega el rectángulo y el texto, independientemente de si se encontró un proceso o no.
                            Rectangulo rectangulo = procesoEncontrado
                                    ? new Rectangulo(rectWidth, rectHeight, new Color((int) (Math.random() * 150) + 50, (int) (Math.random() * 150) + 50, (int) (Math.random() * 150) + 50))
                                    : new Rectangulo(rectWidth, rectHeight, Color.WHITE);
                            rectangulosLlenado.add(rectangulo);
                            textoMemGraph = procesoEncontrado
                                    ? new JLabel(String.valueOf(procesoNumero)) // Muestra el número de proceso encontrado.
                                    : new JLabel("Libre");
                            textoMemGraph.setBounds(160, textY, 180, 15);
                            canvas.add(textoMemGraph);
                            y += rectHeight;
                            canvas.repaint();
                        }

                        frame.add(canvas);
                    }
                } catch (HeadlessException | NumberFormatException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });

        siguiente_ajuste.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tablaContiguo.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese Datos");
                    } else {
                        //reiniciar tabla aqui------------------------------------------
                        rectangulosLlenado.clear();
                        for (int i = 0; i < tableContigua.getRowCount(); i++) {
                            modelContigua.removeRow(i);
                            i -= 1;
                        }
                        textAlgo.setText("Siguiente Ajuste");
                        ArrayList<ElemTablaContigua> auxTabla = new ArrayList<>();
                        for (ElemTablaContigua ele : tablaContiguo) {
                            ElemTablaContigua newElem = new ElemTablaContigua();
                            newElem.setFrg_Interna(ele.getFrg_Interna());
                            newElem.setUsado(ele.getUsado());
                            newElem.setTamanoBloque(ele.getTamanoBloque());
                            auxTabla.add(newElem);
                        }

                        ArrayList<ProcesoContiguo> auxProceso = new ArrayList<>();
                        for (ProcesoContiguo prc : proceso) {
                            ProcesoContiguo newProceso = new ProcesoContiguo();
                            newProceso.setPosicion(prc.getPosicion());
                            newProceso.setTamanoProceso(prc.getTamanoProceso());
                            auxProceso.add(newProceso);
                        }

                        int m = tablaContiguo.size(), n = proceso.size();
                        int i, j = 0, t = m - 1, frgInt, t_proc, t_Bloque;

                        for (i = 0; i < n; i++) {
                            auxProceso.get(i).setPosicion(-1);
                        }
                        for (i = 0; i < m; i++) {
                            auxTabla.get(i).setFrg_Interna(auxTabla.get(i).tamanoBloque);
                        }
                        for (i = 0; i < n; i++) {
                            while (j < m) {
                                System.out.println("J "+j);
                                System.out.println("M "+m);
                                if (auxProceso.get(i).getPosicion() == -1 && auxTabla.get(j).getTamanoBloque() >= auxProceso.get(i).getTamanoProceso()) {
                                    auxProceso.get(i).setPosicion(j);
                                    frgInt = auxTabla.get(j).getFrg_Interna();
                                    t_proc = auxProceso.get(i).getTamanoProceso();
                                    frgInt -= t_proc;
                                    auxTabla.get(j).setFrg_Interna(frgInt);
                                    t_Bloque = auxTabla.get(j).getTamanoBloque();
                                    t_Bloque -= t_proc;
                                    auxTabla.get(j).setTamanoBloque(t_Bloque);
                                    t = (j - 1) % m;
                                    break;
                                }
                                if (t == j) {
                                    t = (j - 1) % m;
                                    break;
                                }
                                j = (j + 1) % m;
                            }
                        }
                        int sumaFragmentacionInt = 0;
                        //Llenar tabla

                        for (i = 0; i < n; i++) {
                            if (auxProceso.get(i).getPosicion() != -1) {
                                Object[] rowData = {i + 1, String.valueOf(auxProceso.get(i).getTamanoProceso()),
                                    auxProceso.get(i).getPosicion() + 1, auxTabla.get(auxProceso.get(i).getPosicion()).getFrg_Interna()};
                                modelContigua.addRow(rowData);
                                sumaFragmentacionInt += auxTabla.get(auxProceso.get(i).getPosicion()).getFrg_Interna();
                            } else {
                                Object[] rowData = {String.valueOf(i + 1), String.valueOf(auxProceso.get(i).getTamanoProceso()), "No Alogado", "--"};
                                modelContigua.addRow(rowData);
                            }
                            System.out.println("LISTO");
                        }
                        fragInterna.setText("Fragmentacion interna: "+String.valueOf(sumaFragmentacionInt));
                        // Vista Grafica == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == == 0
                        canvas.removeAll();
                        frame.remove(canvas);
                        canvas.setLayout(null);

                        textoMemGraph = new JLabel("SO");
                        textoMemGraph.setBounds(160, 52, 180, 15);
                        canvas.add(textoMemGraph);
                        //Aqui llenar la memoria

                        ArrayList<ElemListLigada> listAux = new ArrayList();
                        int n_bloque = 0, numProcess = 0;

                        for (int p = 0; p < tableContigua.getRowCount(); p++) {
                            Object nProceso = modelContigua.getValueAt(p, 0);
                            Object nBloque = modelContigua.getValueAt(p, 2);

                            if (nProceso instanceof Integer) {
                                numProcess = (int) nProceso;
                            } else if (nProceso instanceof String) {
                                numProcess = Integer.parseInt((String) nProceso);
                            }

                            if (nBloque instanceof Integer) {
                                n_bloque = (int) nBloque;
                            } else if (nBloque instanceof String) {
                                try {
                                    n_bloque = Integer.parseInt((String) nBloque);
                                } catch (NumberFormatException ex) {
                                    n_bloque = -1;
                                }
                            }

                            ElemListLigada elemento = new ElemListLigada();
                            elemento.setNumProcess(numProcess);
                            elemento.setIni_t_bloque(n_bloque);

                            listAux.add(elemento);
                        }
                        //GRAFICO
                        int y = 80;
                        for (int w = 0; w < tablaContiguo.size(); w++) {
                            int rectWidth = 300;
                            int rectHeight = 445 / tablaContiguo.size();
                            int textY = y + (rectHeight / 2) - 7;

                            boolean procesoEncontrado = false; // Flag para verificar si se encontró un proceso.
                            int procesoNumero = -1; // Almacena el número de proceso encontrado.

                            for (int k = 0; k < listAux.size(); k++) {
                                if (listAux.get(k).getIni_t_bloque() == w + 1) {
                                    procesoNumero = listAux.get(k).getNumProcess(); // Almacena el número de proceso.
                                    procesoEncontrado = true;
                                    break; // Sal del bucle interno si se encuentra el proceso.
                                }
                            }

                            if (procesoEncontrado) {
                                System.out.println(procesoNumero); // Imprime el número de proceso encontrado.
                            } else {
                                System.out.println("Libre");
                            }

                            // Agrega el rectángulo y el texto, independientemente de si se encontró un proceso o no.
                            Rectangulo rectangulo = procesoEncontrado//EVITA LOS COLORES OSCUROS Y MUY CLAROS en new Color
                                    ? new Rectangulo(rectWidth, rectHeight, new Color((int) (Math.random() * 150) + 50, (int) (Math.random() * 150) + 50, (int) (Math.random() * 150) + 50))
                                    : new Rectangulo(rectWidth, rectHeight, Color.WHITE);
                            rectangulosLlenado.add(rectangulo);
                            textoMemGraph = procesoEncontrado
                                    ? new JLabel(String.valueOf(procesoNumero)) // Muestra el número de proceso encontrado.
                                    : new JLabel("Libre");
                            textoMemGraph.setBounds(160, textY, 180, 15);
                            canvas.add(textoMemGraph);
                            y += rectHeight;
                            canvas.repaint();
                        }

                        frame.add(canvas);
                    }
                } catch (HeadlessException | NumberFormatException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });

        fifo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tablaVirtual.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese Datos");
                    } else {
                        remove(scrollPaneDefVirtual);
                        //reiniciar tabla aqui------------------------------------------
                        while (tableVirtual.getColumnCount() > 0) {
                            try {
                                modelVirtual.removeRow(0);
                            } catch (ArrayIndexOutOfBoundsException ex) {
                                // No hay más columnas que eliminar
                                break;
                            }
                        }
                        while (tableVirtual.getColumnCount() > 0) {
                            try {
                                modelVirtual.setColumnCount(tableVirtual.getColumnCount() - 1);
                            } catch (ArrayIndexOutOfBoundsException ex) {
                                // No hay más columnas que eliminar
                                break;
                            }
                        }
                        modelVirtual.addColumn("Tiempo");
                        modelVirtual.addColumn("Referencia");
                        for (int i = 0; i < n_marcos; i++) {
                            modelVirtual.addColumn("Marco " + i);
                        }
                        modelVirtual.addColumn("Fallo");
                        textAlgo.setText("FIFO");
                        Object[] rowData = new Object[3 + n_marcos];
                        ArrayList<ElemTablaVirtual> EleTable = new ArrayList<>();
                        for (ElemTablaVirtual tV : tablaVirtual) {
                            ElemTablaVirtual newEle = new ElemTablaVirtual(n_marcos);
                            newEle.setReferencia(tV.getReferencia());
                            newEle.setTiempo(tV.getTiempo());
                            EleTable.add(newEle);
                        }
                        int fallasPag = 0, fallasAux = 0, s;
                        String temp[] = new String[n_marcos];
                        String auxTemp[] = new String[n_marcos];
                        for (int m = 0; m < n_marcos; m++) {
                            temp[m] = "$";
                        }
                        for (ElemTablaVirtual fifo1 : EleTable) {
                            s = 0;
                            for (int n = 0; n < n_marcos; n++) {
                                if (fifo1.getReferencia().equals(temp[n])) {
                                    s++;
                                    fallasPag--;
                                }
                            }
                            fallasPag++;
                            if (fallasPag == fallasAux) {
                                fifo1.setFallo("");
                            } else {
                                fifo1.setFallo("X");
                                fallasAux++;
                            }
                            if ((fallasPag <= n_marcos) && (s == 0)) {
                                temp[fifo1.tiempo - 1] = fifo1.getReferencia();
                            } else {
                                if (s == 0) {
                                    temp[(fallasPag - 1) % n_marcos] = fifo1.getReferencia();
                                }
                            }
                            //llenado de tabla..............................................................
                            EleTable.get(fifo1.tiempo - 1).setTiempo(fifo1.getTiempo());
                            EleTable.get(fifo1.tiempo - 1).setReferencia(fifo1.getReferencia());
                            for (int n = 0; n < n_marcos; n++) {
                                if (!"$".equals(temp[n])) {
                                    auxTemp[n] = temp[n];
                                } else {
                                    auxTemp[n] = "--";
                                }
                            }
                            fifo1.setMarcos(auxTemp);
                            int i = 0;
                            while (i < 3 + n_marcos) {
                                rowData[i] = fifo1.getTiempo();
                                i++;
                                rowData[i] = fifo1.getReferencia();
                                i++;
                                for (int j = 0; j < n_marcos; j++) {
                                    rowData[i] = fifo1.getMarcos()[j];
                                    i++;
                                }
                                rowData[i] = fifo1.getFallo();
                                i++;
                            }
                            modelVirtual.addRow(rowData);
                            add(scrollPaneVirtual);
                            repaint();
                        }
                        fallas.setText("Fallas: "+String.valueOf(fallasPag));
                        double rendimiento = (1-(Double.valueOf(fallasPag)/Double.valueOf(tablaVirtual.size())))*100;
                        String rendimientoFormat = String.format("%.2f", rendimiento);
                        rend.setText("Rendimiento: "+String.valueOf(rendimientoFormat)+"%");
                    }
                } catch (HeadlessException | NumberFormatException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });

        lru.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tablaVirtual.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese Datos");
                    } else {
                        remove(scrollPaneDefVirtual);
                        //reiniciar tabla aqui------------------------------------------
                        while (tableVirtual.getColumnCount() > 0) {
                            try {
                                modelVirtual.removeRow(0);
                            } catch (ArrayIndexOutOfBoundsException ex) {
                                // No hay más columnas que eliminar
                                break;
                            }
                        }

                        while (tableVirtual.getColumnCount() > 0) {
                            try {
                                modelVirtual.setColumnCount(tableVirtual.getColumnCount() - 1);
                            } catch (ArrayIndexOutOfBoundsException ex) {
                                // No hay más columnas que eliminar
                                break;
                            }
                        }

                        modelVirtual.addColumn("Tiempo");
                        modelVirtual.addColumn("Referencia");

                        for (int i = 0; i < n_marcos; i++) {
                            modelVirtual.addColumn("Marco " + i);
                        }

                        modelVirtual.addColumn("Fallo");

                        textAlgo.setText("LRU");
                        Object[] rowData = new Object[3 + n_marcos];

                        //Inicia Algo LRU
                        int fallasPag = 0, fallasAux = 0, k, l, i, j;
                        int n, flag1, flag2;
                        String fr[], fs[];
                        n = tablaVirtual.size();
                        fr = new String[n_marcos];
                        fs = new String[n_marcos];

                        for (i = 0; i < n_marcos; i++) {
                            fr[i] = "-1";
                        }
                        for (j = 0; j < n; j++) {
                            flag1 = 0;
                            flag2 = 0;
                            for (i = 0; i < n_marcos; i++) {
                                if (fr[i].equals(tablaVirtual.get(j).getReferencia())) {
                                    flag1 = 1;
                                    flag2 = 1;
                                    break;
                                }
                            }
                            if (flag1 == 0) {
                                for (i = 0; i < n_marcos; i++) {
                                    if ("-1".equals(fr[i])) {
                                        fr[i] = tablaVirtual.get(j).getReferencia();
                                        flag2 = 1;
                                        fallasPag++;//*******************
                                        break;
                                    }
                                }
                            }
                            if (flag2 == 0) {
                                for (i = 0; i < n_marcos; i++) {
                                    fs[i] = "0";
                                }
                                for (k = j - 1, l = 1; l <= n_marcos - 1; l++, k--) {
                                    for (i = 0; i < n_marcos; i++) {
                                        if (fr[i].equals(tablaVirtual.get(k).getReferencia())) {
                                            fs[i] = "1";
                                        }
                                    }
                                }
                                for (i = 0; i < n_marcos; i++) {
                                    if ("0".equals(fs[i])) {
                                        index = i;
                                        break;
                                    }
                                }
                                fr[index] = tablaVirtual.get(j).getReferencia();
                                fallasPag++;
                            }
                            if (fallasPag == fallasAux) {
                                tablaVirtual.get(j).setFallo("");
                            } else {
                                tablaVirtual.get(j).setFallo("X");
                                fallasAux++;
                            }
                            //Llenado de tabla
                            int m = 0;
                            String temp[] = new String[n_marcos];
                            for (i = 0; i < n_marcos; i++) {
                                if ("-1".equals(fr[i])) {
                                    temp[i] = "--";
                                } else {
                                    temp[i] = fr[i];
                                }
                            }
                            tablaVirtual.get(j).setMarcos(temp);

                            while (m < 3 + n_marcos) {
                                rowData[m] = tablaVirtual.get(j).getTiempo();
                                m++;
                                rowData[m] = tablaVirtual.get(j).getReferencia();
                                m++;
                                for (int w = 0; w < n_marcos; w++) {
                                    rowData[m] = tablaVirtual.get(j).getMarcos()[w];
                                    m++;
                                }
                                rowData[m] = tablaVirtual.get(j).getFallo();
                                m++;
                            }

                            modelVirtual.addRow(rowData);
                            add(scrollPaneVirtual);
                            repaint();
                        }

                        fallas.setText("Fallas: "+String.valueOf(fallasPag));
                        double rendimiento = (1-(Double.valueOf(fallasPag)/Double.valueOf(tablaVirtual.size())))*100;
                        String rendimientoFormat = String.format("%.2f", rendimiento);
                        rend.setText("Rendimiento: "+String.valueOf(rendimientoFormat) + "%");
                        
                    }
                } catch (HeadlessException | NumberFormatException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });

        /*round_robin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {

                } catch (HeadlessException | NumberFormatException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });*/
        
        vistaGrafica.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tablaContiguo.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese Datos");
                    }
                    if (modelContigua.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(null, "Ejecute Algun algoritmo");
                    } else{
                        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                        frame.setSize(400, 600);
                        frame.setResizable(false);
                        frame.setVisible(true);
                    }
                                        
                } catch (HeadlessException E) {
                    JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });
        
        mapabits.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tablaContiguo.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese Datos");
                    } else {
                        if (modelContigua.getRowCount() == 0) {
                            JOptionPane.showMessageDialog(null, "Ejecute algun algoritmo");
                        } else {
                            // crear mapa de bits
                            ArrayList<Integer> mapabits = new ArrayList<>();
                            ArrayList<ElemListLigada> listAux = new ArrayList();
                            ArrayList<ElemListLigada> listaLigada = new ArrayList();
                            ArrayList<String> binary = new ArrayList();
                            StringBuilder fragmentoActual = new StringBuilder();
                            
                            int t_lista = 0, numProcess = 0, t_proceso = 0, n_bloque = 0;
                            
                            for (int i = 0; i < tablaContiguo.size(); i++) {
                                t_lista += tablaContiguo.get(i).getTamanoBloque();
                            }
                            System.out.println("tamaño de lista: " + t_lista);
                            //Hace que la lista tenga un tamaño al siguiente multiplo de 8 del numero original
                            int t_listamult8 = ((t_lista + 7) / 8) * 8;
                            System.out.println("tamaño de lista en multiplo de 8: " + t_listamult8);
                            
                            for (int i = 0; i < t_listamult8; i++) {
                                mapabits.add(0);
                            }
                            //crear mapa de bits
                            
                            for (int i = 0; i < tableContigua.getRowCount(); i++) {
                                Object valor1 = modelContigua.getValueAt(i, 0);
                                Object valor2 = modelContigua.getValueAt(i, 1);
                                Object valor3 = modelContigua.getValueAt(i, 2);

                                if (valor1 instanceof Integer) {
                                    numProcess = (int) valor1;
                                } else if (valor1 instanceof String) {
                                    numProcess = Integer.parseInt((String) valor1);
                                }

                                if (valor2 instanceof Integer) {
                                    t_proceso = (int) valor2;
                                } else if (valor2 instanceof String) {
                                    t_proceso = Integer.parseInt((String) valor2);
                                }

                                if (valor3 instanceof Integer) {
                                    n_bloque = (int) valor3;
                                } else if (valor3 instanceof String) {
                                    try {
                                        n_bloque = Integer.parseInt((String) valor3);
                                    } catch (NumberFormatException ex) {
                                        // Manejar el caso en el que el String no sea un número válido
                                        n_bloque = -1;
                                    }
                                }

                                ElemListLigada elemento = new ElemListLigada();
                                elemento.setNumProcess(numProcess);
                                elemento.setIni_t_bloque(n_bloque);
                                elemento.setT_proc(t_proceso);

                                listAux.add(elemento);
                            }
                            //Crear Lista Ligadada

                            for (ElemListLigada listAux1 : listAux) {
                                if (listAux1.getIni_t_bloque() != -1) {
                                    int fin = 0;
                                    int index = 0;

                                    for (int i = 0; i < listAux1.getIni_t_bloque(); i++) {
                                        fin += tablaContiguo.get(i).getTamanoBloque();
                                        index = i;
                                    }
                                    int inicio = fin - tablaContiguo.get(index).getTamanoBloque();
                                    fin = inicio + listAux1.getT_proc();

                                    ElemListLigada elemento = new ElemListLigada();
                                    elemento.setNumProcess(listAux1.getNumProcess());
                                    elemento.setIni_t_bloque(inicio);
                                    elemento.setFin(fin);
                                    elemento.setT_proc(listAux1.getT_proc());

                                    listaLigada.add(elemento);

                                }
                            }
                            for (ElemListLigada listaLigada1 : listaLigada) {
                                for (int i = listaLigada1.getIni_t_bloque(); i < listaLigada1.getFin(); i++) {
                                    mapabits.set(i, 1);
                                }
                            }
                            String textArea = "\t MAPA DE BITS \n";
                            for (int i = 0; i < mapabits.size(); i++) {
                                textArea+=mapabits.get(i);
                                if ((i+1) % 8 == 0) {
                                    textArea+=" ";
                                }
                                if ((i+1) % 32 == 0) {
                                    textArea+="\n";
                                }
                            }
                            
                            
                            for (int i = 0; i < mapabits.size(); i++) {
                                fragmentoActual.append(mapabits.get(i));
                                
                                if (fragmentoActual.length() == 8) {
                                    binary.add(fragmentoActual.toString());
                                    fragmentoActual.setLength(0); // Reinicia el StringBuilder
                                }
                            }
                            textArea+="\n\n";
                            for (int i = 0;i < binary.size(); i++) {
                                int valorDecimal = Integer.parseInt(binary.get(i), 2);
                                textArea += valorDecimal + "\t";
                                if ((i+1) % 4 == 0) {
                                    textArea+="\n";
                                }
                            }
                            TAmapaylist.setText(textArea);
                        }
                    }
                } catch (HeadlessException E) {
                    //JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });

        showList.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (tablaContiguo.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Ingrese Datos");
                    } else {
                        if (modelContigua.getRowCount() == 0) {
                            JOptionPane.showMessageDialog(null, "Ejecute algun algoritmo");
                        } else {
                            
                            ArrayList<ElemListLigada> listAux = new ArrayList();
                            ArrayList<ElemListLigada> listaLigada = new ArrayList();
                            int numProcess = 0, t_proceso = 0, n_bloque = 0;
                            
                            for (int i = 0; i < tableContigua.getRowCount(); i++) {
                                Object valor1 = modelContigua.getValueAt(i, 0);
                                Object valor2 = modelContigua.getValueAt(i, 1);
                                Object valor3 = modelContigua.getValueAt(i, 2);
                                
                                if (valor1 instanceof Integer) {
                                    numProcess = (int) valor1;
                                } else if (valor1 instanceof String) {
                                    numProcess = Integer.parseInt((String) valor1);
                                }

                                if (valor2 instanceof Integer) {
                                    t_proceso = (int) valor2;
                                } else if (valor2 instanceof String) {
                                    t_proceso = Integer.parseInt((String) valor2);
                                }

                                if (valor3 instanceof Integer) {
                                    n_bloque = (int) valor3;
                                } else if (valor3 instanceof String) {
                                    try {
                                        n_bloque = Integer.parseInt((String) valor3);
                                    } catch (NumberFormatException ex) {
                                        // Manejar el caso en el que el String no sea un número válido
                                        n_bloque = -1;
                                    }
                                }
                                
                                ElemListLigada elemento = new ElemListLigada();
                                elemento.setNumProcess(numProcess);
                                elemento.setIni_t_bloque(n_bloque);
                                elemento.setT_proc(t_proceso);

                                listAux.add(elemento);
                            }
                            //Crear Lista Ligadada
                            
                            for (ElemListLigada listAux1 : listAux) {
                                if (listAux1.getIni_t_bloque() != -1) {
                                    int fin = 0;
                                    int index = 0;

                                    for (int i = 0; i < listAux1.getIni_t_bloque(); i++) {
                                        fin += tablaContiguo.get(i).getTamanoBloque();
                                        index = i;
                                    }
                                    int inicio = fin - tablaContiguo.get(index).getTamanoBloque();
                                    fin = inicio + listAux1.getT_proc();
                                    
                                    ElemListLigada elemento = new ElemListLigada();
                                    elemento.setNumProcess(listAux1.getNumProcess());
                                    elemento.setIni_t_bloque(inicio);
                                    elemento.setFin(fin);
                                    elemento.setT_proc(listAux1.getT_proc());

                                    listaLigada.add(elemento);
                                    
                                }
                            }
                            String textArea = "\t LISTA LIGADA \n";
                            
                            
                            for (ElemListLigada listaLigada1 : listaLigada) {
                                textArea += "["+listaLigada1.getNumProcess()+"|";
                                textArea += listaLigada1.getIni_t_bloque()+"|";
                                textArea += listaLigada1.getFin()+"|";
                                textArea += listaLigada1.getT_proc()+"]";
                                textArea+="-->";
                                textArea+="\n";
                            }
                            TAmapaylist.setText(textArea);
                        }
                    }
                } catch (HeadlessException E) {
                    //JOptionPane.showMessageDialog(null, "Ingrese Datos Numericos o No Deje Espacios Vacios");
                }
            }
        });
        
    }
    //--------------------------------------------------------------------------
    public static void main(String[] args) {
        AjustesGrafico frame = new AjustesGrafico();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
