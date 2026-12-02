
import java.util.*;

class StockSpanner {

    ArrayList<Integer> prices;
    Stack<Integer> stack;

    public StockSpanner() {
        prices = new ArrayList<>();
        stack = new Stack<>();
    }

    public int next(int price) {

        prices.add(price);

        int i = prices.size() - 1;

        while (!stack.isEmpty() &&
               prices.get(stack.peek()) <= price) {

            stack.pop();
        }

        int span;

        if (stack.isEmpty()) {
            span = i + 1;
        } else {
            span = i - stack.peek();
        }

        stack.push(i);

        return span;
    }
}
