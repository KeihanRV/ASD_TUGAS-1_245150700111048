package TUGAS_1.LinkedList;

import TUGAS_1.Node.*;

public abstract class LinkedList<E> {
    E head;
    E tail;
    int size;

    public void makeEmpty(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    public boolean isEmpty(){
        return size == 0;
    }

    public int getSize(){
        return size;
    }

    public void printIndexOf(Object key){
        SinglyLinkedList listIndex = indexOf(key); 
        Node currentIndex = listIndex.head;
        do {
            System.out.printf("%d ", currentIndex.getData());
            currentIndex = currentIndex.getNext();
        }
        while (currentIndex != null);
        System.out.println();
    }

    public abstract void addFirst(Object data);
    public abstract void addLast(Object data);
    public abstract void addBefore(Object key, Object data);
    public abstract void addAfter(Object key, Object data);
    public abstract void removeFirst();
    public abstract void removeLast();
    public abstract void remove(Object key);
    public abstract void print();
    public abstract boolean contains(Object key);
    public abstract SinglyLinkedList indexOf(Object key);
    public abstract void removeAt(int index);
    public abstract void insertAt(int index, Object data);
    public abstract Object get(int index);
    public abstract void checkIndex(int index);
}
