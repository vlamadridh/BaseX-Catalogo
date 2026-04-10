package videogames.dao;

import videogames.model.Videojoc;
import java.util.List;

public interface VideojocDAO {
    List<Videojoc> llistarTot();
    Videojoc cercarPerId(String id);
    void altaVideojoc(Videojoc joc);
    void afegirPlataforma(String id, String plataforma);
    void modificarPreu(String id, double nouPreu);
    void modificarEstat(String id, String nouEstat);
    void donarDeBaixa(String id);
}
