
package interfaces;

public interface ITree<T> {
    T getRootData();
    int getHeight();
    int getNumberNodes();
    boolean empty();
    void clear();
    boolean contains(T dato); 
}
