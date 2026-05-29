# Task 1: UML Reverse Engineering Guide & Class Diagram

Welcome! This guide is designed for beginners to easily understand how to reverse engineer a Java project to generate a UML (Unified Modeling Language) Class Diagram, specifically using NetBeans, and explains the class relationships in this Hotel Management System.

---

## 1. How to Reverse Engineer in NetBeans (Step-by-Step)

If you are using NetBeans IDE to generate a UML diagram from this source code, follow these beginner-friendly steps:

### Option A: Using the "EasyUML" Plugin (Recommended for NetBeans)
1. **Open NetBeans IDE**.
2. Go to the top menu and select **Tools** -> **Plugins**.
3. Go to the **Available Plugins** tab.
4. In the search box on the right, type `easyUML`.
5. Check the box next to **easyUML** and click **Install**. Follow the installer wizard (click Next, Accept, and Finish). Restart NetBeans if prompted.
6. Once installed, **Open the Hotel Management System Project** in NetBeans.
7. Right-click on the project name in the left **Projects panel** and select **Create UML Class Diagram**.
8. A window will open asking you to select which packages or classes to include. Keep all selected and click **Generate**.
9. NetBeans will create a beautiful visual diagram of your classes where you can drag and arrange them. You can export this diagram as an image (PNG/JPEG) by right-clicking on the diagram canvas and choosing **Export as Image**.

### Option B: Using the "PlantUML" Plugin
1. Open **Tools** -> **Plugins** -> **Available Plugins** in NetBeans.
2. Search for `PlantUML` and install it.
3. Once installed, select any Java package or class in your project.
4. Go to **Window** -> **PlantUML** to view the automatically generated class relationships in code-based diagram style!

---

## 2. Interactive UML Class Diagram (Mermaid)

When you push this project to **GitHub**, the code below will automatically render into a beautiful, interactive diagram! It shows the classes grouped by their package layers.

