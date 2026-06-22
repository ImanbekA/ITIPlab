package gardlelab2;

import org.apache.commons.lang3.StringUtils; //импорт библ аппач
import org.slf4j.Logger; // импорт класс
import org.slf4j.LoggerFactory;
import java.io.InputStream; //класс чт
import java.util.Properties;

public class App {
    private static final Logger logger = LoggerFactory.getLogger(App.class); //создание логгера служ
    
    private static void printBuildPassport() { //метод
        try (InputStream input = App.class.getClassLoader()
                .getResourceAsStream("build-passport.properties")) {
            if (input != null) { //проверка найден ли файл
                Properties props = new Properties();
                props.load(input);
                System.out.println("\n=== BUILD PASSPORT ===");
                props.forEach((k, v) -> System.out.println(k + ": " + v));
                System.out.println("====================\n");
            }
        } catch (Exception e) {
            logger.warn("Could not read build passport");
        }
    }
    
    public static void main(String[] args) {
        printBuildPassport();
        logger.info("Program started");
        
        String testString = "hello world";
        String reversed = StringUtils.reverse(testString);
        String capitalized = StringUtils.capitalize(testString);
        
        System.out.println("Original: " + testString);
        System.out.println("Reversed: " + reversed); //перевор стр
        System.out.println("Capitalized: " + capitalized); //перв букв загл
        
        logger.info("Original: {}", testString);
        logger.info("Reversed: {}", reversed);
        logger.info("Capitalized: {}", capitalized);
        
        logger.info("Program finished");
    }
}