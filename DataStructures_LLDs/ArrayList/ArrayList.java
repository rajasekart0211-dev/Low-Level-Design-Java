import java.util.Objects;
import java.util.Arrays;

public class ArrayList<T>{

    private int size;
    private final static int DEFAULT_CAPACITY = 16;
    private T[] elements;

    @SuppressWarnings("unchecked")
    public ArrayList(){
        this.size = 0;
        this.elements = (T[]) new Object[DEFAULT_CAPACITY];
    }

    @SuppressWarnings("unchecked")
    public ArrayList(int capacity){
        if(size <= 0 ) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.size = 0;
        this.elements = (T[]) new Object[capacity];
    }

    public int size(){
        return size;
    }

    public void add(T element){
        if(element == null) {
            System.out.println("Element to be inserted cannot be null!");
            return;
        }
        if(size == elements.length) {
            resize();
        }
        elements[size++] = element;

    }

    public void add(int index, T element){
        if(index < 0 || index > size){
            throw new IllegalArgumentException("Invalid element!");
        }
        if(element == null){
            throw new IllegalArgumentException("Element cannot be null");
        }
        if(size == elements.length) {
            resize();
        }

        for(int i=size; i>index; i--){
            elements[i] = elements[i-1];
        }
        elements[index] = element;
        size++;

    }

    public T get(int index){
        if(index < 0 || index >= size){
            System.out.println("Invalid index");
            return null;
        }
        return elements[index];
    }

    public T set(int index, T element){
        if(index < 0 || index >= size){
            System.out.println("Invalid index");
            return null;
        }
        T deletedElement = elements[index];
        elements[index] = element;
        return deletedElement;
    }

    public T remove(int index){
        if(index < 0 || index >= size){
            System.out.println("Invalid index to Delete an element!");
            return null;
        }
        T deletedElement = elements[index];
        for(int i=index; i<size-1; i++){
            elements[i] = elements[i+1];
        }
        elements[size-1] = null;
        size--;
        return deletedElement;
    }

    public boolean removeByValue(T element){
        for(int i=0; i<size; i++){
            if(Objects.equals(elements[i], element)){
                remove(i);
                return true;
            }
        }
        return false;
    }

    public void clear(){
        for(int i=0; i<size; i++){
            elements[i] = null;
        }
        this.size = 0;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean contains(T element){
        for(int i=0;i<size;i++){
            if(Objects.equals(elements[i], element)){
                return true;
            }
        }
        return false;
    }

    public int indexOf(T element){
        for(int i=0; i< size; i++){
            if(Objects.equals(elements[i], element)){
                return i;
            }
        }
        return -1;
    }

    public int lastIndexOf(T element){
        for(int i=size-1; i>=0; i--){
            if(Objects.equals(elements[i], element)){
                return i;
            }
        }
        return -1;
    }

    @SuppressWarnings("unchecked")
    private void resize(){
        T[] oldElements = elements;
        elements = (T[]) new Object[elements.length * 2];

        for(int i=0; i<size; i++){
            elements[i] = oldElements[i];
        }
    }

    @SuppressWarnings("unchecked")
    public void trimToSize(){
        T[] oldElements = elements;
        elements = (T[]) new Object[size];

        for(int i=0; i<size; i++){
            elements[i] = oldElements[i];
        }
    }

    public int capacity(){
        return elements.length;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        sb.append("[");
        for(int i=0; i<size; i++){
            sb.append(elements[i]);

            if(i != size-1){
                sb.append(", ");
            }
        }
        sb.append("]");

        return sb.toString();
    }

}