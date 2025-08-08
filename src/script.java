import java.util.LinkedList;
import java.util.Queue;

public class script {
    Queue<Integer> DPqueue = new LinkedList<>();
    Queue<Integer> Aqueue = new LinkedList<>();
    Queue<Integer> Fqueue = new LinkedList<>();

    public void DPadd(int customer) {
        DPqueue.add(customer);
    }

    public void Aadd(int customer) {
        Aqueue.add(customer);
    }

    public void Fadd(int customer) {
        Fqueue.add(customer);
    }

    public int DPremove() {
        return DPqueue.poll();
    }

    public int Aremove() {
        return Aqueue.poll();
    }

    public int Fremove() {
        return Fqueue.poll();
    }

    public boolean isDPEmpty() {
        return DPqueue.isEmpty();
    }

    public boolean isAEmpty() {
        return Aqueue.isEmpty();
    }

    public boolean isFEmpty() {
        return Fqueue.isEmpty();
    }

    public int peekDP() {
        return DPqueue.peek() != null ? DPqueue.peek() : -1;
    }

    public int peekA() {
        return Aqueue.peek() != null ? Aqueue.peek() : -1;
    }

    public int peekF() {
        return Fqueue.peek() != null ? Fqueue.peek() : -1;
    }
}
