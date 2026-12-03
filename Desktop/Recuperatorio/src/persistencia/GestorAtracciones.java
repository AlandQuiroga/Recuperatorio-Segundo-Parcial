package persistencia;
import entidades.Atraccion;
import excepciones.AtraccionExistenteException;
import java.io.*;
import java.util.*;

public class GestorAtracciones {
    private List<Atraccion> atracciones = new ArrayList<>();
    public List<Atraccion> listar() { return new ArrayList<>(atracciones); }
    public void agregar(Atraccion a) throws AtraccionExistenteException, IOException {
        for (Atraccion actual : atracciones) {
            if (actual.getIdAtraccion() == a.getIdAtraccion()) throw new AtraccionExistenteException("Ya existe una atracción con el ID " + a.getIdAtraccion());
        }
        List<Atraccion> copia = listar();
        copia.add(a);
        guardar(copia);
    }
    public void modificar(Atraccion anterior, Atraccion nueva) throws IOException {
        if (anterior.getIdAtraccion() != nueva.getIdAtraccion()) throw new IllegalArgumentException("No se puede cambiar el ID");
        List<Atraccion> copia = listar();
        copia.set(copia.indexOf(anterior), nueva);
        guardar(copia);
    }
    public void eliminar(Atraccion a) throws IOException {
        List<Atraccion> copia = listar();
        copia.remove(a);
        guardar(copia);
    }
    private void guardar(List<Atraccion> copia) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("atracciones.bin"))) {
            out.writeObject(copia);
        }
        atracciones = copia;
    }
    @SuppressWarnings("unchecked")
    public void cargar() throws IOException, ClassNotFoundException {
        if (!new File("atracciones.bin").exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("atracciones.bin"))) {
            atracciones = (List<Atraccion>) in.readObject();
        }
    }
    public double costoTotalMantenimiento() {
        double total = 0;
        for (Atraccion a : atracciones) total += a.getCostoMantenimiento();
        return total;
    }
    public String exportarAltaCapacidad() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("alta_capacidad.txt"))) {
            for (Atraccion a : atracciones) {
                if (a.getCapacidadMaxima() > 50) { bw.write(a.toString()); bw.newLine(); }
            }
        }
        String contenido = "";
        try (BufferedReader br = new BufferedReader(new FileReader("alta_capacidad.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) contenido += linea + "\n";
        }
        return contenido;
    }
}