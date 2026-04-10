package videogames.dao;

import videogames.model.Videojoc;
import videogames.db.BaseXConnection;
import org.basex.api.client.LocalQuery;
import org.basex.api.client.LocalSession;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BaseXVideojocDAOImpl implements VideojocDAO {

    private BaseXConnection connection;

    public BaseXVideojocDAOImpl(BaseXConnection connection) {
        this.connection = connection;
    }

    @Override
    public List<Videojoc> llistarTot() {
        List<Videojoc> llista = new ArrayList<>();
        String xquery = "for $j in /cataleg/joc " +
                        "return concat($j/@id, ';', $j/@estat, ';', $j/titol, ';', " +
                        "$j/desenvolupador, ';', $j/preu, ';', $j/any_llancament, ';', " +
                        "string-join($j/plataformes/plataforma, '|'))";
        
        try (LocalSession session = connection.getSession()) {
            session.execute("OPEN CatalegVideojocs");
            try (LocalQuery query = session.query(xquery)) {
                while (query.more()) {
                    String row = query.next();
                    llista.add(parseRow(row));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return llista;
    }

    @Override
    public Videojoc cercarPerId(String id) {
        String xquery = "for $j in /cataleg/joc[@id='" + id + "'] " +
                        "return concat($j/@id, ';', $j/@estat, ';', $j/titol, ';', " +
                        "$j/desenvolupador, ';', $j/preu, ';', $j/any_llancament, ';', " +
                        "string-join($j/plataformes/plataforma, '|'))";
        
        try (LocalSession session = connection.getSession()) {
            session.execute("OPEN CatalegVideojocs");
            try (LocalQuery query = session.query(xquery)) {
                if (query.more()) {
                    String row = query.next();
                    return parseRow(row);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private Videojoc parseRow(String row) {
        String[] parts = row.split(";");
        String id = parts[0];
        String estat = parts[1];
        String titol = parts[2];
        String desenvolupador = parts[3];
        double preu = Double.parseDouble(parts[4]);
        int any = Integer.parseInt(parts[5]);
        List<String> plataformes = new ArrayList<>();
        if (parts.length > 6 && !parts[6].isEmpty()) {
            plataformes = Arrays.asList(parts[6].split("\\|"));
        }
        return new Videojoc(id, estat, titol, desenvolupador, preu, any, plataformes);
    }

    @Override
    public void altaVideojoc(Videojoc joc) {
        StringBuilder plats = new StringBuilder();
        if (joc.getPlataformes() != null) {
            for (String p : joc.getPlataformes()) {
                plats.append("<plataforma>").append(p).append("</plataforma>");
            }
        }
        
        String xquery = "insert node " +
                        "<joc id='" + joc.getId() + "' estat='" + joc.getEstat() + "'>" +
                        "<titol>" + joc.getTitol() + "</titol>" +
                        "<desenvolupador>" + joc.getDesenvolupador() + "</desenvolupador>" +
                        "<preu>" + joc.getPreu() + "</preu>" +
                        "<plataformes>" + plats.toString() + "</plataformes>" +
                        "<any_llancament>" + joc.getAnyLlancament() + "</any_llancament>" +
                        "</joc> " +
                        "into /cataleg";
        
        try (LocalSession session = connection.getSession()) {
            session.execute("OPEN CatalegVideojocs");
            session.query(xquery).execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void afegirPlataforma(String id, String plataforma) {
        String xquery = "insert node <plataforma>" + plataforma + "</plataforma> " +
                        "into //joc[@id='" + id + "']/plataformes";
        
        try (LocalSession session = connection.getSession()) {
            session.execute("OPEN CatalegVideojocs");
            session.query(xquery).execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void modificarPreu(String id, double nouPreu) {
        String xquery = "replace value of node //joc[@id='" + id + "']/preu with '" + nouPreu + "'";
        try (LocalSession session = connection.getSession()) {
            session.execute("OPEN CatalegVideojocs");
            session.query(xquery).execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void modificarEstat(String id, String nouEstat) {
        String xquery = "replace value of node //joc[@id='" + id + "']/@estat with '" + nouEstat + "'";
        try (LocalSession session = connection.getSession()) {
            session.execute("OPEN CatalegVideojocs");
            session.query(xquery).execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void donarDeBaixa(String id) {
        String xquery = "delete node //joc[@id='" + id + "']";
        try (LocalSession session = connection.getSession()) {
            session.execute("OPEN CatalegVideojocs");
            session.query(xquery).execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
