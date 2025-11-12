import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Comparator;
/**
    LinkedList Generic Class
 */
public class LinkedList<E> implements List<E>, Cloneable{
    // Data members
    private Node head, tail;
    private int size;
    /**
     * Inner class Node
     * ****** Modify this class to hold two references to Node: next and previous
     */
    private class Node {
        E value;
        Node next;
        Node previous;
        Node(E initialValue) {
            value = initialValue;
            next = null;
            previous = null;
        }
    }
    /**
     * Default Constructor
     * creates an empty linkedlist
    */
    public LinkedList() {
        head = tail = null;
        size = 0;
    }

    /**
     * Method to add an new element to this list
     * @param item the value to add
     * @return true if this list changed as a result of the call
     * O(1)
     */
    public boolean add(E item) {
        addLast(item);
        return true;
    }

    /**
     * Method to add an element at a given index
     * @param index the position at which element will be inserted
     * @param item the value of the element to be added
     * @throws IndexOutOfBoundsException if index is negative or greater than this list's size
     * O(n)
     * ************* Modify this method to work correctly for a doubly-linked list ***************
     */
    public void add(int index, E item){
        if(index < 0 || index > size){
            throw new ArrayIndexOutOfBoundsException();
        }
        if(index == 0){
            addFirst(item);
        }
        else if (index == size){
            addLast(item);
        }
        else{
            Node current = head;
            for(int i=0; i<index; i++){
                current = current.next;
            }
            Node newNode = new Node(item);
            Node prev = current.previous;
            prev.next = newNode;
            newNode.previous = prev;
            newNode.next = current;
            current.previous = newNode;
            size++;
        }
    }

    /**
     * Method to add a collection to this list
     * @param c the collection to be added
     * @return true if this list changed as a result of the call
     * O(m), where m is the size of the collection being added
     */
    public boolean addAll(Collection<? extends E> c){
        if(c.isEmpty()){
            return false;
        }
        Iterator<? extends E> it = c.iterator();
        boolean changed = false;
        while(it.hasNext()){
            addLast(it.next());
            changed = true;
        }
        return changed;
    }

