package com.smartpark.app.database;

import android.content.Context;

import com.smartpark.app.model.Admin;
import com.smartpark.app.model.Booking;
import com.smartpark.app.model.Customer;
import com.smartpark.app.model.ParkingSlot;
import com.smartpark.app.model.Payment;
import com.smartpark.app.model.User;
import com.smartpark.app.model.Vehicle;
import com.smartpark.app.utils.Constants;
import com.smartpark.app.utils.DateTimeUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Central database helper wrapping Room DAOs and transactions.
 * Maps between Room persistence entities and OOP domain models (Customer, Admin, ParkingSlot, Booking, Payment).
 */
public class DatabaseHelper {

    private static volatile DatabaseHelper instance;
    private static final Object BOOKING_LOCK = new Object();

    private final SmartParkDatabase db;

    private DatabaseHelper(Context context) {
        this.db = SmartParkDatabase.getInstance(context);
        seedInitialDataIfNeeded();
    }

    public static DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            synchronized (DatabaseHelper.class) {
                if (instance == null) {
                    instance = new DatabaseHelper(context.getApplicationContext());
                }
            }
        }
        return instance;
    }

    /**
     * Seeds default Admin, demo Customer, 20 Parking Slots, and initial sample reservations on first launch.
     */
    public void seedInitialDataIfNeeded() {
        if (db.userDao().getUserCount() == 0) {
            UserEntity admin = new UserEntity(
                    "USR-ADMIN1",
                    "SmartPark Admin",
                    "9876543210",
                    Constants.DEFAULT_ADMIN_EMAIL,
                    Constants.DEFAULT_ADMIN_PASS,
                    Constants.ROLE_ADMIN
            );
            UserEntity demoCustomer = new UserEntity(
                    "USR-DEMO01",
                    "Aarav Sharma",
                    "9876501234",
                    Constants.DEFAULT_USER_EMAIL,
                    Constants.DEFAULT_USER_PASS,
                    Constants.ROLE_CUSTOMER
            );
            db.userDao().insert(admin);
            db.userDao().insert(demoCustomer);
        }

        if (db.parkingSlotDao().getTotalCount() == 0) {
            List<ParkingSlotEntity> slots = new ArrayList<>();
            // 10 Two-Wheeler slots (A-01 to A-10)
            for (int i = 1; i <= 10; i++) {
                String number = String.format(Locale.ROOT, "A-%02d", i);
                String status = Constants.SLOT_AVAILABLE;
                if (i == 9) {
                    status = Constants.SLOT_OCCUPIED;
                } else if (i == 10) {
                    status = Constants.SLOT_RESERVED;
                }
                slots.add(new ParkingSlotEntity(
                        "SLOT-TW-" + i,
                        number,
                        Constants.TYPE_TWO_WHEELER,
                        status,
                        Constants.RATE_TWO_WHEELER
                ));
            }
            // 10 Four-Wheeler slots (B-01 to B-10)
            for (int i = 1; i <= 10; i++) {
                String number = String.format(Locale.ROOT, "B-%02d", i);
                String status = Constants.SLOT_AVAILABLE;
                if (i == 9) {
                    status = Constants.SLOT_OCCUPIED;
                } else if (i == 10) {
                    status = Constants.SLOT_RESERVED;
                }
                slots.add(new ParkingSlotEntity(
                        "SLOT-FW-" + i,
                        number,
                        Constants.TYPE_FOUR_WHEELER,
                        status,
                        Constants.RATE_FOUR_WHEELER
                ));
            }
            db.parkingSlotDao().insertAll(slots);

            if (db.bookingDao().getTotalBookingCount() == 0) {
                seedSampleBookings();
            }
        }
    }

    private void seedSampleBookings() {
        long now = System.currentTimeMillis();
        long twoHoursAgo = now - (2L * 60L * 60L * 1000L);

        BookingEntity occupied1 = new BookingEntity("BK-DEMO01");
        occupied1.userId = "USR-DEMO01";
        occupied1.userName = "Aarav Sharma";
        occupied1.slotId = "SLOT-TW-9";
        occupied1.slotNumber = "A-09";
        occupied1.vehicleNumber = "MH12AB4521";
        occupied1.vehicleType = Constants.TYPE_TWO_WHEELER;
        occupied1.bookingDate = DateTimeUtils.formatDateTime(twoHoursAgo);
        occupied1.startTimeMillis = twoHoursAgo;
        occupied1.expectedDurationHours = 3;
        occupied1.hourlyRate = Constants.RATE_TWO_WHEELER;
        occupied1.estimatedAmount = 60.0;
        occupied1.finalAmount = 60.0;
        occupied1.paymentMethod = Constants.PAYMENT_UPI;
        occupied1.paymentStatus = Constants.PAYMENT_STATUS_PAID;
        occupied1.paymentReference = "UPI-DEMO01";
        occupied1.bookingStatus = Constants.BOOKING_ACTIVE;

        BookingEntity reserved1 = new BookingEntity("BK-DEMO02");
        reserved1.userId = "USR-DEMO01";
        reserved1.userName = "Aarav Sharma";
        reserved1.slotId = "SLOT-FW-10";
        reserved1.slotNumber = "B-10";
        reserved1.vehicleNumber = "MH14CD9087";
        reserved1.vehicleType = Constants.TYPE_FOUR_WHEELER;
        reserved1.bookingDate = DateTimeUtils.formatDateTime(now);
        reserved1.startTimeMillis = now;
        reserved1.expectedDurationHours = 2;
        reserved1.hourlyRate = Constants.RATE_FOUR_WHEELER;
        reserved1.estimatedAmount = 80.0;
        reserved1.finalAmount = 80.0;
        reserved1.paymentMethod = Constants.PAYMENT_CASH;
        reserved1.paymentStatus = Constants.PAYMENT_STATUS_PENDING;
        reserved1.paymentReference = "CASH-DEMO02";
        reserved1.bookingStatus = Constants.BOOKING_RESERVED;

        db.bookingDao().insert(occupied1);
        db.bookingDao().insert(reserved1);
    }

    // ==================== USER OPERATIONS ====================

    public User login(String email, String password) {
        UserEntity entity = db.userDao().authenticate(email.trim(), password);
        return entity == null ? null : toUserModel(entity);
    }

    public boolean isEmailRegistered(String email) {
        return db.userDao().findByEmail(email.trim()) != null;
    }

    public User registerCustomer(String name, String phone, String email, String password) {
        if (isEmailRegistered(email)) {
            return null;
        }
        String userId = DateTimeUtils.generateUniqueId("USR");
        UserEntity entity = new UserEntity(
                userId,
                name.trim(),
                phone.trim(),
                email.trim().toLowerCase(Locale.ROOT),
                password,
                Constants.ROLE_CUSTOMER
        );
        db.userDao().insert(entity);
        return toUserModel(entity);
    }

    public User getUserById(String userId) {
        UserEntity entity = db.userDao().findById(userId);
        return entity == null ? null : toUserModel(entity);
    }

    public boolean updateUserProfile(String userId, String name, String phone) {
        UserEntity entity = db.userDao().findById(userId);
        if (entity == null) {
            return false;
        }
        entity.name = name.trim();
        entity.phone = phone.trim();
        db.userDao().update(entity);
        return true;
    }

    public List<User> getAllUsers() {
        List<UserEntity> entities = db.userDao().getAllUsers();
        List<User> users = new ArrayList<>();
        for (UserEntity e : entities) {
            users.add(toUserModel(e));
        }
        return users;
    }

    public int getUserCount() {
        return db.userDao().getUserCount();
    }

    // ==================== SLOT OPERATIONS ====================

    public List<ParkingSlot> getAllSlots() {
        return toSlotModels(db.parkingSlotDao().getAllSlots());
    }

    public List<ParkingSlot> getAvailableSlots() {
        return toSlotModels(db.parkingSlotDao().getSlotsByStatus(Constants.SLOT_AVAILABLE));
    }

    public ParkingSlot getSlotById(String slotId) {
        ParkingSlotEntity entity = db.parkingSlotDao().getSlotById(slotId);
        return entity == null ? null : toSlotModel(entity);
    }

    public boolean addSlot(ParkingSlot slot) {
        if (db.parkingSlotDao().getSlotByNumber(slot.getSlotNumber()) != null) {
            return false;
        }
        ParkingSlotEntity entity = new ParkingSlotEntity(
                slot.getSlotId(),
                slot.getSlotNumber().toUpperCase(Locale.ROOT),
                slot.getParkingType(),
                slot.getStatus(),
                slot.getHourlyRate()
        );
        db.parkingSlotDao().insert(entity);
        return true;
    }

    public boolean removeSlot(String slotId) {
        ParkingSlotEntity slot = db.parkingSlotDao().getSlotById(slotId);
        if (slot == null || !Constants.SLOT_AVAILABLE.equals(slot.status)) {
            return false;
        }
        return db.parkingSlotDao().deleteById(slotId) > 0;
    }

    public boolean updateSlotStatus(String slotId, String newStatus) {
        return db.parkingSlotDao().updateSlotStatus(slotId, newStatus) > 0;
    }

    public int getTotalSlotCount() {
        return db.parkingSlotDao().getTotalCount();
    }

    public int getSlotCountByStatus(String status) {
        return db.parkingSlotDao().getCountByStatus(status);
    }

    // ==================== BOOKING & PAYMENT OPERATIONS ====================

    /**
     * Thread-safe and DB-transactional slot reservation that prevents two users from booking the same slot simultaneously.
     */
    public Booking createBookingAtomically(String userId, String userName, String slotId,
                                           String vehicleNumber, String vehicleType, int expectedHours) {
        synchronized (BOOKING_LOCK) {
            final Booking[] createdHolder = new Booking[1];
            db.runInTransaction(() -> {
                ParkingSlotEntity slot = db.parkingSlotDao().getSlotById(slotId);
                if (slot == null || !Constants.SLOT_AVAILABLE.equals(slot.status)) {
                    createdHolder[0] = null;
                    return;
                }

                // Mark slot RESERVED immediately inside transaction so no concurrent booking succeeds
                db.parkingSlotDao().updateSlotStatus(slotId, Constants.SLOT_RESERVED);

                // Save or update user's vehicle record
                VehicleEntity existingVehicle = db.vehicleDao().findByRegistrationNumber(vehicleNumber);
                if (existingVehicle == null) {
                    db.vehicleDao().insert(new VehicleEntity(
                            DateTimeUtils.generateUniqueId("VEH"),
                            userId,
                            vehicleNumber,
                            vehicleType
                    ));
                }

                long now = System.currentTimeMillis();
                String bookingId = DateTimeUtils.generateUniqueId("BK");
                double estimatedAmount = slot.hourlyRate * expectedHours;

                BookingEntity bookingEntity = new BookingEntity(bookingId);
                bookingEntity.userId = userId;
                bookingEntity.userName = userName;
                bookingEntity.slotId = slot.slotId;
                bookingEntity.slotNumber = slot.slotNumber;
                bookingEntity.vehicleNumber = vehicleNumber;
                bookingEntity.vehicleType = vehicleType;
                bookingEntity.bookingDate = DateTimeUtils.formatDateTime(now);
                bookingEntity.startTimeMillis = now;
                bookingEntity.endTimeMillis = 0L;
                bookingEntity.expectedDurationHours = expectedHours;
                bookingEntity.actualDurationHours = expectedHours;
                bookingEntity.hourlyRate = slot.hourlyRate;
                bookingEntity.estimatedAmount = estimatedAmount;
                bookingEntity.finalAmount = estimatedAmount;
                bookingEntity.paymentMethod = "Pending Selection";
                bookingEntity.paymentStatus = Constants.PAYMENT_STATUS_PENDING;
                bookingEntity.paymentReference = "";
                bookingEntity.bookingStatus = Constants.BOOKING_RESERVED;

                db.bookingDao().insert(bookingEntity);
                createdHolder[0] = toBookingModel(bookingEntity);
            });
            return createdHolder[0];
        }
    }

    /**
     * Executes simulated payment polymorphically and updates booking + slot status atomically.
     */
    public boolean completePaymentAtomically(String bookingId, Payment payment) {
        synchronized (BOOKING_LOCK) {
            final boolean[] success = {false};
            db.runInTransaction(() -> {
                BookingEntity booking = db.bookingDao().getBookingById(bookingId);
                if (booking == null || Constants.BOOKING_CANCELLED.equals(booking.bookingStatus)) {
                    return;
                }

                boolean paid = payment.processPayment();
                if (!paid) {
                    return;
                }

                PaymentEntity paymentEntity = new PaymentEntity(
                        payment.getPaymentId(),
                        booking.bookingId,
                        payment.getAmount(),
                        payment.getPaymentMethodName(),
                        payment.getPaymentDate(),
                        payment.getStatus(),
                        payment.getTransactionReference()
                );
                db.paymentDao().insert(paymentEntity);

                booking.paymentMethod = payment.getPaymentMethodName();
                booking.paymentStatus = payment.getStatus();
                booking.paymentReference = payment.getTransactionReference();
                booking.bookingStatus = Constants.BOOKING_ACTIVE;
                db.bookingDao().update(booking);

                // UPI-paid bookings immediately mark slot OCCUPIED; Cash-at-counter keeps slot RESERVED until exit
                String nextSlotStatus = Constants.PAYMENT_STATUS_PAID.equals(payment.getStatus())
                        ? Constants.SLOT_OCCUPIED
                        : Constants.SLOT_RESERVED;
                db.parkingSlotDao().updateSlotStatus(booking.slotId, nextSlotStatus);
                success[0] = true;
            });
            return success[0];
        }
    }

    public boolean cancelBookingAtomically(String bookingId) {
        synchronized (BOOKING_LOCK) {
            final boolean[] cancelled = {false};
            db.runInTransaction(() -> {
                BookingEntity booking = db.bookingDao().getBookingById(bookingId);
                if (booking == null
                        || Constants.BOOKING_COMPLETED.equals(booking.bookingStatus)
                        || Constants.BOOKING_CANCELLED.equals(booking.bookingStatus)) {
                    return;
                }
                booking.bookingStatus = Constants.BOOKING_CANCELLED;
                booking.paymentStatus = Constants.PAYMENT_STATUS_REFUNDED;
                booking.endTimeMillis = System.currentTimeMillis();
                db.bookingDao().update(booking);
                db.parkingSlotDao().updateSlotStatus(booking.slotId, Constants.SLOT_AVAILABLE);
                cancelled[0] = true;
            });
            return cancelled[0];
        }
    }

    /**
     * Releases the parking slot on exit and computes final charges from actual elapsed duration.
     */
    public Booking exitParkingAtomically(String bookingId) {
        synchronized (BOOKING_LOCK) {
            final Booking[] updated = new Booking[1];
            db.runInTransaction(() -> {
                BookingEntity booking = db.bookingDao().getBookingById(bookingId);
                if (booking == null
                        || Constants.BOOKING_COMPLETED.equals(booking.bookingStatus)
                        || Constants.BOOKING_CANCELLED.equals(booking.bookingStatus)) {
                    return;
                }
                long exitTime = System.currentTimeMillis();
                int actualHours = DateTimeUtils.calculateBillableHours(booking.startTimeMillis, exitTime);
                double finalCharge = actualHours * booking.hourlyRate;

                booking.endTimeMillis = exitTime;
                booking.actualDurationHours = actualHours;
                booking.finalAmount = finalCharge;
                booking.bookingStatus = Constants.BOOKING_COMPLETED;
                booking.paymentStatus = Constants.PAYMENT_STATUS_PAID;
                if (booking.paymentMethod == null || "Pending Selection".equals(booking.paymentMethod)) {
                    booking.paymentMethod = Constants.PAYMENT_CASH;
                    booking.paymentReference = DateTimeUtils.generateUniqueId("EXIT");
                }
                db.bookingDao().update(booking);
                db.parkingSlotDao().updateSlotStatus(booking.slotId, Constants.SLOT_AVAILABLE);

                updated[0] = toBookingModel(booking);
            });
            return updated[0];
        }
    }

    public Booking getBookingById(String bookingId) {
        BookingEntity entity = db.bookingDao().getBookingById(bookingId);
        return entity == null ? null : toBookingModel(entity);
    }

    public List<Booking> getActiveBookingsByUser(String userId) {
        return toBookingModels(db.bookingDao().getActiveBookingsByUser(userId));
    }

    public List<Booking> getHistoryBookingsByUser(String userId) {
        return toBookingModels(db.bookingDao().getHistoryBookingsByUser(userId));
    }

    public List<Booking> getAllBookings() {
        return toBookingModels(db.bookingDao().getAllBookings());
    }

    public List<Vehicle> getVehiclesByUser(String userId) {
        List<VehicleEntity> entities = db.vehicleDao().getVehiclesByUser(userId);
        List<Vehicle> list = new ArrayList<>();
        for (VehicleEntity e : entities) {
            list.add(new Vehicle(e.vehicleId, e.userId, e.registrationNumber, e.vehicleType));
        }
        return list;
    }

    // ==================== MAPPERS ====================

    private User toUserModel(UserEntity e) {
        if (Constants.ROLE_ADMIN.equalsIgnoreCase(e.role)) {
            return new Admin(e.userId, e.name, e.phone, e.email, e.password);
        }
        return new Customer(e.userId, e.name, e.phone, e.email, e.password);
    }

    private ParkingSlot toSlotModel(ParkingSlotEntity e) {
        return new ParkingSlot(e.slotId, e.slotNumber, e.parkingType, e.status, e.hourlyRate);
    }

    private List<ParkingSlot> toSlotModels(List<ParkingSlotEntity> entities) {
        List<ParkingSlot> list = new ArrayList<>();
        for (ParkingSlotEntity e : entities) {
            list.add(toSlotModel(e));
        }
        return list;
    }

    private Booking toBookingModel(BookingEntity e) {
        Booking b = new Booking();
        b.setBookingId(e.bookingId);
        b.setUserId(e.userId);
        b.setUserName(e.userName);
        b.setSlotId(e.slotId);
        b.setSlotNumber(e.slotNumber);
        b.setVehicleNumber(e.vehicleNumber);
        b.setVehicleType(e.vehicleType);
        b.setBookingDate(e.bookingDate);
        b.setStartTimeMillis(e.startTimeMillis);
        b.setEndTimeMillis(e.endTimeMillis);
        b.setExpectedDurationHours(e.expectedDurationHours);
        b.setActualDurationHours(e.actualDurationHours);
        b.setHourlyRate(e.hourlyRate);
        b.setEstimatedAmount(e.estimatedAmount);
        b.setFinalAmount(e.finalAmount);
        b.setPaymentMethod(e.paymentMethod);
        b.setPaymentStatus(e.paymentStatus);
        b.setPaymentReference(e.paymentReference);
        b.setBookingStatus(e.bookingStatus);
        return b;
    }

    private List<Booking> toBookingModels(List<BookingEntity> entities) {
        List<Booking> list = new ArrayList<>();
        for (BookingEntity e : entities) {
            list.add(toBookingModel(e));
        }
        return list;
    }
}
