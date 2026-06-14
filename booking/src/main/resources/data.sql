INSERT IGNORE INTO admin(username,password)
VALUES ('admin','admin123');

INSERT IGNORE INTO users(name,email,password,phone)
VALUES
('Manoj Kumar','manoj@gmail.com','123456','9876543210'),
('Rahul','rahul@gmail.com','rahul123','9876501234');

INSERT IGNORE INTO buses
(bus_number,source,destination,departure_time,arrival_time,total_seats,available_seats,fare)
VALUES
('KA01AB1234','Bangalore','Mysore','08:00 AM','11:00 AM',40,40,350),
('KA05CD5678','Bangalore','Hubli','09:30 PM','05:30 AM',45,45,700),
('KA09EF9876','Mysore','Mangalore','07:00 AM','01:00 PM',35,35,500);

INSERT IGNORE INTO bookings
(user_id,bus_id,seats_booked,total_amount)
VALUES
(1,1,2,700);