    /**
     * Method to add an element as the first element of this list
     * @param e element to be added
     * O(1)
     * ************* Modify this method to work correctly for a doubly-linked list ***************
     */
    public void addFirst(E value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = tail = newNode;
        }
        else {
            newNode.next = head;
            head.previous = newNode;
            head = newNode;
        }
        size++;
    }

    /**
     * Method to add an element as the last element of this list
     * @param e to be added
     * O(1)
     * ************* Modify this method to work correctly for a doubly-linked list ***************
     */
    public void addLast(E item) {
        Node newNode = new Node(item);
        if (head == null) {
            head = tail = newNode;
        }
        else{
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        }
        size++;
    }

    /**
     * clears the list
     * resets the size to 0 and head and tail to null
     * O(1)
    */
    public void clear() {
        head = tail = null;
        size = 0;
    }    

    /**
     * clone this list
     * @return a deep copy of this list
     * O(n)
     */
    public Object clone(){
        LinkedList<E> copy = new LinkedList<E>();
        Iterator<E> iter = iterator();
        while(iter.hasNext()){
            E element = iter.next();
            copy.addLast(element);
        }
        return copy;
    }

    /**
     * Method to search for an object in this list
     * @param o the object being searched in this list
     * @return true if this list contains the given object
     * O(n)
     */
    public boolean contains(Object o){
        Iterator<E> iter = iterator();
        while(iter.hasNext()){
            E element = iter.next();
            if(element.equals(o)){
                return true;
            }
        }
        return false;
    }

    /**
     * Method to search for a given collection in this list
     * @param c collection whose presence in this list is to be tested
     * @return true if this list contains all of the elements in the given collection
     * O(n*m), where n is the size of this list and m is the size of the collection being searched
     */
    public boolean containsAll(Collection<?> c){
        Iterator<?> it = c.iterator();
        while(it.hasNext()){
            Object element = it.next();
            if(!contains(element)){
                return false;
            }
        }
      return true;
    }

    /**
     * Method to compare two lists
     * @param o the object to be compared to this list
     * @return true if this list is equal to the given object, false otherwise
     * O(n)
     */
    public boolean equals(Object o){
        if(!(o instanceof LinkedList))
            return false;
        List<?> otherList = (List<?>) o;
        if(size != otherList.size())
            return false;
        Iterator<E> iter1 = iterator();
        Iterator<?> iter2 = otherList.iterator();
        while(iter1.hasNext() && iter2.hasNext()){
            E element1 = iter1.next();
            Object element2 = iter2.next();
            if(!element1.equals(element2))
                return false;
        }
        return true;
    }

    /**
     * return the element at the specified position
     * @param index the position of the element to get
     * @return the value of the element at the given position
     * @throws IndexOutOfBoundsException if index is out of bounds (index < 0 || index >= size())
     * O(n)
     */
    public E get(int index){
        if(index < 0 || index >= size) throw new ArrayIndexOutOfBoundsException();
        Node current = head;
        for(int i=0; i<index; i++){
            current = current.next;
        }
        return current.value;
    }

    /**
     * Method to get the first element of this list
     * @return the value of the first element in this list
     * @throws NoSuchElementException if this list is empty
     * O(1)
     */
    public E getFirst() {
        if (head == null)
            throw new NoSuchElementException();
        return head.value;
    }

    /**
     * Method to get the last element of this list
     * @return the value of the last element in this list
     * @throws NoSuchElementException if this list is empty
     * O(1)
     */
    public E getLast() {
        if (head == null)
            throw new NoSuchElementException();
        return tail.value;
    }

    /**
     * Method to get the index of the first occurrence of the given object
     * @param o element to search for
     * @return the index of the first occurrence of o, -1 if o was not found
     * @throws ClassCastException if the type of the given object is not compatible with this list's type
     * @throws NullPointerException if the given object is null
     * O(n)
     */
    public int indexOf(Object o){
        for(int i=0; i<size; i++){
            E element = get(i);
            if(element.equals(o)){
                return i;
            }
        }
        return -1;
    }

    /**
     * check if the list is empty
     * @return true if the list is empty, false otherwise
     * O(1)
    */
    public boolean isEmpty() {
        return (size == 0);
    }

    /**
     * Method to get an iterator for this list
     * @return an iterator over the elements starting at the beginning of this list
     * O(1) 
     */
    public Iterator<E> iterator() {
        return new LinkedListIterator();
    }

    /**
     * Method to get the index of the last occurrence of the given object
     * @param o element to search for
     * @return the index of the last occurrence of o, -1 if o was not found
     * @throws ClassCastException if the type of the given object is not compatible with this list's type
     * @throws NullPointerException if the given object is null
     * O(n)
     */
    public int lastIndexOf(Object o){
        for(int i=size-1; i>=0; i--){
            E element = get(i);
            if(element.equals(o)){
                return i;
            }
        }
        return -1;
    }

    /**
     * Method to get a list iterator over the elements of this list
     * @return a ListIterator object starting at the first element of this list
     * O(1)
     */
    public ListIterator<E> listIterator() {
        return new LinkedListListIterator();
    }

    /**
     * Method to get a list iterator over the elements of this list
     * @param index the position at which the list iterator should start
     * @return a ListIterator object starting at the element at the given index
     *         the given index indicates the first element that would be returned by an initial call to next()
     *         an initial call to previous() would return the element at the given index minus one
     * @throws IndexOutOfBoundsException if the index is out of bounds (index < 0 || index > size())
     * O(n)
     */
    public ListIterator<E> listIterator(int index) {
        return new LinkedListListIterator(index);
    }

    /**
     * Method to remove an element at a given index
     * @param index of the element to be removed
     * @return the value of the element that was removed
     * @throws IndexOutOfBoundsException is the index is out of bounds (index < 0 || index >= size)
     * O(n)
     */
    public E remove(int index){
        if(index < 0 || index >= size){
            throw new ArrayIndexOutOfBoundsException();
        }
        // traverse to node
        Node current = head;
        for(int i=0;i<index;i++){
            current = current.next;
        }
        E val = current.value;
        // unlink current
        if(current == head){
            removeFirst();
            return val;
        }
        if(current == tail){
            removeLast();
            return val;
        }
        Node prev = current.previous;
        Node next = current.next;
        prev.next = next;
        next.previous = prev;
        size--;
        return val;
    }

    /**
     * Method to remove a given object from this list
     * @param o the object to find and remove
     * @return true if o was found and removed
     * O(n)
     * ************* Modify this method to work correctly for a doubly-linked list ***************
     */
    public boolean remove(Object o){
        Node current = head;
        while(current != null && !current.value.equals(o)){
            current = current.next;
        }
        if(current == null){
            return false;
        }
        if(current == head){
            removeFirst();
            return true;
        }
        if(current == tail){
            removeLast();
            return true;
        }
        Node prev = current.previous;
        Node next = current.next;
        prev.next = next;
        next.previous = prev;
        size--;
        return true;
    }

    /**
     * Method to remove all this list's elements that are also contained in the given collection
     * @param c collection containing elements to be removed from this list
     * @return true if this list changed as a result of the call
     * O(n*m), where n is the size of this list and m is the size of the collection being removed
     */
    public boolean removeAll(Collection<?> c){
        boolean changed = false;
        int i = 0;
        while(i < size){
            E element = get(i);
            if(c.contains(element)){
                remove(element);
                changed = true;
            } else {
                i++;
            }
        }
        return changed;
    }

    /**
     * Method to remove the first element of this list
     * @return the value of the removed element
     * @throws NoSuchElementException if this list is empty
     * O(1)
     * ************* Modify this method to work correctly for a doubly-linked list ***************
     */
    public E removeFirst() {
        if (head == null)
            throw new NoSuchElementException();
        E val = head.value;
        head = head.next;
        if (head != null) {
            head.previous = null;
        } else {
            tail = null;
        }
        size--;
        return val;
    }
    /**
     * Method to remove the last element of this list
     * @return the value of the removed element
     * @throws NoSuchElementException if this list is empty
     * O(1)
     * ************* Modify this method to work correctly for a doubly-linked list ***************
     */
    public E removeLast() {
        if (head == null)
            throw new NoSuchElementException();
        if (size == 1)
            return removeFirst();
        E value = tail.value;
        tail = tail.previous;
        tail.next = null;
        size--;
        return value;
    }

    /**
     * Method to retain only the elements in this list that are contained in the given collection
     * @param c collection containing elements to be retained in this list
     * @return true if this list changed as a result of the call
     * O(n*m), where n is the size of this list and m is the size of the collection being retained
     */
    public boolean retainAll(Collection<?> c){
        boolean changed = false;
        int i = 0;
        while(i < size){
            E element = get(i);
            if(!c.contains(element)){
                remove(element);
                changed = true;
            } else {
                i++;
            }
        }
        return changed;
    }

    /**
     * Method to return a reversed copy of this list
     * @return a reversed-ordered copy of this list
     * O(n)
     */
    public List<E> reversed(){
        LinkedList<E> reversedList = new LinkedList<E>();
        Node current = tail;
        while(current != null){
            reversedList.addLast(current.value);
            current = current.previous;
        }
        return reversedList;
    }

    /**
     * Method to update the value of the element at a given index
     * @param index the position of the element to be modified
     * @param element the new value of the element to be modified
     * @return the old value of the modified element
     * @throws IndexOutOfBoundsException is the index is out of bounds (index < 0 || index >= size) 
     * @throws NullPointerException if the given element is null
     * O(n)
     */
    public E set(int index, E newVal){
        if(index < 0 || index >= size){
            throw new ArrayIndexOutOfBoundsException();
        }
        if(newVal == null){
            throw new NullPointerException();
        }
        Node current = head;
        for(int i=0; i<index; i++){
            current = current.next;
        }
        E oldVal = current.value;
        current.value = newVal;
        return oldVal;
    }

    /**
     * Get the size of this list
     * @return the number of elements in this list
     * O(1)
    */
    public int size() {
        return size;
    }

    /**
     * Method to sort this list
     * @param c the comparator used to sort the list
     *          if c is null, the method uses the natural ordering to sort the list
     * O(n^2)
     */
    public void sort(Comparator<? super E> c){
        // insertion sort using get/set (inefficient but simple)
        for (int i = 1; i < size; i++) {
            E key = get(i);
            int j = i - 1;
            if (c == null) {
                while (j >= 0 && ((Comparable)get(j)).compareTo(key) > 0) {
                    set(j + 1, get(j));
                    j--;
                }
            } else {
                while (j >= 0 && c.compare(get(j), key) > 0) {
                    set(j + 1, get(j));
                    j--;
                }
            }
            set(j + 1, key);
        }
    }

    /**
     * Method to extract a sublist form this list
     * @param from the index at which the sublist should start (inclusive)
     * @param to the index at which the sublit should stop (exclusive)
     * @return a copy of the specified range within this list
     *         an empty list if from is equal to to
     * @throws IndexOutOfBoundsException if the indices from and to are illegal
     *         (from < 0 || to > size || from > to)
     * O(n)
     */
    public List<E> subList(int from, int to){
      LinkedList<E> sublist = new LinkedList<E>();
      if(from < 0 || to > size || from > to){
          if(from > to)
              throw new ArrayIndexOutOfBoundsException("Index out of bounds in subList");
          throw new ArrayIndexOutOfBoundsException();
      }
      for(int i=from; i<to; i++){
          E element = get(i);
          sublist.addLast(element);
      }
      return sublist;
    }


    /**
     * Method to get the elements of this list in an array of objects
     * @return an array of type Object that contains the elements from this list
     * O(n)
     */
    public Object[] toArray(){
        Object[] array = new Object[size];
        Node current = head;
        int index = 0;
        while(current != null){
            array[index++] = current.value;
            current = current.next;
        }
        return array;
    }

    /**
     * toString method
     * @return a formatted string containing all the elements of the list
     * O(n)
     */
    public String toString() {
        if(size == 0)
            return "[]";
        String output = "[";
        Node node = head;
        while (node.next != null) {
            output += node.value + " ";
            node = node.next;
        }
        output += node.value + "]";
        return output;
    }


    /************************************************************
     * Inner class that implements the interface Iterator       *
     ************************************************************/
    private class LinkedListIterator implements Iterator<E> {
        private Node current = head;
        /**
         * hasNext method
         * @return true if current is not null
         * O(1)
         */
        public boolean hasNext() {
            return (current != null);
        }

        /**
         * next method
         * @return the value of the node referenced by current and 
            modifies current to hold the reference of the next node
         * @throws NoSuchElementException if current is null
         * O(1)
         */
        public E next() {
            if (current == null)
                throw new NoSuchElementException();
            E value = current.value;
            current = current.next;
            return value;
        }
    }

    /*************************************************************
     * Inner class that implements the interface ListIterator    *
     *************************************************************/
    private class LinkedListListIterator implements ListIterator<E> {
        private Node current; // node at position 'nextIndex'
        private int nextIndex;
        /**
         * Default constructor
         */
        public LinkedListListIterator(){
            this.current = head;
            this.nextIndex = 0;
        }
        /**
         * Constructor to initialize current to be the node at position index
         * @param index the position where the iterator starts
         */
        public LinkedListListIterator(int index){
            if(index < 0 || index > size) throw new IndexOutOfBoundsException();
            this.current = head;
            for(int i=0; i<index; i++){
                this.current = this.current.next;
            }
            this.nextIndex = index;
        }
        /**
         * checks if the iterator has a next element in the list
         * @return true if the end of the list is not reached
         * O(1)
         */
        public boolean hasNext() {
            return nextIndex < size;
        }
        /**
         * get the next element
         * @return the value of the next element pointed to by the iterator
         * O(1)
         */
        public E next() {
            if (!hasNext()) throw new NoSuchElementException();
            E val = current.value;
            current = current.next;
            nextIndex++;
            return  val;
        }
        /**
         * checks if the iterator has a previous element in the list
         * @return true if the beginning of the list is not reached
         * O(1)
         */
        public boolean hasPrevious() {
            return nextIndex > 0;
        }
        /**
         * get the previous element
         * @return the value of the element element pointed to by the iterator
         * O(1)
         */
        public E previous() {
            if (!hasPrevious()) throw new NoSuchElementException();
            if (current == null) { // iterator at end; previous is tail
                current = tail;
                nextIndex--;
                return current.value;
            } else {
                current = current.previous;
                nextIndex--;
                return current.value;
            }
        }
        public void add(E e){
            throw new UnsupportedOperationException();
        }
        public void remove(){
            throw new UnsupportedOperationException();
        }
        public int nextIndex(){
            throw new UnsupportedOperationException();
        }
        public int previousIndex(){
            throw new UnsupportedOperationException();
        }
        public void set(E e){
            throw new UnsupportedOperationException();
        }
    }

}