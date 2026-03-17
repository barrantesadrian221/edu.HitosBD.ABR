
/*
 *AVISO: HITO 4 daba problemas constantemente y ha sido solucionado con la inteligencia artificial (puede que haya modificado más parte de codigo a su forma sin yo darme cuenta) 
 */

package controladores;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTabbedPane;
import javax.swing.JScrollPane;
import java.awt.Component;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.Rectangle;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.*;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JComboBox;

public class HitosBD2 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private final JPanel panelEmpleados = new JPanel();
	private JTextField ProductoText;
	private JTextField PrecioText;
	private JTextField StockText;
	

	private JTextPane textPaneStockTotal;
	private JComboBox<Object> filtroPaises;
	private JLabel lblMuestraAlmacen;
	private JTextArea areaSinProductos; 

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					HitosBD2 frame = new HitosBD2("admin", "00:00");
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public HitosBD2(String usuarios, String hora) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 441, 312);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(0, -5, 436, 268);
		contentPane.add(tabbedPane);
		tabbedPane.addTab("Listado y +Empleados", null, panelEmpleados, null);
		panelEmpleados.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(16, 0, 237, 200);
		scrollPane.setAlignmentX(20.0f);
		scrollPane.setAlignmentY(20.0f);
		panelEmpleados.add(scrollPane);
		
		JTextArea ListaEmpleados = new JTextArea();
		scrollPane.setViewportView(ListaEmpleados);
		
		JLabel lblNewLabel_1 = new JLabel("LISTADO(10 usuarios)");
		lblNewLabel_1.setBounds(new Rectangle(53, 0, 0, 0));
		lblNewLabel_1.setAlignmentX(52.0f);
		scrollPane.setColumnHeaderView(lblNewLabel_1);
		
		JLabel labelUsuarioInfo = new JLabel("Usuario:  " + usuarios);
		labelUsuarioInfo.setBounds(10, 215, 150, 14); 
		panelEmpleados.add(labelUsuarioInfo);
		
		JLabel LabelHoraInfo = new JLabel("Hora acceso: " + hora); 
		LabelHoraInfo.setBounds(174, 215, 200, 14); 
		panelEmpleados.add(LabelHoraInfo);
		
		JLabel lblAdmin = new JLabel("ADMIN MODE");
		lblAdmin.setBounds(309, 48, 112, 14);
		panelEmpleados.add(lblAdmin);
		//Añadir empleado hito 2
		JButton btnAnadir = new JButton("AÑADIR");
		btnAnadir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				anadirEmpleado(ListaEmpleados);
			}
		});
		btnAnadir.setBounds(259, 105, 79, 22);
		panelEmpleados.add(btnAnadir);
		//Eliminar empleado hito 2
		JButton btnEliminar = new JButton("ELIMINAR");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				eliminarEmpleado(ListaEmpleados);
			}
		});
		btnEliminar.setBounds(343, 105, 88, 22);
		panelEmpleados.add(btnEliminar);
		
		if (!usuarios.equalsIgnoreCase("admin")) {
			btnAnadir.setVisible(false);
			btnEliminar.setVisible(false);
			lblAdmin.setVisible(false);
		}
		
		JPanel panelProductos = new JPanel();
		tabbedPane.addTab("HIto3", null, panelProductos, null);
		panelProductos.setLayout(null);
		
		JLabel lblProducto = new JLabel("Producto:");
		lblProducto.setBounds(102, 26, 60, 14);
		panelProductos.add(lblProducto);
		
		ProductoText = new JTextField();
		ProductoText.setBounds(172, 23, 96, 20);
		panelProductos.add(ProductoText);
		ProductoText.setColumns(10);
		
		JLabel lblPrecio = new JLabel("Precio:");
		lblPrecio.setBounds(114, 75, 48, 14);
		panelProductos.add(lblPrecio);
		
		PrecioText = new JTextField();
		PrecioText.setBounds(172, 72, 96, 20);
		panelProductos.add(PrecioText);
		PrecioText.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Stock:");
		lblNewLabel.setBounds(114, 121, 48, 14);
		panelProductos.add(lblNewLabel);
		
		StockText = new JTextField();
		StockText.setColumns(10);
		StockText.setBounds(172, 118, 96, 20);
		panelProductos.add(StockText);
		//Añadir un producto hito 3
		JButton btnanadirProd = new JButton("AÑADIR");
		btnanadirProd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				anadirProducto();
			}
		});
		btnanadirProd.setBounds(52, 180, 124, 22);
		panelProductos.add(btnanadirProd);
		//Aplicar descuento a los productos hito 3
		JButton btnDescuento = new JButton("Aplicar Descuento");
		btnDescuento.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				aplicarDescuento();
			}
		});
		btnDescuento.setBounds(215, 180, 178, 22);
		panelProductos.add(btnDescuento);
		
		JLabel labelUsuarioInfo_1 = new JLabel("Usuario: " + usuarios );
		labelUsuarioInfo_1.setBounds(12, 215, 150, 14);
		panelProductos.add(labelUsuarioInfo_1);
		
		JLabel LabelHoraInfo_1 = new JLabel("Hora acceso: " + hora);
		LabelHoraInfo_1.setBounds(154, 215, 200, 14);
		panelProductos.add(LabelHoraInfo_1);
		
		JPanel panelFiltradoPais = new JPanel();
		tabbedPane.addTab("Hito4", null, panelFiltradoPais, null);
		panelFiltradoPais.setLayout(null);
		
		
		textPaneStockTotal = new JTextPane();
		textPaneStockTotal.setBounds(195, 30, 101, 20);
		panelFiltradoPais.add(textPaneStockTotal);
		
		
		filtroPaises = new JComboBox<>();
		filtroPaises.setBounds(90, 28, 73, 22);
		panelFiltradoPais.add(filtroPaises);
		
		filtroPaises.addItem("España");
		filtroPaises.addItem("Portugal");
		filtroPaises.addItem("Francia");
		
		
		lblMuestraAlmacen = new JLabel("Almacen");
		lblMuestraAlmacen.setBounds(172, 137, 190, 14);
		panelFiltradoPais.add(lblMuestraAlmacen);
		
		JLabel lblNewLabel_3 = new JLabel("Almacen con más unidades es:");
		lblNewLabel_3.setBounds(9, 137, 165, 14);
		panelFiltradoPais.add(lblNewLabel_3);
		//Inicia busqueda del almacen hito 4
		JButton btnNewButton = new JButton("Iniciar Busqueda");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String pais = filtroPaises.getSelectedItem().toString();
                iniciarBusquedaAlmacen(pais);
			}
		});
		btnNewButton.setBounds(111, 179, 165, 22);
		panelFiltradoPais.add(btnNewButton);
		
		JScrollPane paneSinProd = new JScrollPane();
		paneSinProd.setBounds(337, 62, 84, 138);
		panelFiltradoPais.add(paneSinProd);
		
		
		areaSinProductos = new JTextArea();
		paneSinProd.setViewportView(areaSinProductos);
		
		JLabel lblNewLabel_2 = new JLabel("sin productos");
		paneSinProd.setColumnHeaderView(lblNewLabel_2);
		
		JLabel labelUsuarioInfo_1_1 = new JLabel("Usuario: " + usuarios);
		labelUsuarioInfo_1_1.setBounds(14, 220, 150, 14);
		panelFiltradoPais.add(labelUsuarioInfo_1_1);
		
		JLabel LabelHoraInfo_1_1 = new JLabel("Hora acceso: " + hora);
		LabelHoraInfo_1_1.setBounds(152, 221, 200, 14);
		panelFiltradoPais.add(LabelHoraInfo_1_1);
		
		mostrarLista(ListaEmpleados);
	}
