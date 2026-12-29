package uoc.ds.pr.util;

import edu.uoc.ds.adt.sequential.FiniteContainer;
import edu.uoc.ds.traversal.Iterator;

import java.util.Comparator;

public class OrderedVector<E> implements FiniteContainer<E> {

    //Atributs
    private final E[] elements;
    private final int capacity;
    private final Comparator<E> comparator;
    private int numElements;

    @SuppressWarnings("unchecked")
    public OrderedVector(int capacity, Comparator<E> comparator) {
        this.capacity = capacity;
        this.comparator = comparator;
        this.elements = (E[]) new Object[capacity];
        this.numElements = 0;
    }

    //Insertar un element
    public void update(E element) {
        //Si l'element existeix, s'elimina i es torna a inserir
        delete(element);

        int position = 0;

        //Cerquem la posició de l'element
        while(position < numElements && comparator.compare(element, elements[position]) <= 0){
            position++;
        }

        //Si el vector es ple, ignorem l'element
        if(numElements == capacity && position >= capacity){
            return;
        }

        //Si hi ha espai es desplaçen els elements necessaris
        int lastPosition = Math.min(numElements, capacity - 1);

        for (int i = lastPosition; i > position; i--) {
            elements[i] = elements[i - 1];
        }

        elements[position] = element;

        if (numElements < capacity) {
            numElements++;
        }

    }

    //Eliminar un element
    public void delete(E element){
        int position = -1;

        for (int i = 0; i < numElements; i++) {
            if (elements[i].equals(element)) {
                position = i;
                break;
            }
        }

        if (position == -1) {
            return;
        }

        // Desplacem els elements per eliminar el buit.
        for (int i = position; i < numElements - 1; i++) {
            elements[i] = elements[i + 1];
        }

        elements[numElements - 1] = null;
        numElements--;


    }

    @Override
    public boolean isEmpty() {
        return numElements == 0;
    }

    @Override
    public boolean isFull() {
        return numElements == capacity;
    }

    @Override
    public int size() {
        return numElements;
    }

    @Override
    public Iterator<E> values() {

        // Creem una còpia per mantenir estable l'iterador.
        E[] snapshot = java.util.Arrays.copyOf(elements, numElements);

        return new Iterator<E>() {
            private int current = 0;

            @Override
            public boolean hasNext() {
                return current < snapshot.length;
            }

            @Override
            public E next() {
                return snapshot[current++];
            }
        };
    }


}
