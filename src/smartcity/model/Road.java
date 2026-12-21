

package smartcity.model;

public class Road {

    private Location from;
    private Location to;
    private double distance;

    public Road(Location from, Location to, double distance) {
        this.from = from;
        this.to = to;
        this.distance = distance;
    }

    public Location getFrom() {
        return from;
    }

    public Location getTo() {
        return to;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    @Override
    public String toString() {
        return from.getName() + " <-> " +
               to.getName() + " : " +
               distance + " km";
    }
}