/**
 * Metodo que muestra la lista de empleaods
 * @param areaEmpleados
 */
	public void mostrarLista(JTextArea areaEmpleados) {
		ConexionBD mysql = new ConexionBD();
		Connection cn2 = mysql.getConnection();
		if (cn2 != null) {
			try {
				String sql = "SELECT nombre, departamento FROM empleados ORDER BY nombre ASC LIMIT 10";
				Statement st = cn2.createStatement();
				ResultSet resultado = st.executeQuery(sql);
				areaEmpleados.setText("NOMBRE\t\tDEP.\n-----------------------------------------\n");
				while (resultado.next()) {
					areaEmpleados.append(resultado.getString("nombre") + "\t\t" + resultado.getString("departamento") + "\n");
				}
				mysql.close();
			} catch (SQLException e) {
				areaEmpleados.setText("Error SQL: " + e.getMessage());
			}
		}
	}
/**
 * Metodo que cumple la funcion de que el administrador añade empleados 
 * @param area
 * @author ABR
 */
	public void anadirEmpleado(JTextArea area) {
	    String nombre = JOptionPane.showInputDialog("Escribe el nombre del nuevo empleado:");
	    String depto = JOptionPane.showInputDialog("¿A qué departamento pertenece?");

	    if (nombre != null && depto != null) {
	        ConexionBD mysql = new ConexionBD();
	        Connection cn3 = mysql.getConnection(); 
	        if (cn3 != null) {
	            try {
	                String sql = "INSERT INTO empleados (nombre, departamento) VALUES (?, ?)";
	                PreparedStatement pst = cn3.prepareStatement(sql);
	                pst.setString(1, nombre);
	                pst.setString(2, depto);
	                pst.executeUpdate();
	                JOptionPane.showMessageDialog(null, "Empleado '" + nombre + "' guardado con éxito.");
	                mostrarLista(area); 
	                mysql.close(); 
	            } catch (SQLException e) {
	                JOptionPane.showMessageDialog(null, "Error al guardar en la BD: " + e.getMessage());
	            }
	        }
	    }
	}
	/**
	 * Metodo que cumple la funcion de que el administrador elimine empleados 
	 * @param area
	 * @author ABR
	 */
	public void eliminarEmpleado(JTextArea area) {
	    String nombre = JOptionPane.showInputDialog("Escribe el NOMBRE EXACTO del empleado que quieres eliminar:");
	    if (nombre != null && !nombre.trim().isEmpty()) {
	        int respuesta = JOptionPane.showConfirmDialog(null, "¿Estás seguro de que quieres eliminar a " + nombre + "?", 
	                "Confirmar borrado", JOptionPane.YES_NO_OPTION);
	        
	        if (respuesta == JOptionPane.YES_OPTION) {
	            ConexionBD mysql = new ConexionBD();
	            Connection cn4 = mysql.getConnection();
	            if (cn4!= null) {
	                try {
	                    String sql = "DELETE FROM empleados WHERE nombre = ?";
	                    PreparedStatement pst = cn4.prepareStatement(sql);
	                    pst.setString(1, nombre);
	                    int filasAfectadas = pst.executeUpdate();
	                    if (filasAfectadas > 0) {
	                        JOptionPane.showMessageDialog(null, "Empleado '" + nombre + "' eliminado correctamente.");
	                        mostrarLista(area);
	                    } else {
	                        JOptionPane.showMessageDialog(null, "No se encontró ningún empleado con el nombre: " + nombre);
	                    }
	                    mysql.close();
	                } catch (SQLException e) {
	                    JOptionPane.showMessageDialog(null, "Error al eliminar en la BD: " + e.getMessage());
	                }
	            }
	        }
	    }
	}
	/**
	 *Método que añade un producto 
	 */
	public void anadirProducto() {
	    String nombre = ProductoText.getText();
	    String precioStr = PrecioText.getText();
	    String stockStr = StockText.getText();
	    try {
	        double precio = Double.parseDouble(precioStr);
	        int stock = Integer.parseInt(stockStr);
	        if (precio < 0 || stock < 0) {
	            JOptionPane.showMessageDialog(null, "Error: El precio y el stock no pueden ser negativos.");
	            return;
	        }
	        ConexionBD mysql = new ConexionBD();
	        Connection cn = mysql.getConnection();
	        if (cn != null) {
	            String sql = "INSERT INTO productos (nombre, precio, stock) VALUES (?, ?, ?)";
	            PreparedStatement pst = cn.prepareStatement(sql);
	            pst.setString(1, nombre);
	            pst.setDouble(2, precio);
	            pst.setInt(3, stock);
	            pst.executeUpdate();
	            JOptionPane.showMessageDialog(null, "Producto '" + nombre + "' añadido con éxito.");
	            ProductoText.setText("");
	            PrecioText.setText("");
	            StockText.setText("");
	            mysql.close();
	        }
	    } catch (NumberFormatException e) {
	        JOptionPane.showMessageDialog(null, "Error: Introduce valores numéricos válidos en Precio y Stock.");
	    } catch (SQLException e) {
	        JOptionPane.showMessageDialog(null, "Error de base de datos: " + e.getMessage());
	    }
	}
