package TUGAS_1.LinkedList;

import TUGAS_1.Node.*;

public class SinglyLinkedList extends LinkedList<Node> {
    int size;

    public SinglyLinkedList(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }


    public void addFirst(Object data){
        Node newNode = new Node(data);
        if(isEmpty()){
            head = tail =  newNode;
            size++;
            return;
        } else{
            newNode.setNext(head);
            head = newNode;
            size++;
        }
    }

    public void addLast(Object data){
        Node newNode = new Node(data);
        if(isEmpty()){
            head = tail =  newNode;
            size++;
            return;
        } else{
            Node current = head;
            while(current.getNext() != null){
                current = current.getNext();
            }
            current.setNext(newNode);
            tail = newNode;
            size++;
        }
    }

    public void addBefore(Object key, Object data){
        if (isEmpty()){
            addFirst(data);
            return;
        }
        Node current = head;
        int found = 0;
        if (head.getData().equals(key)) {
            addFirst(data);
            found++;
        }
        while (current.getNext() != null) {
            if (current.getNext().getData().equals(key)) {
                Node newNode = new Node(data);
                newNode.setNext(current.getNext());
                current.setNext(newNode);
                size++;
                found++;
                current = newNode.getNext();
                // break;
            } else {
                current = current.getNext();
            }
        }

        if(found==0){
            System.out.println("Key not found");
        }
    }

    public void addAfter(Object key, Object data){
        if (isEmpty()){
            System.out.println("Linked List is empty");
            return;
        } 
        Node current = head;
        int found = 0;
        while (current.getNext() != null) {
            if (current.getData().equals(key)) {
                Node newNode = new Node(data);
                newNode.setNext(current.getNext());
                current.setNext(newNode);
                size++;
                found++;
                current = newNode.getNext();
                // break;
            } else {
                current = current.getNext();
            }
        }
        if (tail.getData().equals(key) && current.getData().equals(key)) {
               addLast(data);
               found++;
               // break;
           }   

        if(found==0){
            System.out.println("Key not found");
        }
    }

    public void removeFirst(){
        if(isEmpty()){
            System.out.println("Linked List is empty");
            return;
        } else {
            head = head.getNext();
            size--;
        }
    }

    public void removeLast(){
        if(head == tail){
            removeFirst();
            return;
        } else if(isEmpty()){
            System.out.println("Linked List is empty");
            return;
        } else {
            Node current = head;
            while(current.getNext().getNext() != null){
                current = current.getNext();
            }
            current.setNext(null);
            tail = current;
            size--;
        }
    }

    public void remove(Object key){
        if (isEmpty()){
            System.out.println("Linked List is empty");
            return;
        } else {
            Node current = head;
            int found = 0;
            while(current.getNext() != null){
                if(current.getData().equals(key) && head.getData().equals(key)){
                    removeFirst();
                    found++;
                    current = head;
                } else if (current.getNext().getData().equals(key)){
                    if (current.getNext() == tail){
                        removeLast();
                        found++;
                        break;
                    } else {
                        current.setNext(current.getNext().getNext());
                        size--;
                        found++;
                    }
                } else {
                    current = current.getNext();
                }
            }
            if (found == 0){
                System.out.println("Key not found");
            }
        }
    }

    public boolean isEmpty(){
        return size == 0;
    }
    public void print(){
        if(isEmpty()){
            System.out.println("Linked List is empty");
            return;
        }
        Node current = head;
        while(current != null){
            System.out.print(current.getData() + " -> ");
            current = current.getNext();
        }
        System.out.println();
    }

    public void checkIndex(int index){
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    public boolean contains(Object data){
        Node current = head;
        while(current != null){
            if(current.getData().equals(data)){
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    public Object get(int index){
        checkIndex(index);
        Node current = head;
        for(int i = 0; i < index; i++){
            current = current.getNext();
        }
        return current.getData();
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

    public void removeAt(int index){
        checkIndex(index);
        if(index == 0){
            removeFirst();
            return;
        } else if(index == size - 1){
            removeLast();
            return;
        } else {
            Node current = head;
            for(int i = 0; i < index - 1; i++){
                current = current.getNext();
            }
            current.setNext(current.getNext().getNext());
            size--;
        }
    }

    public void insertAt(int index, Object data){
        if(index == 0){
            addFirst(data);
            return;
        } else if(index == size){
            addLast(data);
            return;
        } else {
            checkIndex(index);
            Node newNode = new Node(data);
            Node current = head;
            for(int i = 0; i < index - 1; i++){
                current = current.getNext();
            }
            newNode.setNext(current.getNext());
            current.setNext(newNode);
            size++;
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList sll = new SinglyLinkedList();
        sll.addFirst(10);
        sll.addLast(20);
        sll.addLast(30);
        sll.print();
        sll.addBefore(20, 15);
        sll.print();
        sll.addFirst(15);
        sll.print();
        sll.addLast(15);
        sll.print();
        sll.addBefore(15, "A4");
        sll.print();
        sll.removeFirst();
        sll.print();
        sll.addAfter(15,"B15");
        sll.print();
        sll.remove(15);
        sll.print();
        sll.addBefore("B15","X");
        sll.print();
        sll.addAfter(20,"X");
        sll.print();
        sll.removeLast();
        sll.print();

        System.out.println();
        try{
            System.out.println("Get index 7: " + sll.get(7));
        }catch (IndexOutOfBoundsException e){
            System.out.println();
            System.err.println("INDEX TERLALU BESAR");
            System.out.println(e.getMessage());
            System.out.println();
        }

        System.out.print("Index of A4: ");
        sll.printIndexOf("A4");


        System.out.println("Contains X: " + sll.contains("X"));
        System.out.println("Head = " + sll.head.getData());
        System.out.println("Tail = " + sll.tail.getData());
        System.out.println("Size = " + sll.size);
    }
}
