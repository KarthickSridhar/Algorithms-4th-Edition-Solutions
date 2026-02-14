package main.chapter1.Bags_Queues_and_Stacks;

public class FixedCapacityStackOfStrings
{
    private int N;
    private String[] a;

    public FixedCapacityStackOfStrings(int capacity)
    {
        a = new String[capacity];
    }

    public boolean isEmpty()
    {
        return N == 0;
    }

    public boolean isFull()
    {
        return a.length == N;
    }

    public void push(String item)
    {
        if (isFull()) {
            throw new IllegalStateException("Stack overflow: capacity = " + a.length);
        }
        a[N++] = item;
    }

    public String pop()
    {
        if (isEmpty()) {
            throw new IllegalStateException("Stack underflow: stack is empty");
        }

        String itemToBeReturned = a[--N];
        a[N] = null;
        return itemToBeReturned;
    }

    public String peek()
    {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        return a[N - 1];
    }


    /**
     * printStack - util method which can be used to visualize the stack's current state in the cli.
     */
    static void printStack(FixedCapacityStackOfStrings stack, String label) {
        System.out.println("\n--- " + label + " ---");
        System.out.println("Size (N): " + stack.N);
        System.out.print("Stack [bottom -> top]: ");

        for (int i = 0; i < stack.a.length; i++) {
            if (stack.a[i] == null) {
                System.out.print("[ ] ");
            } else {
                System.out.print("[" + stack.a[i] + "] ");
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("\nTop element: " + stack.peek());
        } else {
            System.out.println("\nTop element: <empty>");
        }
    }

}