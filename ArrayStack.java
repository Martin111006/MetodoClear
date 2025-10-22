import java.util.Arrays;

public class ArrayStack<T> implements MyStack<T> {

    private Object[] data;
    private int top;

    public ArrayStack() {
        this(10);
    }

    public ArrayStack(int initialCapacity) {
        this.data = new Object[initialCapacity];
    }

    @Override
    public void push(T value) {
        addCapacity();
        this.data[top++] = value;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            System.out.println("no hay elementos en el stack");
            return null;
        }
        T value = (T) data[--top];
        data[top] = null;
        return value;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            System.out.println("la pila esta vacia y no puedes tener ningún elemento");
            return null;
        }
        return (T) data[top - 1];
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }

    @Override
    public int size() {
        return top;
    }

    @Override
    public void clear() {
        int i = 0;
        while (i < top) {
            data[i] = null;
            i = i + 1;
        }
        top = 0;
        System.out.println("pila vaciada");
    }

    private void addCapacity() {
        if (top == data.length) {
            int newCap = data.length * 2;
            data = Arrays.copyOf(data, newCap);
        }
    }

    @Override
    public void println() {
        if (isEmpty()) {
            System.out.println("stack vacio");
            return;
        }

        System.out.print("stack: ");
        for (int i = 0; i < top; i++) {
            System.out.print(data[i]);
            if (i < top - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
