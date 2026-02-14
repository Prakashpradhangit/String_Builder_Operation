import java.util.Arrays;
import java.util.Stack;

class MyStringBuilder {
    private char[] value;
    private int count;
    private Stack<String> history; // for undo feature

    public MyStringBuilder() {
        value = new char[16];
        count = 0;
        history = new Stack<>();
    }

    
    private void ensureCapacity(int minCapacity) {
        if (minCapacity > value.length) {
            int newCapacity = value.length * 2 + 2;
            if (newCapacity < minCapacity) {
                newCapacity = minCapacity;
            }
            value = Arrays.copyOf(value, newCapacity);
        }
    }


    private void saveState() {
        history.push(this.toString());
    }

    // Append method
    public MyStringBuilder append(String str) {
        if (str == null)
            str = "null";

        saveState();

        int len = str.length();
        ensureCapacity(count + len);

        str.getChars(0, len, value, count);
        count += len;

        return this;
    }

    // Undo last modification
    public void undo() {
        if (!history.isEmpty()) {
            String prev = history.pop();
            value = prev.toCharArray();
            count = value.length;
        }
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }
}

public class Task1 {
    public static void main(String[] args) {

        MyStringBuilder sb = new MyStringBuilder();

        sb.append("Hello ");
        System.out.println(sb);

        sb.append("Prakash ");
        System.out.println(sb);

        sb.append("Pradhan");
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);

        sb.undo();
        System.out.println(sb);
    }

}
