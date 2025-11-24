import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JTextField txtId;
    private JComboBox cboProducto;
    private JTextField txtPrecio;
    private JSpinner spnCantidad;
    private JButton btnAgregar;
    private JList lstRegistro;
    private JButton btnMostrar;
    private JTextField txtId2;
    private JComboBox cboProducto2;
    private JTextField txtPrecio2;
    private JSpinner spnCantidad2;
    private JButton btnEditar;

    int codigo=0;
    Inventario inventario1=new Inventario();

    public Ventana() {

        SpinnerNumberModel snm=new SpinnerNumberModel(1,1,10,1);
        spnCantidad.setModel(snm);
        spnCantidad2.setModel(snm);

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id=Integer.parseInt(txtId.getText());
                String nombre=cboProducto.getSelectedItem().toString();;
                float precio = Float.parseFloat(txtPrecio.getText());
                int cantidad=Integer.parseInt(spnCantidad.getValue().toString());

                if(id<=codigo){
                    JOptionPane.showMessageDialog(null,"Id no valido");
                }else{
                    Producto p=new Producto(nombre,precio,cantidad,id);
                    inventario1.agregar(p);
                    JOptionPane.showMessageDialog(null,"Venta Agregada");
                    codigo=id;
                }
            }
        });

        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DefaultListModel dlm=new DefaultListModel<>();
                for(Producto p:inventario1.todos()){
                    dlm.addElement(p.toString());
                }
                lstRegistro.setModel(dlm);
            }
        });

        lstRegistro.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(lstRegistro.getSelectedIndex()!=-1){
                    int indice=lstRegistro.getSelectedIndex();
                    Producto seleccionado=inventario1.todos().get(indice);
                    txtId2.setText(""+seleccionado.getId());
                    cboProducto2.setSelectedItem(seleccionado.getNombre());
                    txtPrecio2.setText(String.valueOf(seleccionado.getPrecio()));
                    spnCantidad2.setValue(seleccionado.getCantidad());
                    JOptionPane.showMessageDialog(null,"Revise los datos");
                }
            }
        });

        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id=Integer.parseInt(txtId2.getText());
                String nombre=cboProducto2.getSelectedItem().toString();;
                float precio = Float.parseFloat(txtPrecio2.getText());
                int cantidad=Integer.parseInt(spnCantidad2.getValue().toString());

                Producto editar=new Producto(nombre,precio,cantidad,id);
                if(inventario1.editar(id,editar)){
                    JOptionPane.showMessageDialog(null,"Edición correcta, muestre los datos");
                }else {
                    JOptionPane.showMessageDialog(null,"No existe el id");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
