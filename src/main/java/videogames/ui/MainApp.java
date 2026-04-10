package videogames.ui;

import java.util.Arrays;
import videogames.dao.VideojocDAO;
import videogames.dao.BaseXVideojocDAOImpl;
import videogames.db.BaseXConnection;
import videogames.model.Videojoc;

public class MainApp {

    // Colors i estils de text (ANSI)
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String BOLD = "\u001B[1m";

    public static void main(String[] args) {
        System.out.print("\033[H\033[2J"); // Netejar la consola
        System.out.flush();

        System.out.println(BOLD + PURPLE + "╔══════════════════════════════════════════════════════════╗");
        System.out.println("║ " + YELLOW + "     🚀 SISTEMA DE GESTIÓ DE VIDEOJOCS (BASEX) 🚀" + PURPLE + "         ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝" + RESET);

        BaseXConnection dbConnection = new BaseXConnection();
        try {
            dbConnection.init();
            System.out.println(GREEN + "  [✓] Base de dades inicialitzada correctament." + RESET);

            VideojocDAO dao = new BaseXVideojocDAOImpl(dbConnection);

            printHeader("1. Llistar tots els videojocs");
            for (Videojoc v : dao.llistarTot()) {
                imprimirCardVideojoc(v);
            }

            printHeader("2. Alta d'un videojoc: Super Mario Odyssey");
            Videojoc nouJoc = new Videojoc("v04", "disponible", "Super Mario Odyssey", "Nintendo", 49.99, 2017, Arrays.asList("Nintendo Switch"));
            dao.altaVideojoc(nouJoc);
            imprimirCardVideojoc(dao.cercarPerId("v04"));

            printHeader("3. Afegir plataformes a 'v04' (Emulador PC)");
            dao.afegirPlataforma("v04", "Emulador PC");
            imprimirCardVideojoc(dao.cercarPerId("v04"));

            printHeader("4. Modificar el preu de 'v01' (Zelda) a 39.99 €");
            dao.modificarPreu("v01", 39.99);
            imprimirCardVideojoc(dao.cercarPerId("v01"));

            printHeader("5. Modificar l'estat de 'v02' (God of War) a 'descatalogat'");
            dao.modificarEstat("v02", "descatalogat");
            imprimirCardVideojoc(dao.cercarPerId("v02"));

            printHeader("6. Baixa d'un videojoc ('v03' - Cyberpunk 2077)");
            dao.donarDeBaixa("v03");
            Videojoc eliminat = dao.cercarPerId("v03");
            if (eliminat == null) {
                System.out.println(GREEN + "  [✓] Joc eliminat de la base de dades amb èxit!" + RESET);
            }

            printHeader("7. LLISTAT FINAL DEL CATÀLEG ACTUALITZAT");
            for (Videojoc v : dao.llistarTot()) {
                imprimirCardVideojoc(v);
            }

        } catch (Exception e) {
            System.out.println(RED + "  [!] ERROR: " + e.getMessage() + RESET);
            e.printStackTrace();
        } finally {
            dbConnection.close();
            System.out.println("\n" + CYAN + " 👋 Connexió a la base de dades tancada de forma segura." + RESET);
        }
    }

    private static void printHeader(String title) {
        System.out.println("\n" + BOLD + BLUE + " ▶ " + title.toUpperCase() + RESET);
        System.out.println(BLUE + " ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + RESET);
    }

    private static void imprimirCardVideojoc(Videojoc v) {
        if (v == null) {
            System.out.println(RED + "  ❌ Error: El videojoc no existeix." + RESET);
            return;
        }

        String colorEstat = v.getEstat().equalsIgnoreCase("disponible") ? GREEN : 
                           (v.getEstat().equalsIgnoreCase("esgotat") ? RED : YELLOW);
        
        System.out.println(CYAN + "   ╭────────────────────────────────────────────────────────────╮" + RESET);
        System.out.println(CYAN + "   │ " + BOLD + YELLOW + "🎮 " + v.getTitol() + " (" + v.getAnyLlancament() + ")" + RESET);
        System.out.println(CYAN + "   ├────────────────────────────────────────────────────────────┤" + RESET);
        System.out.println(CYAN + "   │ " + YELLOW + "🏷️  ID     : " + RESET + v.getId());
        System.out.println(CYAN + "   │ " + YELLOW + "🏭 Estudi : " + RESET + v.getDesenvolupador());
        System.out.println(CYAN + "   │ " + YELLOW + "💶 Preu   : " + BOLD + GREEN + v.getPreu() + " €" + RESET);
        System.out.println(CYAN + "   │ " + YELLOW + "📦 Estat  : " + colorEstat + v.getEstat().toUpperCase() + RESET);
        System.out.println(CYAN + "   │ " + YELLOW + "🕹️  Plataf.: " + RESET + String.join(" | ", v.getPlataformes()));
        System.out.println(CYAN + "   ╰────────────────────────────────────────────────────────────╯" + RESET);
    }
}
