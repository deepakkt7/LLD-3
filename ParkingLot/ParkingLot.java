
import java.util.List;

public class ParkingLot {

    // Attributes:
    String parkingLotName;
    List<Floor> floors;
    List<Gate> entryGates;
    List<Gate> exitGates;
    ParkingStrategy slotAlotmentStrategy;
    BillingStrategy priceCalculationStrategy;

    // Methods:
    public void startFunctioning() {
        System.out.println("Parking Lot is now functioning");
    }
}

class Floor {

    // Attributes:
    String floorName;
    List<Slot> slots;
    FloorStatus floorStatus;

    // Methods:
}

class Slot {

    // Attributes:
    String slotName;
    SlotType slotType;
    SlotStatus slotStatus;

    // Methods:
}

abstract class Gate {

    // Attributes:
    String gateNumber;
    GateType gateType;
    Operator operator;

    // Methods:
}

class EntryGate extends Gate {

    // Attributes:
    // Methods:
}

class ExitGate extends Gate {

    // Attributes:
    // Methods:
}

class Operator {

    // Attributes:
    String operatorId;
    String name;

    // Methods:
}

class Ticket {

    // Attributes:
    String ticketNumber;
    Gate entryGate;
    Operator operator;
    String vehicleNumber;
    VehicleType vehicleType;
    int entryTime;

    // Methods:
}

class Bill {

    // Attributes:
    String billNumber;
    Gate exitGate;
    Operator operator;
    int exitTime;
    Ticket entryTicket;
    int totalBillAmount;
    int remainingAmount;
    List<Receipt> billSettlementReceipts;

    // Methods:
}

class Receipt {

    // Attributes:
    String receiptNumber;
    Operator operator;
    int time;
    PaymentMode modePayment;
    int amount;

    // Methods:
}

interface ParkingStrategy {

    // Methods:
}

interface BillingStrategy {

    // Methods:
}

enum FloorStatus {
    OPERATIONAL,
    NON_OPERATIONAL
}

enum SlotType {
    BIKE,
    CAR,
    TRUCK
}

enum SlotStatus {
    VACANT,
    OCCUPIED,
    OUT_OF_SERVICE
}

enum GateType {
    ENTRY,
    EXIT
}

enum VehicleType {
    BIKE,
    CAR,
    TRUCK
}

enum PaymentMode {
    CASH,
    CARD,
    ONLINE
}
