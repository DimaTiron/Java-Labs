package task42;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PriorityQueueImpl implements PriorityQueue<Integer> {
    private final List<HeapNode> heap = new ArrayList<>();
    private int[] posByOp = new int[100_005];
    private long operationCounter = 0;
    private HeapNode lastExtracted = null;

    public PriorityQueueImpl() {
        Arrays.fill(posByOp, -1);
    }

    @Override
    public void enqueue(Integer value) {
        operationCounter++;
        ensureCapacity((int) operationCounter);

        HeapNode node = new HeapNode(value, operationCounter);
        int index = heap.size();
        heap.add(node);
        posByOp[(int) operationCounter] = index;

        siftUp(index);
    }

    @Override
    public Integer dequeueMax() {
        if (heap.isEmpty()) {
            lastExtracted = null;
            return null;
        }

        HeapNode maxNode = heap.get(0);
        lastExtracted = maxNode;
        posByOp[(int) maxNode.operationId] = -1;

        int lastIndex = heap.size() - 1;
        if (lastIndex > 0) {
            HeapNode lastNode = heap.remove(lastIndex);
            heap.set(0, lastNode);
            posByOp[(int) lastNode.operationId] = 0;
            siftDown(0);
        } else {
            heap.remove(0);
        }

        return maxNode.value;
    }

    @Override
    public void increment(long operation, Integer addition) {
        if (operation <= 0 || operation >= posByOp.length) {
            return;
        }
        int index = posByOp[(int) operation];
        if (index == -1) {
            return;
        }

        heap.get(index).value += addition;
        if (addition > 0) {
            siftUp(index);
        } else if (addition < 0) {
            siftDown(index);
        }
    }

    public HeapNode getLastExtracted() {
        return lastExtracted;
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap.get(index).value > heap.get(parent).value) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        int size = heap.size();
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int largest = index;

            if (left < size && heap.get(left).value > heap.get(largest).value) {
                largest = left;
            }
            if (right < size && heap.get(right).value > heap.get(largest).value) {
                largest = right;
            }

            if (largest != index) {
                swap(index, largest);
                index = largest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        HeapNode first = heap.get(i);
        HeapNode second = heap.get(j);

        heap.set(i, second);
        heap.set(j, first);

        posByOp[(int) second.operationId] = i;
        posByOp[(int) first.operationId] = j;
    }

    private void ensureCapacity(int opIndex) {
        if (opIndex >= posByOp.length) {
            posByOp = Arrays.copyOf(posByOp, posByOp.length * 2);
            Arrays.fill(posByOp, opIndex, posByOp.length, -1);
        }
    }
}
