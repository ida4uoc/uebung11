package h1;

public class H1_Main {
    public static void main(String[] args){
        Node e = new Node(null);
        Node d = new Node(e);
        Node c = new Node(d);
        Node b = new Node(c);
        Node a = new Node(b);

        System.out.println(distance(a,a));
        System.out.println(distance(b,d));







    }

    public static int distance(Node x, Node y){
        if(x.equals(y)){
            return 0;
        } else{
            return ( 1 + distance(x.getNext(),y));
        }
    }
}
