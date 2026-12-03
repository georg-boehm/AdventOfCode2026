package day1;

import java.util.Comparator;

public class ContainerIdComparator implements Comparator<Container> {
    @Override
    public int compare(Container o1, Container o2) {
        return o1.getAmount() - o2.getAmount();
    }
}
