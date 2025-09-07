package TUGAS_1.Node;

public class NodeDoubly extends Node {
    NodeDoubly prev;

    public NodeDoubly(Object data) {
        super(data);
        this.next = null;
        this.prev = null;
    }

    public NodeDoubly(Object data, NodeDoubly next, NodeDoubly prev) {
        super(data, next);
        this.prev = prev;
    }

    public NodeDoubly(Object data, NodeDoubly next) {
        super(data, next);
        this.prev = null;
    }

    public void setPrev(NodeDoubly prev) {
        this.prev = prev;
    }

    public NodeDoubly getPrev() {
        return prev;
    }
    
}
