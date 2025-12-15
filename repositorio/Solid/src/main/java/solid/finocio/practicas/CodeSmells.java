package solid.finocio.practicas;

import com.sun.jdi.connect.Connector;

import java.awt.*;
import java.util.Arrays;
import java.util.function.DoubleConsumer;

public class CodeSmells {

    /*
    - G1: MULTIPLES LENGUAJES EN UN FICHERO;
    - No usar dos lenguajes en un mismo fichero. Ej: java + html
     */


    public String getUserProfilePage (User user) {
        return "<html>"
                + "<body>"
                +   "<p>" + user.getFirstName() + "<p>"
                +   "<p>" + user.getLastNamer() + "<p>"
                + "<body>"
                + "<html>";
    }

    /*
    - G2: COMPORTAMIENTO OBVIO NO IMPLEMENTADO;
    - Esperamos que nos convierta "July" a Month.JULY. Tambien esperamos que haga lo mismo con "JULY" y "july"
    - Si el código no hace lo que se espera, se pierde la confianza en él y se debe estar revisando lo que hace cada línea.
    */

    Month month = MonthDate.StringToMonth(String monthName);

    /*
    - G3: COMPORTAMIENTO INCORRECTO EN LOS LÍMITES
    - Este codigo falla en los limites porque si un año es bisiesto retorna 29 dias y no 28.
     */


