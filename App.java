public class App {
    public static void main(String[] args) {
        ArrayStack<Integer> myStack = new ArrayStack<>();
        myStack.push(2);
        myStack.push(3);
        myStack.push(4);
        myStack.push(5);
        myStack.println();
        myStack.pop();
        myStack.println();
        System.out.println("limpiando...");
        myStack.clear();
        myStack.println();
    }
}


