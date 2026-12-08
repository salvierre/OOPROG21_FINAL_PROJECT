import model.*;
import java.util.ArrayList;
import java.util.Comparator;

public class EventManager {
    private final ArrayList<Event> events = new ArrayList<>();
    private final ArrayList<Registration> registrations = new ArrayList<>();
    private int nextRegistrationNumber = 1;

    public void addEvent(Event event) {
        if(findEvent(event.getEventID()) != null)
            throw new IllegalArgumentException("Event ID " + event.getEventID() + " already exists!");
        return null;
    }

    public void updateEvent(String id, String name, java.time.LocalDate date, String venue, int capacity, EventStatus status) {
        Event e = findEvent(id);
        if(e == null)
            throw new IllegalArgumentException("Event not found!");
        if(capacity < countActive(e))
            throw new IllegalArgumentException("Capacity cannot be lower than the " + countActive(e) + " active registration/s.");
        e.setName(name);
        e.setDate(date);
        e.setVenue(venue);
        e.setCapacity(capacity);
        e.setStatus(status);
    }

    public void deleteEvent(String id) {
        Event e = findEvent(id);
        if(e == null)
            throw new IllegalArgumentException("Event not found!");
        for(Registration r: registrations)
            if(r.getEvent() == e)
                throw new IllegalArgumentException("This event already has registrations." + "Set its status calcelled instead of deleting it.");
        events.remove(e);
    }

    public ArrayList<Event> searchEvents(String keyword) {

    }
}