    private final List <String> thirtyOneDayMonths = Arrays.asList(new String[]) {"january", "march",
    "may", "july", "august", "october", "december"});
    private final List <String> thirtyDayMonths = Arrays.asList(new String[]) {"april", "june",
            "september", "november" });

    public int getNumberOfDays (String monthName) {
        if (thirtyOneDayMonths.contains(monthName.toLowerCase())){
            return 31;
        } else if (thirtyDayMonths.contains(monthName.toLowerCase())){
            return 30;
        } else {
            return 28;
        }
    }

    /*
    - G4: ANULAR MECANISMOS DE SEGURIDAD
    - Deshabilitar warnings del compilador
    - Comentar o ignorar test que están fallando
    - Ignorar los test de plataformas de análisis de código (SonarQube)
     */

    /*
    - G5: DUPLICIDAD
    - La duplicidad en el codigo representa una oportunidad perdida para crear un nueva abstraccion
    - El codigo repetido se puede abstraer en un metodo o incluso en una  clase
    - La duplicidad en varias clases puede indicar la necesidad de una jerarquia
     */

    /*
    - G6: CODIGO EN EL NIVEL DE ABSTRACCION INCORRECTO
    - No todas los vehiculos tienen radio por lo que este metodo no deberia de estar en esta clase
      public void changeRadioChannel(RadioChannel selectedChannel);
     */

    public class Vehicle() {
        public void turnOn();
        public void turnOff();
        public Integer getLeftAutonomyInKm();
        public void changeRadioChannel(RadioChannel selectedChannel);
    }

    /*
    - G7: CLASES BASE DEPENDEN DE LAS DERIVADAS
    - Las clases base no deben saber nada de las derivadas
    - Deberiamos de implementar el metodo de getNumberOfSides en nuestras clases
    - O podemos eliminar la herencia
     */

    public class PlanGeometry {
        /* .... */

        public int getNumberOfSides() {
            if (this instanceof Rectangle) return 4;
            if (this instanceof Triangle) return 3;
        }
    }

    public class Rectangle extends PlanGeometry{ }
    public class Triangle extends PlanGeometry { }

    /*
    - G8: DEMASIADA INFORMACION
    - Los modulos bien definidos tienen interfaces muy pequeñas que permiten hacer mucho con pocos metodos
    - Expon unicamente lo estrictamente necesario
    - En OOP, esconde tus datos, ofrece operaciones
     */

    /*
    - G9: CODIGO MUERTO
    - El codigo que no se ejecuta se debe eliminar inmediatamente
     - Funciones que no se llamn
     - Condiciones en switch/case o if que no se dan nunca
     - Try/cath con excepciones que nuncan se lanzan
    -El software de control de versiones recordara todo
     */

    /*
    - G10: DISTANCIA VERTICAL
    - Las variables y funciones deben estar cerca de donde se usen
     - Las variables locales se deben declarar justo antes de usarlas
     - Las funciones privadas deben estear justo debajo de la primera funciones que las usa
    - No queremos que codigo local este situado a cientos de lineas de donde se usa
     */

    /*
    - G11: INCONSISTENCIA
    - Si haces algo de cierta manera, hazlo siempre de la misma forma
    - Por ejemplo, si utlizas la palabra Procesor en UserRequestProcesor, no crees la clase AdminRequestHandler
    - Si eliges la palabra delete para las eliminaciones, no uses remove
    - La consistencia hace nuestro codigo mas facil de leer.
     */

    /*
    - G12: BASURA
    - Constructores por defecto sin implementacion
    - Getters y setters de absolutamente todas las variables privadas de una clase
    - Variables que no se usan
    - Funcoines que nunca se llaman
     */

    /*
    - G13: ACOPLAMIENTO ARTIFICIAL
    - Los elementos que no dependadn uno del otro no deben estar acoplados
    - El problema de la clase es que tiene dentro la constante PI, si otra clase externa quiere acceder a esta constante
    - tiene que acceder a la clase circulo, por lo que seria mejor tener este valor en una clase como matematicas
     */

    public class Circle {
        public static final Double PI = 3.14159265359;

        private Double radius;

        public Circle(Double radius){
            this.radius = radius;
        }

        public Double getArea() {
            return Circle.PI * radius * radius;
        }
    }

    /*
    - G14: ENVIDIA DEL AMBITO DE OTRA CLASE
    - Los metodos de una clase deben estar interesados en sus propias variables y funciones
    - Esta clase esta interesada en mucha informacion de la clase usuario por lo que deberiamos implementar este metodo
    - en esa dicha clase
     */

    public class GameRankCalculator {

        public Rank calculateRank (User user) {
            Double hoursPlayed = user.getHoursPlayed();
            int gamesPlayed = user.getTotalGames();
            int gamesWon = user.getVictories();

            Double winPercentage = gamesPlayed / gamesWon;
            int rankFromOneToTem = (hoursPlayed * winPercentage) % 10 +1;

            return new Rank (rankFromOneToTem);
        }
    }

    /*
    - G15: FLAGS
    - Una flag como argumento suele indicar que la funcion hace mas de una cosa
    - Debemos refactorizar esta funcion en dos distintas para evitar que reciba un booleano
     */

    private static final Double PREMIUM_DISCOUNT_FACTOR = 0.2;
    private static final Double REGULAR_DISCOUNT_FACTOR = 0.2;

    public Double calculateDiscount (Item item, boolean isPremium) {
        if (isPremium) {
            return item.getPrice() * PREMIUM_DISCOUNT_FACTOR;
        }
        return item.getPrice() * REGULAR_DISCOUNT_FACTOR;
    }

    //CODIGO REFACTORIZADO

    public class PremiumDiscount implements DiscountStrategy {
        @Override
        public Double apply(Item item) {
            return item.getPrice() * PREMIUM_DISCOUNT_FACTOR;
        }
    }

    public class RegularDiscount implements DiscountStrategy {
        @Override
        public Double apply(Item item) {
            return item.getPrice() * REGULAR_DISCOUNT_FACTOR;
        }
    }

    /*
    - G16: INTENCIONES OCULTAS O DIFICILES DE APRECIAR
    - El codigo deber ser lo mas expresivo posible
    - De nada vale un codigo que ocupe poco espacio si no lo entendemos
     */

    public int otCalc() {
        return isWkn * wkRte + (int) Math.round(0.5 * wkRte * Math.max(0, wkRte - 400));
    }

    /*
    - G17: RESPONSABILIDAD FUERA DE LUGAR
    - El codigo debe ser escrito en el lugar mas natural para un lector
    - Donde ponemos PI? En Math, en la clase Trigonometry o en la clase Circle ?
    - No escribir el codigo donde mas nos convenga en un momento, si no en donde se esperaria leer, en este caso en la
    - clase Math
     */

    /*
    - G18: METODOS ESTATICOS INAPROPIADOS
    - Los metodos estaticos no operan con ninguna instancia
    - Math.abs(double number) es un buen ejemplo
     */

    public class HourlyPayCalculator {
        public static Double calculatePay(Employee employee, Double overtimeRate) {

        }
    }

    // Queremos que se una funcion poliformica? En ese caso deberia de ser una funcion de Employee

    /*
    - G19: NO USAR VARIABLES EXPLICATORIAS
    - Las variables intermedias pueden dejar mas clara una operacion
    - Ejemplo: calculo del area de un triangulo rectangulo dada la hipotenusa y un cateto
    - Podemos ver com una variable intermedia en la segunda funcion hace que sea mas clara
     */

    public Double calcularArea(Double hipotenusa, Double cateto) {
        return Math.sqrt(hipotenusa*hipotenusa - cateto*cateto) * cateto / 2;
    }

    public Double calcularArea(Double hipotenusa, Double cateto) {
        Double cateto_2 = Math.sqrt(hipotenusa*hipotenusa - cateto*cateto);

        return cateto * cateto_2 / 2;
    }

    /*
    - G20: FUNCIONES QUE NI DICEN LO QUE HACEN
    - Los nombres de las funciones deben ser explicativos
    - Declaramos una fecha nueva a partir de una fecha antigua añadiendole 5 pero no sabemos que le añade
    - ¿Dias, horas, minutos, segundos?
     */

    Date newDate = oldDate.add(5);

    /*
    - G21: NO CONOCER EL ALGORITMO
    - Debemos entender perfectamente los algoritmos complicados
    - Si no los entendemos, nuestro codigo no sera todo lo limipio que podria ser
     */

    /*
    - G22: TENER DEPENDECIAS LOGICAS EN LUGAR DE FISICAS
    - Si una clase depende de otra, debe de depender de forma fisica
    - La informacion de MAXIMUM_NUMBER_OF_ITEMS NO LA PUEDE POSEER SE LA TIENE QUE SOLICITAR AL CARRITO
     */

    public class ShoppingController {
        private Integer MAXIMUM_NUMBER_OF_ITEMS = 10;

        public void confirmPurchase (ShoppingCart cart) {
            if (cart.getItems().size() <= MAXIMUM_NUMBER_OF_ITEMS) {
                pursache(cart.getItems());
            }
        }

        //AQUI LLAMAMOS AL METODO getMaximumNumberOfItems() Y ASI CREAMOS UNA DEPENDENCIA FISICA

        public void confirmPurchase (ShoppingCart cart) {
            if (cart.getItems().size() <= cart.getMaximumNumberOfItems()) {
                purchase(cart.getItems());
            }
        }
    }

    /*
    - G23: NO USAR POLIFORMISMO EN LUGAR DE IF/ELSE
    - Se debe preferir poliformismo en lugar de if/else o switch/case
    - Usar los switches o if/else en partes del programa donde sea mas probable añadir funcionalidad que añadir tipos
     */

    public void speak(Animal animal) {
        if (animal.getType() == CAT) {
            System.out.println("Miauu!");
        } else if (animal.getType() == DOG) {
            System.out.println("Guau!");
        } else if (animal.getType() == COW) {
            System.out.println("MUUUU!");
        }
    }

    // Poliformismo:
    public class Cat extends Animal{
            public void speak() {
                System.out.println("Miauu!");
            }
        }

    public class Dog extends Animal{
        public void speak() {
            System.out.println("Guau!");
        }
    }

    public class Cow extends Animal{
        public void speak() {
            System.out.println("MUUUU!");
        }
    }

    /*
    - G24: NO SEGUIR CONVENCIONES
    - Seguir las normas sobre nombres de clases, variables, tamaño de linea, donde poner las llaves, etc
    - Todo el equipo de desarrollo debe seguir las mismas normas
     */

    /*
    - G25: USAR NUMEROS MAGICOS EN LUGAR DE CONSTANTES
    - Usar variables para las constantes que se usen en el codigo
     */

    public Double getAnnualSalary() {
        return 200.0 * 6.0 * 12.0;
    }

    public Double getAAnnualSalary() {
        return WORKING_DAYS * WORKING_HOURS_PER_DAY * SALARY_PER_HOUR;
    }

    /*
    - G26: NO SER PRECISOS
    - Debes de ser preciso en las decisiones que tomes sobre tu codigo
    - No ser vago con tus decisiones:
     - Si vas a tratar con dinero, usa enteros y trata bien el redondeo
     - Si tratas con concurrencia, asegurate de que no hay carreras criticas
     - Si hay metodos que pueden lanzar excepciones que romperan tu programa, tratalas
     */

    /*
    - G27: DARLE MAS PESO A CONVENCIONES QUE A LA ESTRUCTURA
    - Las convenciones son importantes, pero el diseño de tu software es mas importante
    - Por ejemplo, no uses directamente la estructura controller-service-repository de Spring si no es la
    - apropiada para tu codigo
     */

    /*
    - G28: NO ENCAPSULAR CONDICIONALES
    - Las condiciones encapsuladas en una funcion son mucho mas faciles de leer
    - El segundo if queda mucho mas claro si encapsulamos las condiciones en una funcion
     */


    if(user.getRole() != Role.ADMIN && user.isInactive());
    if(shouldBeDeleted(user));

    /*
    - G29: USAR CONDICIONALES NEGATIVOS
    - Si es posible, usar condicionales positivos
     */

    if(!shouldNotBeDeleted(user));
    if(shouldBeDeleted(user));

    /*
    - G30: LAS FUNCIONES HACEN MAS DE UNA COSA
    - Las funciones deben hacer una unica cosa
    - Las funciones que hacen una cosa son mucho mas legibles
    - Si una funcion hace mas de una cosa, se debe refactorizar en dos o mas funciones
     */

    /*
    - G31: ACOPLAMIENTOS TEMPORALES ESCONDIDOS
    - La funcion readFile no puede ser llamada antes de definir el handle.
     */

    public class FileReader{
        private ReaderHandle handle;
        private FileBuffer fileBuffer;

        public void read(String filePath) {
            handle = getHandle(filePath);
            readFile();
            closeFile();
        }
    }

    //AHORA EL METODO readFile RECIBE EL HANDLE

    public class FileReader {
        private ReaderHandle handle;
        private FileBuffer fileBuffer;

        public void read(String filePath) {
            handle = getHandle(filePath);
            readFile(handle);
            closeFile(handle);
        }
    }

    /*
    - G32: SER ARBITRARIO
    - No seas arbitrario
    - Si la estructura de tu codigo es arbitraria, otros haran lo mismo sobre el
    - Si tus decisiones sobre todo el sistema son consistentes, otros compañeros la seguiran, manteniendo el codigo
    - limpio
     */

    /*
    - G33: NO ENCAPSULAR LAS CONDICIONES LIMITE
     */

    if(level + 1 == game.getMaxiumLevel()) {
        loadFinalBoss();
    }

    Integer nextLevel = level +1;
    if(nextLevel == game.getMaxiumLevel()) {
        loadFinalBoss();
    }

    /*
    - G34: FUNCIONES CON MAS DE UN NIVEL DE ABSTRACCION
    - Las funciones deben tratar con un unico nivel de abstracion
     */

    //Ejemplo claro de dos niveles de abstraccion distintos

    public class Person {
        public void drive (Car car) {
            car.openDoor();
            car.setDriver(this);
            car.getBattery().connect();
            car.getEngine().start();
        }
    }

    /*
    - Este seria el ejemplo correcto. El coche por su parte tiene las funciones de conectar la bateria y encender el
    - motor. Las clase persona tiene las funcion conducir que abre la puerta del coche, se selecciona como conductor y
    - enciende el coche
     */


    public class Car {
        Battery battery;
        Engine engine;

        public void start() {
            battery.connect();
            engine.start();
        }
    }

    public class Person {

        public void drive(Car car){
            car.openDoor();
            car.setDrive(this);
            car.start();
        }
    }

    /*
    - G35: CONFIGURACIONES NO MODIFICABLES A ALTO NIVEL
    - El software deber ser configurable a alto nivel
    - Evitar que los parametros de configuracion esten mezclados con la logica del negocio, a bajo nivel
     */

    public static void main(String[] args) throws Exception {
        Arguments arguments = parseCommandLineArguments(args);
    }

    public class Arguments {
        public static final int DEFAULT_PORT = 80;
        public static final String DEFAULT_PATH = "/usr/exampleprogram";
        public static final String DEFAULT_DATA_PATH = "~/programdata";
    }

    /*
    - G36: NAVEGACION TRANSITIVA
    -Un modulo debe saber lo menos posible sobre los demas
    - Si A usa B y B usa C, evitar a.getB().getC().exampleMethod();
    - Esta es la Ley de Demeter. "Escribir codigo timido"
    - Si queremos intercalar un D entre B y C, tendrias que buscar todos los a.getB().getC() para cambiarlos a a.getB().
    - getD().getC()
    - Asi se forman las arquitecturas rigidas
     */

}


