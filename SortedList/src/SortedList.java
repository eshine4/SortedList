import java.util.ArrayList;

public class SortedList {
    private ArrayList<String> data;

    public SortedList() {
        data = new ArrayList<>();
    }

    public void add(String value) {
        int index = binarySearchInsertPos(value);
        data.add(index, value);
    }

    private int binarySearchInsertPos(String target) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int result = target.compareToIgnoreCase(data.get(mid));

            if (result == 0) {
                return mid;
            } else if (result < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    public int search(String target) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int result = target.compareToIgnoreCase(data.get(mid));

            if (result == 0) {
                return mid;
            } else if (result < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    public ArrayList<String> getData() {
        return data;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String s : data) {
            sb.append(s).append("\n");
        }
        return sb.toString();
    }
}
