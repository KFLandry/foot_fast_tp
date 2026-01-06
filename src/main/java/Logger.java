import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static Logger instance;

    private Logger() {
    }

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        System.out.println("[LOG] " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + ": " + message);
    }

    /*
     * Discussion sur le pattern Singleton :
     *
     * Limites :
     * 1. Couplage fort : Les classes qui utilisent le Singleton sont fortement couplées à l'implémentation concrète du Logger.
     *    Cela rend le code moins flexible et plus difficile à maintenir.
     * 2. Testabilité difficile : Le Singleton introduit un état global qui persiste entre les tests.
     *    Il est difficile de mocker (simuler) le Logger pour tester les classes qui l'utilisent sans effets de bord.
     * 3. Problèmes de concurrence : Bien que la méthode getInstance soit synchronisée ici, l'accès à l'état interne du Logger
     *    dans un environnement multi-thread peut nécessiter une synchronisation supplémentaire pour éviter les conditions de course.
     * 4. Masquage des dépendances : L'utilisation d'un Singleton n'apparaît pas dans la signature des méthodes ou des constructeurs,
     *    ce qui rend les dépendances de la classe moins explicites.
     *
     * Alternatives modernes :
     * 1. Injection de dépendances (Dependency Injection - DI) :
     *    Au lieu d'accéder à l'instance via une méthode statique, on passe l'instance du Logger (souvent définie par une interface)
     *    via le constructeur des classes qui en ont besoin.
     *    Cela permet de remplacer facilement l'implémentation (par exemple, un MockLogger pour les tests) et de découpler le code.
     * 2. Utilisation de frameworks de logging (SLF4J, Log4j, etc.) :
     *    Ces bibliothèques offrent des fonctionnalités avancées (niveaux de log, formatage, sorties multiples) et sont la norme industrielle.
     */
}
