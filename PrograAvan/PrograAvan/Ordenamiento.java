package PrograAvan;

public class Ordenamiento {
    /* insercion */
    public static <T extends Comparable<T>> void sort_inser(T[] arr) {
        for (int i = 1; i < arr.length; i++) {
            T clave = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].compareTo(clave) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = clave;
        }
    }
    /*merge sort*/
    public static <T extends Comparable<T>> void sort_merge(T[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        @SuppressWarnings("unchecked")
        T[] temp = (T[]) new Comparable[arr.length];
        mergeSort(arr, temp, 0, arr.length - 1);
    }

    private static <T extends Comparable<T>> void mergeSort(T[] arr, T[] temp, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, temp, left, mid);
            mergeSort(arr, temp, mid + 1, right);

            // Combinar
            merge(arr, temp, left, mid, right);
        }
    }

    private static <T extends Comparable<T>> void merge(T[] arr, T[] temp, int left, int mid, int right) {
        // Copiar al arreglo temporal
        for (int i = left; i <= right; i++) {
            temp[i] = arr[i];
        }

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (temp[i].compareTo(temp[j]) <= 0) {
                arr[k] = temp[i];
                i++;
            } else {
                arr[k] = temp[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            arr[k] = temp[i];
            i++;
            k++;
        }
    }
}