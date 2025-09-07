package TUGAS_1.LinkedList;

import TUGAS_1.Node.*;

public class DoublyLinkedList extends LinkedList<NodeDoubly> {

    public DoublyLinkedList(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void addFirst(Object data){
        NodeDoubly newNode = new NodeDoubly(data);
        if(isEmpty()){
            head = tail =  newNode;
            size++;
            return;
        } else{
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
            size++;
        }
    }

    public void addLast(Object data){
        NodeDoubly newNode = new NodeDoubly(data);
        if(isEmpty()){
            head  = tail = newNode;
            size++;
            return;
        } else{
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
            size++;
        }
    }

    //need debugging
    public void addBefore(Object key, Object data){
        if (isEmpty()){
            addFirst(data);
            return;
        }
        NodeDoubly current = head;
        int found = 0;
        while (current != null){
            if (current.getData().equals(key)){
                NodeDoubly newNode = new NodeDoubly(data);
                newNode.setNext(current);
                if (current.getPrev() == null){
                    head = newNode;
                    current.setPrev(newNode);
                    
                } else {
                    current.getPrev().setNext(newNode);
                    newNode.setPrev(current.getPrev());
                    current.setPrev(newNode);

                }
                size++;
                found++;
                current = (NodeDoubly) current.getNext();
            } else {
                current = (NodeDoubly) current.getNext();
            }
        }
        if (found==0) {
            System.out.println("Key not found");
        }
    }

    //need debugging
    public void addAfter(Object key, Object data){
        if (isEmpty()) {
            addLast(data);
            return;
        }
        NodeDoubly current = head;
        int found = 0;
        while (current != null) {
            if (current.getData().equals(head)) {
                addFirst(data);
                found++;
                continue;
            }
            if (current.getData().equals(key)) {
                NodeDoubly newNode = new NodeDoubly(data);
                newNode.setNext(current.getNext());
                newNode.setPrev(current);
                if (current.getNext() != null) {
                    ((NodeDoubly) current.getNext()).setPrev(newNode);
                } else {
                    tail = newNode;
                }
                current.setNext(newNode);
                size++;
                found++;
                current = (NodeDoubly) newNode.getNext();
                // break;
            } else {
                current = (NodeDoubly) current.getNext();
            }
        }
        if (found==0) {
            System.out.println("Key not found");
        }
    }

    public void removeFirst(){
        if (isEmpty()){
            System.out.println("Linked List is empty");
            return;
        } else if (size == 1){
            head = tail = null;
            size--;
            return;
        } else{
            head = (NodeDoubly) head.getNext();
            head.setPrev(null);
            size--;
        }
    }

    public void removeLast(){
        if (isEmpty()){
            System.out.println("Linked List is empty");
            return;
        } else if (size == 1){
            head = tail = null;
            size--;
            return;
        } else{
            tail = tail.getPrev();
            tail.setNext(null);
            size--;
        }
    }

    public void remove(Object key){
        if (isEmpty()){
            System.out.println("Linked List is empty");
            return;
        } else {
            NodeDoubly current = head;
            int found = 0;
            while (current != null){
                if (current.getData().equals(key)){
                    if (current.equals(head)){
                        removeFirst();
                        // continue;
                    } else if (current.equals(tail)){
                        removeLast();
                        // continue;
                    } else {
                        current.getPrev().setNext(current.getNext());
                        ((NodeDoubly) current.getNext()).setPrev(current.getPrev());
                        size--;
                    }
                    current = (NodeDoubly) current.getNext();
                    found++;
                } else {
                    current = (NodeDoubly) current.getNext();
                }
            }
            if (found == 0){
                System.out.println("Key not found");
            }
        }
    }

    public void print(){
        if (isEmpty()){
            System.out.println("Linked List is empty");
            return;
        } else {
            NodeDoubly current = head;
            System.out.print("FORWARD: ");
            while (current != null){
                System.out.print(current.getData() + " -> ");
                current = (NodeDoubly) current.getNext();
            }
            System.out.println();
            current = tail;
            System.out.print("BACKWARD: ");
            while (current != null){
                System.out.print(current.getData() + " -> ");
                current = (NodeDoubly) current.getPrev();
            }
            System.out.println();
            System.out.println();
        }
    }

    public boolean contains(Object key){
        if (isEmpty()){
            return false;
        } else {
            NodeDoubly current = head;
            while (current != null){
                if (current.getData().equals(key)){
                    return true;
                }
                current = (NodeDoubly) current.getNext();
            }
            return false;
        }
    }

    public SinglyLinkedList indexOf(Object key){
        SinglyLinkedList listIndex = new SinglyLinkedList();
        if (isEmpty()){
            listIndex.addLast(-1);
            return listIndex;
        }
        Node current = head;
        int index = 0;
        boolean found = false;
        while (current != null){
            if(current.getData().equals(key)){
                listIndex.addLast(index);
                found = true;
            }
            current = current.getNext();
            index++;
        }
        if (!found) {
            listIndex.addLast(-1);
        }
        return listIndex;
    }

    public void removeAt(int index) {
        checkIndex(index);
        if (index == 0) {
            removeFirst();
            return;
        } else if (index == size - 1) {
            removeLast();
            return;
        } else{
            NodeDoubly current = head;
            for (int i = 0; i < index; i++) {
                current = (NodeDoubly) current.getNext();
            }
            current.getPrev().setNext(current.getNext());
            ((NodeDoubly) current.getNext()).setPrev(current.getPrev());
            size--;
        }
    }

    public void insertAt(int index, Object data) {
        checkIndex(index);
        if (index == 0) {
            addFirst(data);
            return;
        } else if (index == size) {
            addLast(data);
            return;
        } else {
            NodeDoubly newNode = new NodeDoubly(data);
            NodeDoubly current = head;
            for (int i = 0; i < index - 1; i++) {
                current = (NodeDoubly) current.getNext();
            }
            newNode.setNext(current.getNext());
            ((NodeDoubly) current.getNext()).setPrev(newNode);
            current.setNext(newNode);
            newNode.setPrev(current);
            size++;
        }
    }

    public void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    public Object get(int index) {
        checkIndex(index);
        NodeDoubly current = head;
        for (int i = 0; i < index; i++) {
            current = (NodeDoubly) current.getNext();
        }
        return current.getData();
    }

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.addFirst(10);
        dll.print();
        dll.addLast(20);
        dll.print();
        dll.addLast(30);
        dll.print();
        dll.addFirst(5);
        dll.print();

        dll.addAfter(20, 25);
        dll.print();
        dll.addFirst(25);
        dll.print();
        dll.addLast(25);
        dll.print();
        dll.addAfter(25, "A24");
        dll.print();
        dll.addBefore(25,"K3");
        dll.print();
        
        
        
        dll.removeFirst();
        dll.print();
        dll.removeLast();
        dll.print();
        dll.remove("A24");
        dll.print();

        dll.insertAt(2, "B1");
        dll.print();
        dll.removeAt(3);
        dll.print();
        
        System.out.println();
        try{
            System.out.println("Get index 3: " + dll.get(3));
        } catch (IndexOutOfBoundsException e){
            System.out.println();
            System.err.println("INDEX TERLALU BESAR");
            System.out.println(e.getMessage());
            System.out.println();
        }

        System.out.print("Index of K3: ");
        dll.printIndexOf("K3");

        System.out.println("Contains 5: " + dll.contains(5));
        System.out.println("Head : " + dll.head.getData());
        System.out.println("Tail : " + dll.tail.getData());
        System.out.println("Size : " + dll.size);
    }
}
