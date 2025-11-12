import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Comparator;
import java.util.ListIterator;
/**
    Generic class to impelment an array based list
 */
public class ArrayList<E> implements List<E>, Cloneable{
   // data member: array for the list elements
   private E[] elements;
   // data member: size of the list
   private int size;
   /**
    * Default constructor creates the array with a default length of 10 and sets size to 0
    */
   public ArrayList() {
	   elements = (E[]) new Object[10];
	   size = 0;
   }
   /**
    * Constructor with one parameter creates the array with length equal to capacity and sets size to 0
    * @param capacity initial capacity of the array elements
    */
   public ArrayList(int capacity) {
     elements = (E[]) new Object[capacity];
     size = 0;
   }
   /**
     * Method to add an new element to this list
     * @param item the value to add
     * @return true if this list changed as a result of the call
     * O(1)
     */
    public boolean add(E item) {
		  add(size, item);
      return true;
    }
    /**
     * Method to add an element at a given index
     * @param index the position at which element will be inserted
     * @param item the value of the element to be added
     * @throws IndexOutOfBoundsException if index is negative or greater than this list's size
     * O(n)
     */
    public void add(int index, E item){
      if(index > size || index < 0)
        throw new ArrayIndexOutOfBoundsException();
      ensureCapacity();
      for(int i=size-1; i>=index; i--){
        elements[i+1] = elements[i];
      }
      elements[index] = item;
      size++;
    }
    /**
     * Method to add a collection to this list
     * @param c the collection to be added
     * @return true if this list changed as a result of the call
     * O(m) where m is the size of the collection c
     */
    public boolean addAll(Collection<? extends E> c){
      Iterator<? extends E> it = c.iterator();
      boolean changed = false;
      while(it.hasNext()){
        add(it.next());
        changed = true;
      }
      return changed;
    }

    /**
     * Method to add an element as the first element of this list
     * @param e element to be added
     * O(n)
     */
    public void addFirst(E e){
        add(0, e);
    }
    
    /**
     * Method to add an element as the last element of this list
     * @param e to be added
     * O(1)
     */
    public void addLast(E e){
        add(size, e);
    }

    /**
     * Check if the index is valid
     * @param index to be checked
     * @throws ArrayIndexOutOFBoundsException is index is out of bounds
     * O(1)
     */
    private void checkIndex(int index){
		  if(index < 0 || index >= size)
			    throw new ArrayIndexOutOfBoundsException(
              "Index out of bounds. Must be between 0 and "+(size-1));
    }

    /**
     * Method to clear this list
     * O(1)
     */
    public void clear() {
      size = 0; 
    }

