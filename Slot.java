public class Slot {
    public enum SlotType { REGULAR, HANDICAPPED, EV, VIP }

    String slotId;
    Car car;
    boolean isFree;
    SlotType type;

    public Slot(String slotId) {
        this(slotId, SlotType.REGULAR);
    }

    public Slot(String slotId, SlotType type) {
        this.slotId = slotId;
        this.type = type;
        this.isFree = true;
        this.car = null;
    }

    public void park(Car c) {
        this.car = c;
        this.isFree = false;
    }

    public void free() {
        this.car = null;
        this.isFree = true;
    }

    @Override
    public String toString() {
        if (isFree) return "[    ]";
        return "[" + car.number + "]";
    }
}