```mermaid
classDiagram
    %% Core Domain Classes Package
    namespace I3_Classes {
        class UserInfo {
            -int customer_id
            -String name
            -String address
            -String phone_no
            -String type
            +getCustomer_id() int
            +setCustomer_id(int id)
            +getName() String
            +setName(String name)
            +getAddress() String
            +setAddress(String addr)
            +getPhone_no() String
            +setPhone_no(String phone)
            +getType() String
            +setType(String type)
        }

        class Room {
            -int room_id
            -String room_no
            -int bed_number
            -boolean hasTV
            -boolean hasWIFI
            -boolean hasGizer
            -boolean hasPhone
            -RoomFare room_class
            +getRoom_id() int
            +setRoom_id(int id)
            +getRoom_no() String
            +setRoom_no(String roomNo)
            +getBed_number() int
            +setBed_number(int beds)
            +isHasTV() boolean
            +setHasTV(boolean tv)
            +isHasWIFI() boolean
            +setHasWIFI(boolean wifi)
            +isHasGizer() boolean
            +setHasGizer(boolean gizer)
            +isHasPhone() boolean
            +setHasPhone(boolean phone)
            +getRoom_class() RoomFare
            +setRoom_class(RoomFare roomFare)
        }

        class RoomFare {
            -String room_type
            -int pricePerDay
            +getRoom_type() String
            +setRoom_type(String type)
            +getPricePerDay() int
            +setPricePerDay(int price)
        }

        class Booking {
            -int booking_id
            -UserInfo customer
            -ArrayList~Room~ rooms
            -long checkInDateTime
            -long checkOutDateTime
            -String bookingType
            -int person
            +getBooking_id() int
            +setBooking_id(int id)
            +getBookingType() String
            +setBookingType(String type)
            +addRoom(String roomNo)
            +removeRoom(String roomNo)
            +getPerson() int
            +setPerson(int person)
            +getRooms() ArrayList~Room~
            +getRoomsFare() int
            +getCustomer() UserInfo
            +setCustomer(UserInfo user)
            +getCheckInDateTime() long
            +setCheckInDateTime(long time)
            +getCheckOutDateTime() long
            +setCheckOutDateTime(long time)
        }

        class Food {
            -int food_id
            -String name
            -double price
            +getFood_id() int
            +setFood_id(int id)
            +getName() String
            +setName(String name)
            +getPrice() double
            +setPrice(double price)
        }

        class Item {
            -int item_id
            -String item_name
            -String description
            -double price
            +getItem_id() int
            +setItem_id(int id)
            +getItem_name() String
            +setItem_name(String name)
            +getDescription() String
            +setDescription(String desc)
            +getPrice() double
            +setPrice(double price)
        }

        class Order {
            -int orderId
            -int bookingId
            -String foodItem
            -int quantity
            -double price
            -double total
            +getOrderId() int
            +setOrderId(int id)
            +getBookingId() int
            +setBookingId(int id)
            +getFoodItem() String
            +setFoodItem(String name)
            +getQuantity() int
            +setQuantity(int qty)
            +getPrice() double
            +setPrice(double pr)
            +getTotal() double
            +setTotal(double tot)
        }

        class Payment {
            -int paymentId
            -int bookingId
            -double amount
            -String paymentDate
            +getPaymentId() int
            +setPaymentId(int id)
            +getBookingId() int
            +setBookingId(int id)
            +getAmount() double
            +setAmount(double amt)
            +getPaymentDate() String
            +setPaymentDate(String date)
        }
    }

    %% Database Operations Package
    namespace I3_DatabaseOperation {
        class DataBaseConnection {
            +connectTODB()* Connection
        }

        class CustomerDb {
            -Connection conn
            -PreparedStatement statement
            -ResultSet result
            +insertCustomer(UserInfo user)
            +updateCustomer(UserInfo user)
            +deleteCustomer(int userId)
            +getAllCustomer() ResultSet
            -flushStatementOnly()
            +flushAll()
        }

        class RoomDb {
            -Connection conn
            -PreparedStatement statement
            -ResultSet result
            +insertRoom(Room room)
            +getRooms() ResultSet
            +getNoOfRooms() int
            +getAllRoomNames() ResultSet
            +deleteRoom(int roomId)
            +updateRoom(Room room)
            +boolToString(boolean value) String
            +insertRoomType(RoomFare roomType)
            +getRoomType() ResultSet
            +updateRoomType(RoomFare roomType)
            -flushStatmentOnly()
            +flushAll()
        }

        class ItemDb {
            -Connection conn
            -PreparedStatement statement
            -ResultSet result
            +insertItem(Item item)
            +updateItem(Item item)
            +getItems() ResultSet
            +deleteItem(int itemId)
            -flushStatmentOnly()
            +flushAll()
        }

        class FoodDb {
            -Connection conn
            -PreparedStatement statement
            -ResultSet result
            +insertFood(Food food)
            +getFoods() ResultSet
            +updateFood(Food food)
            +deleteFood(int foodId)
            -flushStatmentOnly()
            +flushAll()
        }

        class BookingDb {
            -Connection conn
            -PreparedStatement statement
            -ResultSet result
            +insertBooking(Booking booking)
            +getBookingInformation() ResultSet
            +getABooking(int bookingId) ResultSet
            +bookingsReadyForOrder(String roomName) ResultSet
            +updateCheckOut(int bookingId, long checkOutTime)
            +getRoomPrice(int bookingId) int
            +insertOrder(Order order)
            +getAllPaymentInfo(int bookingId) ResultSet
            +flushAll()
            +flushStatementOnly()
        }
    }

    %% Associations (Relationships)
    Room "1" *-- "1" RoomFare : has room_class
    Booking "1" *-- "1" UserInfo : booked by customer
    Booking "1" *-- "many" Room : contains booked rooms
    
    CustomerDb ..> UserInfo : manages
    RoomDb ..> Room : manages
    RoomDb ..> RoomFare : manages
    ItemDb ..> Item : manages
    FoodDb ..> Food : manages
    BookingDb ..> Booking : manages
    BookingDb ..> Order : manages
    
    CustomerDb ..> DataBaseConnection : uses
    RoomDb ..> DataBaseConnection : uses
    ItemDb ..> DataBaseConnection : uses
    FoodDb ..> DataBaseConnection : uses
    BookingDb ..> DataBaseConnection : uses
```

---

## 3. Explaining Class Relationships (For Beginners)

If you are new to object-oriented programming (OOP), here is a simple breakdown of how the classes in this system talk to each other:

1. **Composition (`*--`)**:
   - **`Room` has `RoomFare`:** A room cannot calculate its own price without knowing its class/category (e.g. Standard, Luxury). The `Room` class contains an instance of `RoomFare`.
   - **`Booking` has `UserInfo` and `Room` list:** A booking is completely useless unless we know *who* booked it (the customer, which is `UserInfo`) and *which* rooms they booked (represented by a list of `Room` objects).
2. **Dependency (`..>`)**:
   - The database operation classes (like `CustomerDb` and `RoomDb`) depend on `DataBaseConnection` to open a pipe to the SQLite database file (`hotel.sqlite`).
   - The database classes also depend on the entity objects (like `UserInfo` or `Room`) to transfer data from the code into the database tables. This is often called the **Data Access Object (DAO)** pattern.
