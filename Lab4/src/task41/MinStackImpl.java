package task41;
public class MinStackImpl implements MinStack<Integer> {
    private StackNode head;

    @Override
    public void push(Integer value) {
        if (head == null) {
            head = new StackNode(value, value, null);
        } else {
            int currentMin = Math.min(value, head.min);
            head = new StackNode(value, currentMin, head);
        }
    }

    @Override
    public Integer pop() {
        if (head == null) {
            return null;
        }
        int val = head.value;
        head = head.next;
        return val;
    }

    @Override
    public Integer top() {
        return head != null ? head.value : null;
    }

    @Override
    public Integer min() {
        return head != null ? head.min : null;
    }
}
