
class ArrayUtils{
    public static <T> void swap(T[] array, int i, int j){
        if (i < 0 || i >= array.length || j < 0 || j >= array.length) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    public static <T extends Comparable<T>> void sort(T[] array){
        int n = array.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                // So sánh hai phần tử liền kề
                if (array[j].compareTo(array[j + 1]) > 0) {
                    swap(array, j, j + 1);
                    swapped = true;
                }
            }
        }
    }
}