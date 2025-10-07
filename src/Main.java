// Задание 1
class Base {
    int a = 10;

    void method() {
        System.out.println("Method in Base");
    }

    Base() {
        System.out.println("Constructor Base");
    }
}

class Derived extends Base {
    int a = 20;

    void method() {
        System.out.println("Method in Derived");
    }

    Derived() {
        super(); // вызов конструктора суперкласса
        System.out.println("Constructor Derived");
    }

    void show() {
        System.out.println("Field a in Derived: " + a); // своё поле
        System.out.println("Field a in Base: " + super.a); // поле суперкласса
        super.method(); // метод суперкласса
    }
}

// Задание 3
class A {
    int a;
    int b;
    int c;
    int z;

    public A() {
        z = 1;
    }

    public A(int a) {
        this(); // вызов конструктора без параметров
        this.a = a;
    }

    public A(int a, int b) {
        this(a); // вызов конструктора с одним параметром
        this.b = b;
    }

    public A(int a, int b, int c) {
        this(a, b); // вызов конструктора с двумя параметрами
        this.c = c;
    }
}


public class Main {
    public static void main(String[] args) {
        // Задание 1
        Derived d = new Derived();
        d.show();
        
        // Задание 2
        /*
         * super.a найдёт поле a в A
         * super.method(); вызовет метод method() класса A
         * То есть super ищет вглубь наследования пока не найдёт нужное
         */
    }
}