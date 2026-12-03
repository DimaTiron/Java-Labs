package task41;
public class StackNode {
    int value;
    int min;
    StackNode next;

    public StackNode(int value, int min, StackNode next) {
        this.value = value;
        this.min = min;
        this.next = next;
    }
}
