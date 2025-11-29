import java.util.*;

public class RailwaySystem {
    private final int TOTAL_SEATS = 5;
    private List<Passenger> confirmed = new ArrayList<>();
    private Queue<Passenger> waiting = new LinkedList<>();

    public boolean bookPassenger(Passenger p) {
        if (confirmed.size() < TOTAL_SEATS) {
            p.setStatus("Confirmed");
            confirmed.add(p);
            return true;
        } else {
            p.setStatus("Waiting");
            waiting.offer(p);
            return false;
        }
    }

    public boolean cancelPassenger(String name) {
        for (int i = 0; i < confirmed.size(); i++) {
            if (confirmed.get(i).getName().equalsIgnoreCase(name)) {
                confirmed.remove(i);
                if (!waiting.isEmpty()) {
                    Passenger promoted = waiting.poll();
                    promoted.setStatus("Confirmed");
                    confirmed.add(promoted);
                }
                return true;
            }
        }
        return false;
    }

    public List<Passenger> getConfirmedPassengers() {
        return confirmed;
    }

    public List<Passenger> getWaitingList() {
        return new ArrayList<>(waiting);
    }
}
