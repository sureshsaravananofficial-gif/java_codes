import java.util.*;

public class Collections {

    public static void main(String[] args) {
        Stack<Integer> stk = new Stack<>();

        stk.push(20);
        stk.push(30);
        System.out.println(stk);
        System.out.println(stk.peek());
        System.out.println(stk.pop());
        System.out.println(stk);

        stk.add(40);
        System.out.println(stk);

        stk.remove(1);
        System.out.println(stk);

        LinkedList<Integer> lnk = new LinkedList<>();
        lnk.add(70);
        lnk.add(60);
        System.out.println(lnk);
        lnk.remove(1);
        System.out.println(lnk);


        HashSet<Integer> hash = new HashSet<>();
        hash.add(67);
        hash.add(89);
        hash.add(54);
        hash.add(54);
        System.out.println(hash);

        hash.remove(89);
        System.out.println(hash);

        HashMap<Integer, Character> hsh = new HashMap<>();
        hsh.put(1,'a');
        hsh.put(2,'b');
        System.out.println(hsh);

        hsh.remove(1);
        System.out.println(hsh);

        Queue<Integer> queue = new LinkedList<>();

        queue.add(23);
        queue.add(34);
        queue.add(56);
        System.out.println(queue);

        System.out.println(queue.peek());

        queue.remove(34);
        System.out.println(queue);

        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(34);
        arr.add(45);
        arr.add(56);

        Iterator<Integer> it = arr.iterator();
        try {
            while (it.hasNext()) {
                arr.remove(it.next());
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println(arr);


    }

}
