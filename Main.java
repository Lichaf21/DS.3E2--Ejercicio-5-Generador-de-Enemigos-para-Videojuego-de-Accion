// 1. Interfaz del Producto
interface Enemigo {
    String getNombre();
    int getSalud();
    int getDanio();
    double getVelocidad();
    void iniciarComportamientoTactico();
    void mostrarAtributos();
}

// 2. Productos Concretos
class SoldadoRaso implements Enemigo {
    private String nombre;
    private int salud;
    private int danio;
    private double velocidad;

    public SoldadoRaso() {
        this.nombre = "Soldado Raso";
        this.salud = 100;
        this.danio = 15;
        this.velocidad = 1.2;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int getSalud() {
        return salud;
    }

    @Override
    public int getDanio() {
        return danio;
    }

    @Override
    public double getVelocidad() {
        return velocidad;
    }

    @Override
    public void iniciarComportamientoTactico() {
        System.out.println("[TACTICA] " + nombre + ": Avanzando a cubierto y realizando disparos en ráfaga.");
    }

    @Override
    public void mostrarAtributos() {
        System.out.println("=== " + nombre.toUpperCase() + " ===");
        System.out.println("Salud inicial: " + salud + " HP");
        System.out.println("Daño de ataque: " + danio + " PTS");
        System.out.println("Velocidad de movimiento: " + velocidad + " m/s");
    }
}

class DronCombate implements Enemigo {
    private String nombre;
    private int salud;
    private int danio;
    private double velocidad;

    public DronCombate() {
        this.nombre = "Dron de Combate";
        this.salud = 50;
        this.danio = 25;
        this.velocidad = 3.5;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int getSalud() {
        return salud;
    }

    @Override
    public int getDanio() {
        return danio;
    }

    @Override
    public double getVelocidad() {
        return velocidad;
    }

    @Override
    public void iniciarComportamientoTactico() {
        System.out.println("[TACTICA] " + nombre + ": Patrullaje aéreo activo y fijación de blanco mediante láser.");
    }

    @Override
    public void mostrarAtributos() {
        System.out.println("=== " + nombre.toUpperCase() + " ===");
        System.out.println("Salud inicial: " + salud + " HP");
        System.out.println("Daño de ataque: " + danio + " PTS");
        System.out.println("Velocidad de movimiento: " + velocidad + " m/s");
    }
}

// 3. Creador Abstracto (Factory Method)
abstract class CreadorEnemigo {
    // Método Fábrica Abstracto
    public abstract Enemigo crearEnemigo();

    // Lógica de negocio que construye el enemigo y activa su comportamiento
    public Enemigo aparecerEnemigo() {
        System.out.println("[SISTEMA DE JUEGO] Generando enemigo en el mapa...");
        Enemigo enemigo = crearEnemigo();
        enemigo.mostrarAtributos();
        enemigo.iniciarComportamientoTactico();
        System.out.println("[SISTEMA DE JUEGO] Enemigo desplegado en el nivel.\n");
        return enemigo;
    }
}

// 4. Creadores Concretos
class CreadorSoldadoRaso extends CreadorEnemigo {
    @Override
    public Enemigo crearEnemigo() {
        return new SoldadoRaso();
    }
}

class CreadorDronCombate extends CreadorEnemigo {
    @Override
    public Enemigo crearEnemigo() {
        return new DronCombate();
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println(" GENERADOR DE ENEMIGOS - VIDEOJUEGO DE ACCIÓN ");
        System.out.println("==================================================\n");

        CreadorEnemigo creadorSoldado = new CreadorSoldadoRaso();
        CreadorEnemigo creadorDron = new CreadorDronCombate();

        System.out.println("--- Dificultad: Normal (Generando Soldado) ---");
        creadorSoldado.aparecerEnemigo();

        System.out.println("--- Dificultad: Difícil (Generando Dron Aéreo) ---");
        creadorDron.aparecerEnemigo();
    }
}
