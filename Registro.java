import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Registro {
    private Map<Integer, Avenger> mapaAvengers;

    public Registro() {
        this.mapaAvengers = new HashMap<>();
    }

    public void registrar(Avenger a) {
        if (mapaAvengers.containsKey(a.getId())) {
            throw new IllegalArgumentException("Ya existe un Avenger con ese ID.");
        }
        mapaAvengers.put(a.getId(), a);
    }

    public void modificar(Avenger a) {
        if (!mapaAvengers.containsKey(a.getId())) {
            throw new IllegalArgumentException("No se encontró un Avenger con ese ID.");
        }
        mapaAvengers.put(a.getId(), a);
    }

    public Avenger buscarPorId(int id) {
        return mapaAvengers.get(id);
    }

    public List<Avenger> obtenerTodos() {
        return new ArrayList<>(mapaAvengers.values());
    }

    public boolean existeId(int id) {
        return mapaAvengers.containsKey(id);
    }
}