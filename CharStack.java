
import java.util.Arrays;
import java.util.EmptyStackException;

    public class CharStack {
        private int currentSize;
        private char[] elements;

        // Parametrized constructor
        public CharStack(int capacity) {
            currentSize = 0;
            elements = new char[capacity];
        }

        // size method
        public int size() {
            return currentSize;
        }

        // push method
        public void push(char element) {
            if (size() == elements.length)
                expand();
            elements[currentSize] = element;
            currentSize++;
        }

        // pop method
        public char pop() {
            if (isEmpty())
                throw new EmptyStackException();
            char item = elements[--currentSize];
            elements[currentSize] = '\0';
            return item;
        }

        // peek method
        public char peek() {
            if (isEmpty())
                throw new EmptyStackException();
            return elements[currentSize - 1];
        }

        // isEmpty method
        public boolean isEmpty() {
            return currentSize == 0;
        }

        // expand method
        private void expand() {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }

        // display method
        public void display() {
            if (isEmpty())
                throw new EmptyStackException();
            System.out.print("Stack elements: ");
            for (int i = 0; i < currentSize; i++)
                System.out.print(elements[i] + " ");
            System.out.println(); // <-- line break
        }

        // main method
        public static void main(String[] args) {
            CharStack stack = new CharStack(6);

            stack.push('A');
            stack.push('B');
            stack.push('C');
            stack.push('d');
            stack.push('e');
            stack.push('f');


            stack.display();

            System.out.println("Top: " + stack.peek());
            System.out.println("Pop: " + stack.pop());
            stack.display();
        }
    }

