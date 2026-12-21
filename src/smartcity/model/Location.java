

package smartcity.model;

public class Location {

    private String name;
    private String type;

    public Location(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isHospital() {
        return type.equalsIgnoreCase("H");
    }

    @Override
    public String toString() {
        return "Location Name: " + name +
               ", Type: " + (isHospital() ? "Hospital" : "Normal");
    }
}
