import java.util.*;

class Room {
    private String roomType;
    private double pricePerNight;
    private List<String> amenities;

    public Room(String roomType, double pricePerNight, List<String> amenities) {
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.amenities = amenities;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public List<String> getAmenities() {
        return amenities;
    }
}

class Inventory {
    private Map<String, Integer> availability = new HashMap<>();

    public void setAvailability(String roomType, int count) {
        availability.put(roomType, count);
    }

    public Map<String, Integer> getAllAvailability() {
        return availability;
    }
}

class RoomSearchResult {
    private String roomType;
    private double price;
    private List<String> amenities;
    private int availableCount;

    public RoomSearchResult(String roomType, double price, List<String> amenities, int availableCount) {
        this.roomType = roomType;
        this.price = price;
        this.amenities = amenities;
        this.availableCount = availableCount;
    }

    public String toString() {
        return "Room Type: " + roomType +
                ", Price: " + price +
                ", Amenities: " + amenities +
                ", Available: " + availableCount;
    }
}

class SearchService {
    private Inventory inventory;
    private Map<String, Room> roomCatalog;

    public SearchService(Inventory inventory, Map<String, Room> roomCatalog) {
        this.inventory = inventory;
        this.roomCatalog = roomCatalog;
    }

    public List<RoomSearchResult> searchAvailableRooms() {
        List<RoomSearchResult> results = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : inventory.getAllAvailability().entrySet()) {
            String roomType = entry.getKey();
            int available = entry.getValue();

            if (available > 0) {
                Room room = roomCatalog.get(roomType);
                if (room != null) {
                    results.add(new RoomSearchResult(
                            room.getRoomType(),
                            room.getPricePerNight(),
                            room.getAmenities(),
                            available
                    ));
                }
            }
        }

        return results;
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {

        Inventory inventory = new Inventory();
        inventory.setAvailability("Single", 3);
        inventory.setAvailability("Double", 0);
        inventory.setAvailability("Suite", 2);

        Map<String, Room> roomCatalog = new HashMap<>();

        roomCatalog.put("Single",
                new Room("Single", 1000, Arrays.asList("WiFi", "TV")));

        roomCatalog.put("Double",
                new Room("Double", 1800, Arrays.asList("WiFi", "TV", "Mini Bar")));

        roomCatalog.put("Suite",
                new Room("Suite", 3500, Arrays.asList("WiFi", "TV", "Jacuzzi")));

        SearchService searchService = new SearchService(inventory, roomCatalog);

        List<RoomSearchResult> results = searchService.searchAvailableRooms();

        for (RoomSearchResult r : results) {
            System.out.println(r);
        }
    }
}