    /**
     * clone this list
     * @return a deep copy of this list
     * O(n)
     */
    public Object clone(){
      ArrayList<E> newList = new ArrayList<E>(elements.length);
      for(int i=0; i<size; i++){
        newList.add(elements[i]);
      }
      return newList;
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
     * O(m*n) where m is the size of the collection c
     */
    public boolean containsAll(Collection<?> c){
      Iterator<?> iter = c.iterator();
      while(iter.hasNext()){
        Object element = iter.next();
        if(!contains(element)){
          return false;
        }
      }
      return true;
    }

    /**
     * Grow the length of the array 'elements' by 1.5 if it is full
     * O(n)
     */
    private void ensureCapacity() {
	    if(size >= elements.length) {
          int newCap = (int) (elements.length * 1.5);
		      E[] newElements = (E[]) new Object[newCap];
		      for(int i=0; i<size; i++){
				    newElements[i] = elements[i];
          }
		      elements = newElements;
	    }
    }

    /**
     * Method to compare two lists
     * @param o the object to be compared to this list
     * @return true if this list is equal to the given object, false otherwise
     * O(n)
     */
    public boolean equals(Object o){
      if(!(o instanceof ArrayList))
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
     * O(1)
     */
    public E get(int index) {
		  checkIndex(index);
		  return elements[index];
    }

   /**
     * Method to get the first element of this list
     * @return the value of the first element in this list
     * @throws NoSuchElementException if this list is empty
     * O(1)
     */
    public E getFirst() {
        if (size == 0) throw new NoSuchElementException("List is empty");
		  return elements[0];
    }

    /**
     * Method to get the last element of this list
     * @return the value of the last element in this list
     * @throws NoSuchElementException if this list is empty
     * O(1)
     */
    public E getLast() {
		  return get(size - 1);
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
        if(elements[i].equals(o)){
          return i;
        }
      }
      return -1;
    }

    /**
     * Method to check if this list is empty
     * @return true if this list is empty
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
    public Iterator<E> iterator(){
		  return new ArrayIterator();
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
      if (o == null) throw new NullPointerException();
      for (int i = size - 1; i >= 0; i--) {
        if (elements[i].equals(o)) {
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
    public ListIterator<E> listIterator(){
        return new ArrayListIterator(0);
    }
    /**
     * Method to get a list iterator over the elements of this list
     * @param index the position at which the list iterator should start
     * @return a ListIterator object starting at the element at the given index
     *         the given index indicates the first element that would be returned by an initial call to next()
     *         an initial call to previous() would return the element at the given index minus one
     * @throws IndexOutOfBoundsException if the index is out of bounds (index < 0 || index > size())
     * O(1)
     */
    public ListIterator<E> listIterator(int index){
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        return new ArrayListIterator(index);
    }

    /**
     * Method to remove an element at a given index
     * @param index of the element to be removed
     * @return the value of the element that was removed
     * @throws IndexOutOfBoundsException is the index is out of bounds (index < 0 || index >= size)
     * O(n)
     */
    public E remove(int index) {
      checkIndex(index);
      E value = elements[index];
      for(int i=index; i<size-1; i++){
			  elements[i] = elements[i+1];
      }
      size--;
      return value;
    }

    /**
     * Method to remove a given object from this list
     * @param o the object to find and remove
     * @return true if o was found and removed
     * O(n)
     */
    public boolean remove(Object o){
      for(int i=0; i<size; i++){
        if(elements[i].equals(o)){
          remove(i);
          return true;
        }
      }
      return false;
    }

    /**
     * Method to remove all this list's elements that are also contained in the given collection
     * @param c collection containing elements to be removed from this list
     * @return true if this list changed as a result of the call
     * O(m*n) where m is the size of the collection c
     */
    public boolean removeAll(Collection<?> c){
      Iterator<?> iter = c.iterator();
      boolean changed = false;
      while(iter.hasNext()){
        Object element = iter.next();
        while(contains(element)){
          remove(element);
          changed = true;
        }
      }
        return changed;
    }

    /**
     * Method to remove the first element of this list
     * @return the value of the removed element
     * @throws NoSuchElementException if this list is empty
     * O(1)
     */
    public E removeFirst(){
        if (size == 0) throw new NoSuchElementException("List is empty");
        return remove(0);
      }
    /**
     * Method to remove the last element of this list
     * @return the value of the removed element
     * @throws NoSuchElementException if this list is empty
     * O(1)
     */
    public E removeLast(){
        if (size == 0) throw new NoSuchElementException("List is empty");
        return remove(size - 1);
    }

    /**
     * Method to retain only the elements in this list that are contained in the given collection
     * @param c collection containing elements to be retained in this list
     * @return true if this list changed as a result of the call
     * O(n)
     */
    public boolean retainAll(Collection<?> c){
      boolean changed = false;
      for(int i=0; i<size; i++){
        if(!c.contains(elements[i])){
          remove(elements[i]);
          changed = true;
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
      ArrayList<E> reversedList = new ArrayList<E>(elements.length);
      for(int i=size-1; i>=0; i--){
        reversedList.add(elements[i]);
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
     * O(1)
     */
    public E set(int index, E element) {
		  checkIndex(index);
		  E oldValue = elements[index];
		  elements[index] = element;
		  return oldValue;
    }

    /**
     * Method to get the size of the list
     * @return number of elements in this list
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
        // insertion sort over current size
        for (int i = 1; i < size; i++) {
            E key = elements[i];
            int j = i - 1;
            if (c == null) {
                while (j >= 0 && ((Comparable) elements[j]).compareTo(key) > 0) {
                    elements[j + 1] = elements[j];
                    j--;
                }
            } else {
                while (j >= 0 && c.compare(elements[j], key) > 0) {
                    elements[j + 1] = elements[j];
                    j--;
                }
            }
            elements[j + 1] = key;
        }
    }

    /**
     * Method to extract a sublist form this list
     * @param from the index at which the sublist should start (inclusive)
     * @param to the index at which the sublit should stop (exclusive)
     * @return a copy of the specified range within this list
     *         an empty list if from equals to
     * @throws IndexOutOfBoundsException if the indices from and to are illegal
     *         (from < 0 || to > size || from > to)
     * O(n)
     */
    public List<E> subList(int from, int to)throws IndexOutOfBoundsException{
      if(from < 0 || to > size || from > to) {
        if (from > to)
          throw new ArrayIndexOutOfBoundsException("Index out of bounds in subList");
        throw new ArrayIndexOutOfBoundsException();
      }
      ArrayList<E> sublist = new ArrayList<E>(to - from);
      for(int i=from; i<to; i++){
        sublist.add(elements[i]);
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
      for(int i=0; i<size; i++){
        array[i] = elements[i];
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
		  for(int i=0; i<size-1; i++)
			    output += elements[i] + " ";
		  output += elements[size-1] + "]";
		  return output;
    }

    /**
     * Method to resize the list capacity the actual size of the list
     * O(n)
     */
    public void trimToSize() {
		  if (size != elements.length) {
			    E[] newElements = (E[]) new Object[size];
			    for(int i=0; i<size; i++)
				    newElements[i] = elements[i];
			    elements = newElements;
		  }
    }
    

    /*******************************************************
     * Inner class to implement the interface Iterator<E>  *
     *******************************************************/
    private class ArrayIterator implements Iterator<E>{
      // data member current: the index of the element at which the iterator is pointing
	    private int current = 0;
      /**
       * @return true if current did not reach the end of the list, false otherwise
       * O(1)
       */
	    public boolean hasNext() {
            return current < size; 
      }
      /**
       * @return the value of the current element and moves the index current to the next element
       * @throws NoSuchElementException if current is out of bounds
       * O(1)
      */
	    public E next() {
            if(current < 0 || current >= size)
              throw new NoSuchElementException("No more elements");
            return elements[current++]; 
        }
    } 
    
    /*******************************************************************************
     * Inner class to implement the interface ListIterator for the class ArrayList *
     *******************************************************************************/
    private class ArrayListIterator implements ListIterator<E>{
        private int current;
        /**
         * Default constructor
         */
        public ArrayListIterator(){
            this.current = 0;
        }
        /**
         * Constructor to initialize current to index
         * @param index the position where the iterator starts
         */
        public ArrayListIterator(int index){
            this.current = index;
        }
        /**
         * checks if the iterator has a next element in the list
         * @return true if the end of the list is not reached
         * O(1)
         */
        public boolean hasNext(){
            return current < size; 
        }
        /**
         * get the next element
         * @return the value of the next element pointed to by the iterator
         * O(1)
         */
        public E next(){
            if(current < 0 || current >= size)
              throw new NoSuchElementException("No more elements");
            return elements[current++]; 
        }
        /**
         * checks if the iterator has a previous element in the list
         * @return true if the beginning of the list is not reached
         * O(1)
         */
        public boolean hasPrevious(){
            return current > 0;
        }
        /**
         * get the previous element
         * @return the value of the element element pointed to by the iterator
         * O(1)
         */
        public E previous(){
            if (current < 1) throw new NoSuchElementException("No previous element");
            current--;
            return elements[current];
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