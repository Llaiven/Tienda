import java.util.ArrayList;
import java.util.List;

public class Inventario {
    List<Producto> listado;

    public Inventario(){
        listado=new ArrayList<Producto>();
    }

    public void agregar(Producto producto){
        listado.add(producto);
    }

    public boolean editar(int id, Producto producto){
        int i=0;
        int s=listado.size()-1;
        int c;

        while (i<=s){
            c=(i+s)/2;
            if(listado.get(c).getId()==id){
                listado.set(c,producto);
                return true;
            } else if (id<listado.get(c).getId()) {
                s=c-1;
            } else {
                i=c+1;
            }
        }
        return false;
    }

    public List<Producto> todos(){
        return listado;
    }
}