/**
 * Metodo que aplica los descuentos a todos los productos
 */
	public void aplicarDescuento() {
	    String input = JOptionPane.showInputDialog("Introduce el % de descuento para TODOS los productos:");
	    if (input != null && !input.trim().isEmpty()) {
	        try {
	            double porcentaje = Double.parseDouble(input);
	            if (porcentaje < 0 || porcentaje > 100) {
	                JOptionPane.showMessageDialog(null, "Porcentaje no válido.");
	                return;
	            }
	            ConexionBD mysql = new ConexionBD();
	            Connection cn = mysql.getConnection();
	            if (cn != null) {
	                String sql = "UPDATE productos SET precio = precio * (1 - ? / 100)";
	                PreparedStatement pst = cn.prepareStatement(sql);
	                pst.setDouble(1, porcentaje);
	                int filas = pst.executeUpdate();
	                JOptionPane.showMessageDialog(null, "Se ha aplicado un " + porcentaje + "% de descuento a " + filas + " productos.");
	                mysql.close();
	            }
	        } catch (NumberFormatException e) {
	            JOptionPane.showMessageDialog(null, "Error: Introduce un número válido.");
	        } catch (SQLException e) {
	            JOptionPane.showMessageDialog(null, "Error SQL: " + e.getMessage());
	        }
	    }
	}
	/**
	 * Metodo que inicia la busqueda de almacen segun un pais diciendo el que más stock tiene de ese pais y tambien almacenes sin stock
	 * @param paisSeleccionado
	 */
	public void iniciarBusquedaAlmacen(String paisSeleccionado) {
	    ConexionBD mysql = new ConexionBD();
	    Connection conexion = mysql.getConnection();
	    if (conexion != null) {
	        try {
	            String sqlStock = "SELECT SUM(inventario.cantidad) FROM inventario " +
	                              "JOIN almacenes ON inventario.id_almacen = almacenes.id_almacen " +
	                              "WHERE almacenes.pais = ?";
	            PreparedStatement pst1 = conexion.prepareStatement(sqlStock);
	            pst1.setString(1, paisSeleccionado);
	            ResultSet rs1 = pst1.executeQuery();
	            if (rs1.next()) {
	                textPaneStockTotal.setText("Stock Total: " + rs1.getInt(1) + " unidades");
	            }

	            String sqlMax = "SELECT almacenes.nombre_almacen, SUM(inventario.cantidad) AS total_unidades " +
	                            "FROM inventario " +
	                            "JOIN almacenes ON inventario.id_almacen = almacenes.id_almacen " +
	                            "WHERE almacenes.pais = ? " +
	                            "GROUP BY almacenes.id_almacen " +
	                            "ORDER BY total_unidades DESC LIMIT 1";
	            PreparedStatement pst2 = conexion.prepareStatement(sqlMax);
	            pst2.setString(1, paisSeleccionado);
	            ResultSet rs2 = pst2.executeQuery();
	            if (rs2.next()) {
	            	lblMuestraAlmacen.setText(rs2.getString("nombre_almacen") + " (" + rs2.getInt("total_unidades") + " uds)");
	            } else {
	            	lblMuestraAlmacen.setText("Sin stock registrado");
	            }

	            String sqlVacios = "SELECT almacenes.nombre_almacen FROM almacenes " +
	                               "LEFT JOIN inventario ON almacenes.id_almacen = inventario.id_almacen " +
	                               "WHERE inventario.id_producto IS NULL";
	            Statement st3 = conexion.createStatement();
	            ResultSet rs3 = st3.executeQuery(sqlVacios);
	           
	            areaSinProductos.setText(""); 
	            while (rs3.next()) {
	                areaSinProductos.append("-" + rs3.getString("nombre_almacen") + "\n");
	            }
	            conexion.close();
	        } catch (SQLException ex) {
	            JOptionPane.showMessageDialog(null, "Error al procesar la busqueda " + ex.getMessage());
	        }
	    }
	}
	}
