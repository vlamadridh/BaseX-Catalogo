package videogames.db;

import org.basex.core.Context;
import org.basex.core.cmd.CreateDB;
import org.basex.api.client.LocalSession;

public class BaseXConnection {
    private Context context;

    public void init() throws Exception {
        context = new Context();
        new CreateDB("CatalegVideojocs", "src/main/resources/cataleg.xml").execute(context);
    }

    public LocalSession getSession() throws Exception {
        return new LocalSession(context);
    }

    public void close() {
        if (context != null) {
            context.close();
        }
    }
}
