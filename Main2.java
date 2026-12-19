package functional_Inteface_andLambda;

public class Main2 {
    static void main(String[] args) {
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello from anonymous class!");
            }
        };
        r.run();
    }
}
