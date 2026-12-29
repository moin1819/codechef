
import java.util.*;

class Main {
    static class Node {
        int cost, start;

        Node(int cost, int start) {
            this.cost = cost;
            this.start = start;
        }
    }

    static Node better(Node a, Node b) {
        if (a.cost < b.cost) return a;
        if (b.cost < a.cost) return b;
        return a.start < b.start ? a : b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int c = sc.nextInt();

        Deque<Node> dq = new ArrayDeque<>();

        for (int i = 0; i <= c; i++) {
            dq.addLast(new Node(0, i));
        }

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();

            if (x == 1) {
                Node a = dq.removeLast();
                Node b = dq.removeLast();

                b = better(b, new Node(a.cost + 1, a.start));

                dq.addFirst(new Node(1000000000, -1));
                dq.addLast(b);

            } else {
                Node a = dq.removeFirst();
                Node b = dq.removeFirst();

                a = better(new Node(a.cost + 1, a.start), b);

                dq.addFirst(a);
                dq.addLast(new Node(1000000000, -1));
            }
        }

        Node ans = new Node(1000000000, -1);

        for (Node x : dq) {
            if (x.start != -1)
                ans = better(ans, x);
        }

        System.out.println(ans.start);

        sc.close();
    }
}
